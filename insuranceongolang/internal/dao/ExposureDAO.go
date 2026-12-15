
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ExposureDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateExposure - creates a new db entry
//----------------------------------------------------------------------------
func CreateExposure(obj model.Exposure)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Exposure with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Exposure. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateExposure",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetExposure - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetExposure(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Exposure

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Exposure with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Exposure using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Exposure using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetExposure",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllExposure - returns all
//----------------------------------------------------------------------------
func GetAllExposure()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Exposure

	//----------------------------------------------------------------------------
	// Request the ORM to find all Exposure
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Exposure"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Exposure. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllExposure",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateExposure - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateExposure(obj model.Exposure)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Exposure using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Exposure using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateExposure",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteExposure - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteExposure(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetExposure(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Exposure)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Exposure using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Exposure using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteExposure",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Claim on a Exposure
//----------------------------------------------------------------------------
func AssignClaimToExposure( exposureId uuid.UUID, claimId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Claim

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Claim with a
		// matching claimId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, claimId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Claim	to the Exposure
			//----------------------------------------------------------------------------
			parentObj.Claim = &childObj

			//----------------------------------------------------------------------------
			// save the Exposure
			//----------------------------------------------------------------------------
			return UpdateExposure(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claim", claimId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignClaim",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Claim on a Exposure
//----------------------------------------------------------------------------
func UnassignClaimFromExposure(exposureId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// assign an empty Claim to the Claim
		//----------------------------------------------------------------------------
		parentObj.Claim = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Claim
		//----------------------------------------------------------------------------
		parentObj.ClaimId = nil;

		//----------------------------------------------------------------------------
		// save the Exposure
		//----------------------------------------------------------------------------
		return UpdateExposure(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a PolicyCoverage on a Exposure
//----------------------------------------------------------------------------
func AssignPolicyCoverageToExposure( exposureId uuid.UUID, policyCoverageId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.PolicyCoverage

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a PolicyCoverage with a
		// matching policyCoverageId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, policyCoverageId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the PolicyCoverage	to the Exposure
			//----------------------------------------------------------------------------
			parentObj.PolicyCoverage = &childObj

			//----------------------------------------------------------------------------
			// save the Exposure
			//----------------------------------------------------------------------------
			return UpdateExposure(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "PolicyCoverage", policyCoverageId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignPolicyCoverage",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a PolicyCoverage on a Exposure
//----------------------------------------------------------------------------
func UnassignPolicyCoverageFromExposure(exposureId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// assign an empty PolicyCoverage to the PolicyCoverage
		//----------------------------------------------------------------------------
		parentObj.PolicyCoverage = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the PolicyCoverage
		//----------------------------------------------------------------------------
		parentObj.PolicyCoverageId = nil;

		//----------------------------------------------------------------------------
		// save the Exposure
		//----------------------------------------------------------------------------
		return UpdateExposure(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a InsuredObject on a Exposure
//----------------------------------------------------------------------------
func AssignInsuredObjectToExposure( exposureId uuid.UUID, insuredObjectId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.InsuredObject

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a InsuredObject with a
		// matching insuredObjectId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, insuredObjectId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the InsuredObject	to the Exposure
			//----------------------------------------------------------------------------
			parentObj.InsuredObject = &childObj

			//----------------------------------------------------------------------------
			// save the Exposure
			//----------------------------------------------------------------------------
			return UpdateExposure(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "InsuredObject", insuredObjectId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignInsuredObject",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a InsuredObject on a Exposure
//----------------------------------------------------------------------------
func UnassignInsuredObjectFromExposure(exposureId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		//----------------------------------------------------------------------------
		// assign an empty InsuredObject to the InsuredObject
		//----------------------------------------------------------------------------
		parentObj.InsuredObject = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the InsuredObject
		//----------------------------------------------------------------------------
		parentObj.InsuredObjectId = nil;

		//----------------------------------------------------------------------------
		// save the Exposure
		//----------------------------------------------------------------------------
		return UpdateExposure(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more reservesIds as a Reserves to a Exposure
//----------------------------------------------------------------------------
func AddReservesToExposure ( exposureId uuid.UUID, reservesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		for _, reservesId:= range reservesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimReserve

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimReserve
			// with a matching reservesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , reservesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Reserves using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Reserves").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addReservesToExposure",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Reserves", reservesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addReservesToExposure",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Exposure from the gorm
		//----------------------------------------------------------------------------
		return GetExposure(exposureId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more reservesIds as a Reserves from a Exposure
//----------------------------------------------------------------------------
func RemoveReservesFromExposure( exposureId uuid.UUID, reservesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		for _, reservesId:= range reservesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimReserve

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimReserve
			// with a matching reservesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , reservesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ClaimReserveObj from the Reserves array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Reserves").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeReservesFromExposure",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Reserves", reservesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeReservesFromExposure",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Exposure from the gorm
		//----------------------------------------------------------------------------
		return GetExposure(exposureId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more paymentsIds as a Payments to a Exposure
//----------------------------------------------------------------------------
func AddPaymentsToExposure ( exposureId uuid.UUID, paymentsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		for _, paymentsId:= range paymentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimPayment

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimPayment
			// with a matching paymentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , paymentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Payments using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Payments").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addPaymentsToExposure",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Payments", paymentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addPaymentsToExposure",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Exposure from the gorm
		//----------------------------------------------------------------------------
		return GetExposure(exposureId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more paymentsIds as a Payments from a Exposure
//----------------------------------------------------------------------------
func RemovePaymentsFromExposure( exposureId uuid.UUID, paymentsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Exposure with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetExposure(exposureId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Exposure so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Exposure)

		for _, paymentsId:= range paymentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimPayment

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimPayment
			// with a matching paymentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , paymentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ClaimPaymentObj from the Payments array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Payments").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removePaymentsFromExposure",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Payments", paymentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removePaymentsFromExposure",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Exposure from the gorm
		//----------------------------------------------------------------------------
		return GetExposure(exposureId)

	} else {
		return parentRequestResult
	}
}

