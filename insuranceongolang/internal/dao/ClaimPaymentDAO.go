
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ClaimPaymentDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateClaimPayment - creates a new db entry
//----------------------------------------------------------------------------
func CreateClaimPayment(obj model.ClaimPayment)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a ClaimPayment with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a ClaimPayment. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateClaimPayment",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetClaimPayment - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetClaimPayment(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.ClaimPayment

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a ClaimPayment with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a ClaimPayment using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a ClaimPayment using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetClaimPayment",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllClaimPayment - returns all
//----------------------------------------------------------------------------
func GetAllClaimPayment()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.ClaimPayment

	//----------------------------------------------------------------------------
	// Request the ORM to find all ClaimPayment
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all ClaimPayment"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all ClaimPayment. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllClaimPayment",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateClaimPayment - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateClaimPayment(obj model.ClaimPayment)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a ClaimPayment using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a ClaimPayment using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateClaimPayment",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteClaimPayment - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteClaimPayment(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetClaimPayment(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.ClaimPayment)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a ClaimPayment using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a ClaimPayment using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteClaimPayment",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Claim on a ClaimPayment
//----------------------------------------------------------------------------
func AssignClaimToClaimPayment( claimPaymentId uuid.UUID, claimId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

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
			// assign the Claim	to the ClaimPayment
			//----------------------------------------------------------------------------
			parentObj.Claim = &childObj

			//----------------------------------------------------------------------------
			// save the ClaimPayment
			//----------------------------------------------------------------------------
			return UpdateClaimPayment(parentObj)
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
// unassigns a Claim on a ClaimPayment
//----------------------------------------------------------------------------
func UnassignClaimFromClaimPayment(claimPaymentId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// assign an empty Claim to the Claim
		//----------------------------------------------------------------------------
		parentObj.Claim = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Claim
		//----------------------------------------------------------------------------
		parentObj.ClaimId = nil;

		//----------------------------------------------------------------------------
		// save the ClaimPayment
		//----------------------------------------------------------------------------
		return UpdateClaimPayment(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Exposure on a ClaimPayment
//----------------------------------------------------------------------------
func AssignExposureToClaimPayment( claimPaymentId uuid.UUID, exposureId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Exposure

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Exposure with a
		// matching exposureId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, exposureId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Exposure	to the ClaimPayment
			//----------------------------------------------------------------------------
			parentObj.Exposure = &childObj

			//----------------------------------------------------------------------------
			// save the ClaimPayment
			//----------------------------------------------------------------------------
			return UpdateClaimPayment(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Exposure", exposureId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignExposure",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Exposure on a ClaimPayment
//----------------------------------------------------------------------------
func UnassignExposureFromClaimPayment(claimPaymentId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// assign an empty Exposure to the Exposure
		//----------------------------------------------------------------------------
		parentObj.Exposure = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Exposure
		//----------------------------------------------------------------------------
		parentObj.ExposureId = nil;

		//----------------------------------------------------------------------------
		// save the ClaimPayment
		//----------------------------------------------------------------------------
		return UpdateClaimPayment(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Beneficiary on a ClaimPayment
//----------------------------------------------------------------------------
func AssignBeneficiaryToClaimPayment( claimPaymentId uuid.UUID, beneficiaryId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Beneficiary

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Beneficiary with a
		// matching beneficiaryId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, beneficiaryId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Beneficiary	to the ClaimPayment
			//----------------------------------------------------------------------------
			parentObj.Beneficiary = &childObj

			//----------------------------------------------------------------------------
			// save the ClaimPayment
			//----------------------------------------------------------------------------
			return UpdateClaimPayment(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Beneficiary", beneficiaryId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignBeneficiary",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Beneficiary on a ClaimPayment
//----------------------------------------------------------------------------
func UnassignBeneficiaryFromClaimPayment(claimPaymentId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// assign an empty Beneficiary to the Beneficiary
		//----------------------------------------------------------------------------
		parentObj.Beneficiary = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Beneficiary
		//----------------------------------------------------------------------------
		parentObj.BeneficiaryId = nil;

		//----------------------------------------------------------------------------
		// save the ClaimPayment
		//----------------------------------------------------------------------------
		return UpdateClaimPayment(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a ServiceProvisioner on a ClaimPayment
//----------------------------------------------------------------------------
func AssignServiceProvisionerToClaimPayment( claimPaymentId uuid.UUID, serviceProvisionerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.ServiceProvisioner

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a ServiceProvisioner with a
		// matching serviceProvisionerId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, serviceProvisionerId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the ServiceProvisioner	to the ClaimPayment
			//----------------------------------------------------------------------------
			parentObj.ServiceProvisioner = &childObj

			//----------------------------------------------------------------------------
			// save the ClaimPayment
			//----------------------------------------------------------------------------
			return UpdateClaimPayment(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ServiceProvisioner", serviceProvisionerId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignServiceProvisioner",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a ServiceProvisioner on a ClaimPayment
//----------------------------------------------------------------------------
func UnassignServiceProvisionerFromClaimPayment(claimPaymentId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// assign an empty ServiceProvisioner to the ServiceProvisioner
		//----------------------------------------------------------------------------
		parentObj.ServiceProvisioner = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the ServiceProvisioner
		//----------------------------------------------------------------------------
		parentObj.ServiceProvisionerId = nil;

		//----------------------------------------------------------------------------
		// save the ClaimPayment
		//----------------------------------------------------------------------------
		return UpdateClaimPayment(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Customer on a ClaimPayment
//----------------------------------------------------------------------------
func AssignCustomerToClaimPayment( claimPaymentId uuid.UUID, customerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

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
			// assign the Customer	to the ClaimPayment
			//----------------------------------------------------------------------------
			parentObj.Customer = &childObj

			//----------------------------------------------------------------------------
			// save the ClaimPayment
			//----------------------------------------------------------------------------
			return UpdateClaimPayment(parentObj)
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
// unassigns a Customer on a ClaimPayment
//----------------------------------------------------------------------------
func UnassignCustomerFromClaimPayment(claimPaymentId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ClaimPayment with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetClaimPayment(claimPaymentId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ClaimPayment so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ClaimPayment)

		//----------------------------------------------------------------------------
		// assign an empty Customer to the Customer
		//----------------------------------------------------------------------------
		parentObj.Customer = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Customer
		//----------------------------------------------------------------------------
		parentObj.CustomerId = nil;

		//----------------------------------------------------------------------------
		// save the ClaimPayment
		//----------------------------------------------------------------------------
		return UpdateClaimPayment(parentObj)

	} else {
		return parentRequestResult
	}

}


