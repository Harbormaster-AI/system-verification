
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ClaimDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateClaim - creates a new db entry
//----------------------------------------------------------------------------
func CreateClaim(obj model.Claim)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Claim with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Claim. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateClaim",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetClaim - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetClaim(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Claim

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Claim with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Claim using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Claim using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetClaim",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllClaim - returns all
//----------------------------------------------------------------------------
func GetAllClaim()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Claim

	//----------------------------------------------------------------------------
	// Request the ORM to find all Claim
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Claim"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Claim. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllClaim",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateClaim - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateClaim(obj model.Claim)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Claim using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Claim using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateClaim",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteClaim - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteClaim(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetClaim(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Claim)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Claim using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Claim using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteClaim",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Policy on a Claim
//----------------------------------------------------------------------------
func AssignPolicyToClaim( claimId uuid.UUID, policyId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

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
			// assign the Policy	to the Claim
			//----------------------------------------------------------------------------
			parentObj.Policy = &childObj

			//----------------------------------------------------------------------------
			// save the Claim
			//----------------------------------------------------------------------------
			return UpdateClaim(parentObj)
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
// unassigns a Policy on a Claim
//----------------------------------------------------------------------------
func UnassignPolicyFromClaim(claimId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// assign an empty Policy to the Policy
		//----------------------------------------------------------------------------
		parentObj.Policy = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Policy
		//----------------------------------------------------------------------------
		parentObj.PolicyId = nil;

		//----------------------------------------------------------------------------
		// save the Claim
		//----------------------------------------------------------------------------
		return UpdateClaim(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Customer on a Claim
//----------------------------------------------------------------------------
func AssignCustomerToClaim( claimId uuid.UUID, customerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Customer

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Customer with a
		// matching customerId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, customerId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Customer	to the Claim
			//----------------------------------------------------------------------------
			parentObj.Customer = &childObj

			//----------------------------------------------------------------------------
			// save the Claim
			//----------------------------------------------------------------------------
			return UpdateClaim(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Customer", customerId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignCustomer",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Customer on a Claim
//----------------------------------------------------------------------------
func UnassignCustomerFromClaim(claimId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// assign an empty Customer to the Customer
		//----------------------------------------------------------------------------
		parentObj.Customer = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Customer
		//----------------------------------------------------------------------------
		parentObj.CustomerId = nil;

		//----------------------------------------------------------------------------
		// save the Claim
		//----------------------------------------------------------------------------
		return UpdateClaim(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Adjuster on a Claim
//----------------------------------------------------------------------------
func AssignAdjusterToClaim( claimId uuid.UUID, adjusterId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Adjuster

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Adjuster with a
		// matching adjusterId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, adjusterId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Adjuster	to the Claim
			//----------------------------------------------------------------------------
			parentObj.Adjuster = &childObj

			//----------------------------------------------------------------------------
			// save the Claim
			//----------------------------------------------------------------------------
			return UpdateClaim(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Adjuster", adjusterId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignAdjuster",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Adjuster on a Claim
//----------------------------------------------------------------------------
func UnassignAdjusterFromClaim(claimId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// assign an empty Adjuster to the Adjuster
		//----------------------------------------------------------------------------
		parentObj.Adjuster = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Adjuster
		//----------------------------------------------------------------------------
		parentObj.AdjusterId = nil;

		//----------------------------------------------------------------------------
		// save the Claim
		//----------------------------------------------------------------------------
		return UpdateClaim(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Incident on a Claim
//----------------------------------------------------------------------------
func AssignIncidentToClaim( claimId uuid.UUID, incidentId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Incident

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Incident with a
		// matching incidentId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, incidentId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Incident	to the Claim
			//----------------------------------------------------------------------------
			parentObj.Incident = &childObj

			//----------------------------------------------------------------------------
			// save the Claim
			//----------------------------------------------------------------------------
			return UpdateClaim(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Incident", incidentId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignIncident",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Incident on a Claim
//----------------------------------------------------------------------------
func UnassignIncidentFromClaim(claimId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		//----------------------------------------------------------------------------
		// assign an empty Incident to the Incident
		//----------------------------------------------------------------------------
		parentObj.Incident = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Incident
		//----------------------------------------------------------------------------
		parentObj.IncidentId = nil;

		//----------------------------------------------------------------------------
		// save the Claim
		//----------------------------------------------------------------------------
		return UpdateClaim(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more exposuresIds as a Exposures to a Claim
//----------------------------------------------------------------------------
func AddExposuresToClaim ( claimId uuid.UUID, exposuresIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, exposuresId:= range exposuresIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Exposure

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Exposure
			// with a matching exposuresId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , exposuresId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Exposures using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Exposures").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addExposuresToClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Exposures", exposuresId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addExposuresToClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more exposuresIds as a Exposures from a Claim
//----------------------------------------------------------------------------
func RemoveExposuresFromClaim( claimId uuid.UUID, exposuresIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, exposuresId:= range exposuresIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Exposure

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Exposure
			// with a matching exposuresId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , exposuresId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ExposureObj from the Exposures array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Exposures").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeExposuresFromClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Exposures", exposuresId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeExposuresFromClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more reservesIds as a Reserves to a Claim
//----------------------------------------------------------------------------
func AddReservesToClaim ( claimId uuid.UUID, reservesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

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
                        Call:    "addReservesToClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Reserves", reservesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addReservesToClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more reservesIds as a Reserves from a Claim
//----------------------------------------------------------------------------
func RemoveReservesFromClaim( claimId uuid.UUID, reservesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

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
                        Call:    "removeReservesFromClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Reserves", reservesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeReservesFromClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more claimPaymentsIds as a ClaimPayments to a Claim
//----------------------------------------------------------------------------
func AddClaimPaymentsToClaim ( claimId uuid.UUID, claimPaymentsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, claimPaymentsId:= range claimPaymentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimPayment

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimPayment
			// with a matching claimPaymentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , claimPaymentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the ClaimPayments using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("ClaimPayments").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addClaimPaymentsToClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ClaimPayments", claimPaymentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addClaimPaymentsToClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more claimPaymentsIds as a ClaimPayments from a Claim
//----------------------------------------------------------------------------
func RemoveClaimPaymentsFromClaim( claimId uuid.UUID, claimPaymentsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, claimPaymentsId:= range claimPaymentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ClaimPayment

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ClaimPayment
			// with a matching claimPaymentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , claimPaymentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ClaimPaymentObj from the ClaimPayments array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("ClaimPayments").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeClaimPaymentsFromClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ClaimPayments", claimPaymentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeClaimPaymentsFromClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more serviceProvidersIds as a ServiceProviders to a Claim
//----------------------------------------------------------------------------
func AddServiceProvidersToClaim ( claimId uuid.UUID, serviceProvidersIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, serviceProvidersId:= range serviceProvidersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ServiceProvisioner

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ServiceProvisioner
			// with a matching serviceProvidersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , serviceProvidersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the ServiceProviders using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("ServiceProviders").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addServiceProvidersToClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ServiceProviders", serviceProvidersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addServiceProvidersToClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more serviceProvidersIds as a ServiceProviders from a Claim
//----------------------------------------------------------------------------
func RemoveServiceProvidersFromClaim( claimId uuid.UUID, serviceProvidersIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, serviceProvidersId:= range serviceProvidersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ServiceProvisioner

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ServiceProvisioner
			// with a matching serviceProvidersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , serviceProvidersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ServiceProvisionerObj from the ServiceProviders array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("ServiceProviders").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeServiceProvidersFromClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ServiceProviders", serviceProvidersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeServiceProvidersFromClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more subrogationsIds as a Subrogations to a Claim
//----------------------------------------------------------------------------
func AddSubrogationsToClaim ( claimId uuid.UUID, subrogationsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, subrogationsId:= range subrogationsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.SubrogationRecovery

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a SubrogationRecovery
			// with a matching subrogationsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , subrogationsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Subrogations using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Subrogations").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addSubrogationsToClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Subrogations", subrogationsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addSubrogationsToClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more subrogationsIds as a Subrogations from a Claim
//----------------------------------------------------------------------------
func RemoveSubrogationsFromClaim( claimId uuid.UUID, subrogationsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Claim with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaim(claimId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Claim so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Claim)

		for _, subrogationsId:= range subrogationsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.SubrogationRecovery

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a SubrogationRecovery
			// with a matching subrogationsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , subrogationsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove SubrogationRecoveryObj from the Subrogations array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Subrogations").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeSubrogationsFromClaim",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Subrogations", subrogationsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeSubrogationsFromClaim",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Claim from the gorm
		//----------------------------------------------------------------------------
		return GetClaim(claimId)

	} else {
		return parentRequestResult
	}
}

