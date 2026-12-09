
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ServiceProvisionerDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateServiceProvisioner - creates a new db entry
//----------------------------------------------------------------------------
func CreateServiceProvisioner(obj model.ServiceProvisioner)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a ServiceProvisioner with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a ServiceProvisioner. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateServiceProvisioner",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetServiceProvisioner - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetServiceProvisioner(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.ServiceProvisioner

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a ServiceProvisioner with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a ServiceProvisioner using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a ServiceProvisioner using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetServiceProvisioner",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllServiceProvisioner - returns all
//----------------------------------------------------------------------------
func GetAllServiceProvisioner()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.ServiceProvisioner

	//----------------------------------------------------------------------------
	// Request the ORM to find all ServiceProvisioner
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all ServiceProvisioner"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all ServiceProvisioner. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllServiceProvisioner",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateServiceProvisioner - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateServiceProvisioner(obj model.ServiceProvisioner)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a ServiceProvisioner using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a ServiceProvisioner using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateServiceProvisioner",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteServiceProvisioner - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteServiceProvisioner(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the ServiceProvisioner with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetServiceProvisioner(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ServiceProvisioner so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.ServiceProvisioner)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a ServiceProvisioner using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a ServiceProvisioner using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteServiceProvisioner",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}



//----------------------------------------------------------------------------
// adds one or more claimsIds as a Claims to a ServiceProvisioner
//----------------------------------------------------------------------------
func AddClaimsToServiceProvisioner ( serviceProvisionerId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ServiceProvisioner with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetServiceProvisioner(serviceProvisionerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ServiceProvisioner so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ServiceProvisioner)

		for _, claimsId:= range claimsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Claim

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Claim
			// with a matching claimsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , claimsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Claims using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Claims").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addClaimsToServiceProvisioner",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addClaimsToServiceProvisioner",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ServiceProvisioner from the gorm
		//----------------------------------------------------------------------------
		return GetServiceProvisioner(serviceProvisionerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more claimsIds as a Claims from a ServiceProvisioner
//----------------------------------------------------------------------------
func RemoveClaimsFromServiceProvisioner( serviceProvisionerId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the ServiceProvisioner with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetServiceProvisioner(serviceProvisionerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ServiceProvisioner so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ServiceProvisioner)

		for _, claimsId:= range claimsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Claim

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Claim
			// with a matching claimsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , claimsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ClaimObj from the Claims array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Claims").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeClaimsFromServiceProvisioner",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeClaimsFromServiceProvisioner",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ServiceProvisioner from the gorm
		//----------------------------------------------------------------------------
		return GetServiceProvisioner(serviceProvisionerId)

	} else {
		return parentRequestResult
	}
}

