
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing InsuredObjectDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateInsuredObject - creates a new db entry
//----------------------------------------------------------------------------
func CreateInsuredObject(obj model.InsuredObject)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a InsuredObject with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a InsuredObject. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateInsuredObject",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetInsuredObject - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetInsuredObject(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.InsuredObject

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a InsuredObject with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a InsuredObject using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a InsuredObject using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetInsuredObject",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllInsuredObject - returns all
//----------------------------------------------------------------------------
func GetAllInsuredObject()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.InsuredObject

	//----------------------------------------------------------------------------
	// Request the ORM to find all InsuredObject
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all InsuredObject"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all InsuredObject. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllInsuredObject",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateInsuredObject - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateInsuredObject(obj model.InsuredObject)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a InsuredObject using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a InsuredObject using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateInsuredObject",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteInsuredObject - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteInsuredObject(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the InsuredObject with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetInsuredObject(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuredObject so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.InsuredObject)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a InsuredObject using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a InsuredObject using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteInsuredObject",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Policy on a InsuredObject
//----------------------------------------------------------------------------
func AssignPolicyToInsuredObject( insuredObjectId uuid.UUID, policyId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the InsuredObject with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuredObject(insuredObjectId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuredObject so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuredObject)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Policy

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Policy with a
		// matching policyId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, policyId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Policy	to the InsuredObject
			//----------------------------------------------------------------------------
			parentObj.Policy = &childObj

			//----------------------------------------------------------------------------
			// save the InsuredObject
			//----------------------------------------------------------------------------
			return UpdateInsuredObject(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policy", policyId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignPolicy",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Policy on a InsuredObject
//----------------------------------------------------------------------------
func UnassignPolicyFromInsuredObject(insuredObjectId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the InsuredObject with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuredObject(insuredObjectId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuredObject so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuredObject)

		//----------------------------------------------------------------------------
		// assign an empty Policy to the Policy
		//----------------------------------------------------------------------------
		parentObj.Policy = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Policy
		//----------------------------------------------------------------------------
		parentObj.PolicyId = nil;

		//----------------------------------------------------------------------------
		// save the InsuredObject
		//----------------------------------------------------------------------------
		return UpdateInsuredObject(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more coveragesIds as a Coverages to a InsuredObject
//----------------------------------------------------------------------------
func AddCoveragesToInsuredObject ( insuredObjectId uuid.UUID, coveragesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the InsuredObject with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuredObject(insuredObjectId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuredObject so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuredObject)

		for _, coveragesId:= range coveragesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.PolicyCoverage

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a PolicyCoverage
			// with a matching coveragesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , coveragesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Coverages using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Coverages").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addCoveragesToInsuredObject",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Coverages", coveragesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addCoveragesToInsuredObject",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified InsuredObject from the gorm
		//----------------------------------------------------------------------------
		return GetInsuredObject(insuredObjectId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more coveragesIds as a Coverages from a InsuredObject
//----------------------------------------------------------------------------
func RemoveCoveragesFromInsuredObject( insuredObjectId uuid.UUID, coveragesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the InsuredObject with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsuredObject(insuredObjectId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.InsuredObject so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.InsuredObject)

		for _, coveragesId:= range coveragesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.PolicyCoverage

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a PolicyCoverage
			// with a matching coveragesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , coveragesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove PolicyCoverageObj from the Coverages array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Coverages").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeCoveragesFromInsuredObject",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Coverages", coveragesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeCoveragesFromInsuredObject",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified InsuredObject from the gorm
		//----------------------------------------------------------------------------
		return GetInsuredObject(insuredObjectId)

	} else {
		return parentRequestResult
	}
}

