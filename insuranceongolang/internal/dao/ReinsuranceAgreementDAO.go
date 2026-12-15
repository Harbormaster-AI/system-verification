
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ReinsuranceAgreementDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateReinsuranceAgreement - creates a new db entry
//----------------------------------------------------------------------------
func CreateReinsuranceAgreement(obj model.ReinsuranceAgreement)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a ReinsuranceAgreement with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a ReinsuranceAgreement. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateReinsuranceAgreement",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetReinsuranceAgreement - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetReinsuranceAgreement(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.ReinsuranceAgreement

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a ReinsuranceAgreement with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a ReinsuranceAgreement using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a ReinsuranceAgreement using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetReinsuranceAgreement",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllReinsuranceAgreement - returns all
//----------------------------------------------------------------------------
func GetAllReinsuranceAgreement()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.ReinsuranceAgreement

	//----------------------------------------------------------------------------
	// Request the ORM to find all ReinsuranceAgreement
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all ReinsuranceAgreement"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all ReinsuranceAgreement. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllReinsuranceAgreement",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateReinsuranceAgreement - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateReinsuranceAgreement(obj model.ReinsuranceAgreement)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a ReinsuranceAgreement using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a ReinsuranceAgreement using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateReinsuranceAgreement",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteReinsuranceAgreement - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteReinsuranceAgreement(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the ReinsuranceAgreement with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetReinsuranceAgreement(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ReinsuranceAgreement so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.ReinsuranceAgreement)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a ReinsuranceAgreement using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a ReinsuranceAgreement using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteReinsuranceAgreement",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Insurer on a ReinsuranceAgreement
//----------------------------------------------------------------------------
func AssignInsurerToReinsuranceAgreement( reinsuranceAgreementId uuid.UUID, insurerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ReinsuranceAgreement with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetReinsuranceAgreement(reinsuranceAgreementId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ReinsuranceAgreement so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ReinsuranceAgreement)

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
			// assign the Insurer	to the ReinsuranceAgreement
			//----------------------------------------------------------------------------
			parentObj.Insurer = &childObj

			//----------------------------------------------------------------------------
			// save the ReinsuranceAgreement
			//----------------------------------------------------------------------------
			return UpdateReinsuranceAgreement(parentObj)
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
// unassigns a Insurer on a ReinsuranceAgreement
//----------------------------------------------------------------------------
func UnassignInsurerFromReinsuranceAgreement(reinsuranceAgreementId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ReinsuranceAgreement with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetReinsuranceAgreement(reinsuranceAgreementId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ReinsuranceAgreement so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ReinsuranceAgreement)

		//----------------------------------------------------------------------------
		// assign an empty Insurer to the Insurer
		//----------------------------------------------------------------------------
		parentObj.Insurer = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Insurer
		//----------------------------------------------------------------------------
		parentObj.InsurerId = nil;

		//----------------------------------------------------------------------------
		// save the ReinsuranceAgreement
		//----------------------------------------------------------------------------
		return UpdateReinsuranceAgreement(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more policiesIds as a Policies to a ReinsuranceAgreement
//----------------------------------------------------------------------------
func AddPoliciesToReinsuranceAgreement ( reinsuranceAgreementId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ReinsuranceAgreement with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetReinsuranceAgreement(reinsuranceAgreementId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ReinsuranceAgreement so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ReinsuranceAgreement)

		for _, policiesId:= range policiesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Policy

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Policy
			// with a matching policiesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , policiesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Policies using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Policies").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addPoliciesToReinsuranceAgreement",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addPoliciesToReinsuranceAgreement",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ReinsuranceAgreement from the gorm
		//----------------------------------------------------------------------------
		return GetReinsuranceAgreement(reinsuranceAgreementId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more policiesIds as a Policies from a ReinsuranceAgreement
//----------------------------------------------------------------------------
func RemovePoliciesFromReinsuranceAgreement( reinsuranceAgreementId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the ReinsuranceAgreement with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetReinsuranceAgreement(reinsuranceAgreementId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ReinsuranceAgreement so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ReinsuranceAgreement)

		for _, policiesId:= range policiesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Policy

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Policy
			// with a matching policiesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , policiesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove PolicyObj from the Policies array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Policies").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removePoliciesFromReinsuranceAgreement",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removePoliciesFromReinsuranceAgreement",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ReinsuranceAgreement from the gorm
		//----------------------------------------------------------------------------
		return GetReinsuranceAgreement(reinsuranceAgreementId)

	} else {
		return parentRequestResult
	}
}

