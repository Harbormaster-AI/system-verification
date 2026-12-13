
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing InsuranceProductDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateInsuranceProduct - creates a new db entry
//----------------------------------------------------------------------------
func CreateInsuranceProduct(obj model.InsuranceProduct)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var createMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	result := utils.GetDB().Create(&obj).Error

	if result == nil {
	    createMsg = fmt.Sprintf( "Created a InsuranceProduct with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a InsuranceProduct. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateInsuranceProduct",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetInsuranceProduct - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetInsuranceProduct(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.InsuranceProduct

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a InsuranceProduct with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a InsuranceProduct using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a InsuranceProduct using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetInsuranceProduct",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllInsuranceProduct - returns all
//----------------------------------------------------------------------------
func GetAllInsuranceProduct()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.InsuranceProduct

	//----------------------------------------------------------------------------
	// Request the ORM to find all InsuranceProduct
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all InsuranceProduct"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all InsuranceProduct. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllInsuranceProduct",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateInsuranceProduct - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateInsuranceProduct(obj model.InsuranceProduct)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var updateMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to save
	//----------------------------------------------------------------------------
	result := utils.GetDB().Save(&obj).Error

	if result == nil {
	    updateMsg = fmt.Sprintf( "Updated a InsuranceProduct using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a InsuranceProduct using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateInsuranceProduct",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteInsuranceProduct - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteInsuranceProduct(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the InsuranceProduct with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetInsuranceProduct(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuranceProduct so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.InsuranceProduct)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a InsuranceProduct using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a InsuranceProduct using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteInsuranceProduct",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Insurer on a InsuranceProduct
//----------------------------------------------------------------------------
func AssignInsurerToInsuranceProduct( insuranceProductId uuid.UUID, insurerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the InsuranceProduct with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuranceProduct(insuranceProductId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuranceProduct so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuranceProduct)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Insurer

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Insurer with a
		// matching insurerId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, insurerId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Insurer	to the InsuranceProduct
			//----------------------------------------------------------------------------
			parentObj.Insurer = &childObj

			//----------------------------------------------------------------------------
			// save the InsuranceProduct
			//----------------------------------------------------------------------------
			return UpdateInsuranceProduct(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Insurer", insurerId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignInsurer",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Insurer on a InsuranceProduct
//----------------------------------------------------------------------------
func UnassignInsurerFromInsuranceProduct(insuranceProductId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the InsuranceProduct with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuranceProduct(insuranceProductId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuranceProduct so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuranceProduct)

		//----------------------------------------------------------------------------
		// assign an empty Insurer to the Insurer
		//----------------------------------------------------------------------------
		parentObj.Insurer = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Insurer
		//----------------------------------------------------------------------------
		parentObj.InsurerId = nil;

		//----------------------------------------------------------------------------
		// save the InsuranceProduct
		//----------------------------------------------------------------------------
		return UpdateInsuranceProduct(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more coverageDefinitionsIds as a CoverageDefinitions to a InsuranceProduct
//----------------------------------------------------------------------------
func AddCoverageDefinitionsToInsuranceProduct ( insuranceProductId uuid.UUID, coverageDefinitionsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the InsuranceProduct with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuranceProduct(insuranceProductId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuranceProduct so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuranceProduct)

		for _, coverageDefinitionsId:= range coverageDefinitionsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.CoverageDefinition

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a CoverageDefinition
			// with a matching coverageDefinitionsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , coverageDefinitionsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the CoverageDefinitions using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("CoverageDefinitions").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addCoverageDefinitionsToInsuranceProduct",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "CoverageDefinitions", coverageDefinitionsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addCoverageDefinitionsToInsuranceProduct",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified InsuranceProduct from the gorm
		//----------------------------------------------------------------------------
		return GetInsuranceProduct(insuranceProductId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more coverageDefinitionsIds as a CoverageDefinitions from a InsuranceProduct
//----------------------------------------------------------------------------
func RemoveCoverageDefinitionsFromInsuranceProduct( insuranceProductId uuid.UUID, coverageDefinitionsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the InsuranceProduct with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuranceProduct(insuranceProductId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuranceProduct so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuranceProduct)

		for _, coverageDefinitionsId:= range coverageDefinitionsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.CoverageDefinition

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a CoverageDefinition
			// with a matching coverageDefinitionsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , coverageDefinitionsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove CoverageDefinitionObj from the CoverageDefinitions array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("CoverageDefinitions").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeCoverageDefinitionsFromInsuranceProduct",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "CoverageDefinitions", coverageDefinitionsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeCoverageDefinitionsFromInsuranceProduct",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified InsuranceProduct from the gorm
		//----------------------------------------------------------------------------
		return GetInsuranceProduct(insuranceProductId)

	} else {
		return parentRequestResult
	}
}

