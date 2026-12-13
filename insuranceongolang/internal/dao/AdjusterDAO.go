
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing AdjusterDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateAdjuster - creates a new db entry
//----------------------------------------------------------------------------
func CreateAdjuster(obj model.Adjuster)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Adjuster with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Adjuster. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateAdjuster",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetAdjuster - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetAdjuster(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Adjuster

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Adjuster with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Adjuster using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Adjuster using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetAdjuster",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllAdjuster - returns all
//----------------------------------------------------------------------------
func GetAllAdjuster()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Adjuster

	//----------------------------------------------------------------------------
	// Request the ORM to find all Adjuster
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Adjuster"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Adjuster. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllAdjuster",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateAdjuster - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateAdjuster(obj model.Adjuster)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Adjuster using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Adjuster using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateAdjuster",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteAdjuster - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteAdjuster(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Adjuster with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetAdjuster(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Adjuster so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Adjuster)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Adjuster using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Adjuster using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteAdjuster",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}



//----------------------------------------------------------------------------
// adds one or more claimsIds as a Claims to a Adjuster
//----------------------------------------------------------------------------
func AddClaimsToAdjuster ( adjusterId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Adjuster with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetAdjuster(adjusterId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Adjuster so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Adjuster)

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
                        Call:    "addClaimsToAdjuster",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addClaimsToAdjuster",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Adjuster from the gorm
		//----------------------------------------------------------------------------
		return GetAdjuster(adjusterId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more claimsIds as a Claims from a Adjuster
//----------------------------------------------------------------------------
func RemoveClaimsFromAdjuster( adjusterId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Adjuster with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetAdjuster(adjusterId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Adjuster so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Adjuster)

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
                        Call:    "removeClaimsFromAdjuster",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeClaimsFromAdjuster",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Adjuster from the gorm
		//----------------------------------------------------------------------------
		return GetAdjuster(adjusterId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more serviceProvidersIds as a ServiceProviders to a Adjuster
//----------------------------------------------------------------------------
func AddServiceProvidersToAdjuster ( adjusterId uuid.UUID, serviceProvidersIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Adjuster with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetAdjuster(adjusterId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Adjuster so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Adjuster)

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
                        Call:    "addServiceProvidersToAdjuster",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ServiceProviders", serviceProvidersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addServiceProvidersToAdjuster",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Adjuster from the gorm
		//----------------------------------------------------------------------------
		return GetAdjuster(adjusterId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more serviceProvidersIds as a ServiceProviders from a Adjuster
//----------------------------------------------------------------------------
func RemoveServiceProvidersFromAdjuster( adjusterId uuid.UUID, serviceProvidersIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Adjuster with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetAdjuster(adjusterId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Adjuster so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Adjuster)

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
                        Call:    "removeServiceProvidersFromAdjuster",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ServiceProviders", serviceProvidersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeServiceProvidersFromAdjuster",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Adjuster from the gorm
		//----------------------------------------------------------------------------
		return GetAdjuster(adjusterId)

	} else {
		return parentRequestResult
	}
}

