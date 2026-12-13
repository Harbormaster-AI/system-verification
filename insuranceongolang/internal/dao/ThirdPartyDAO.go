
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ThirdPartyDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateThirdParty - creates a new db entry
//----------------------------------------------------------------------------
func CreateThirdParty(obj model.ThirdParty)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a ThirdParty with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a ThirdParty. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateThirdParty",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetThirdParty - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetThirdParty(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.ThirdParty

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a ThirdParty with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a ThirdParty using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a ThirdParty using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetThirdParty",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllThirdParty - returns all
//----------------------------------------------------------------------------
func GetAllThirdParty()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.ThirdParty

	//----------------------------------------------------------------------------
	// Request the ORM to find all ThirdParty
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all ThirdParty"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all ThirdParty. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllThirdParty",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateThirdParty - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateThirdParty(obj model.ThirdParty)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a ThirdParty using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a ThirdParty using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateThirdParty",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteThirdParty - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteThirdParty(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the ThirdParty with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetThirdParty(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ThirdParty so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.ThirdParty)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a ThirdParty using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a ThirdParty using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteThirdParty",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}



//----------------------------------------------------------------------------
// adds one or more subrogationsIds as a Subrogations to a ThirdParty
//----------------------------------------------------------------------------
func AddSubrogationsToThirdParty ( thirdPartyId uuid.UUID, subrogationsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the ThirdParty with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetThirdParty(thirdPartyId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ThirdParty so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ThirdParty)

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
                        Call:    "addSubrogationsToThirdParty",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Subrogations", subrogationsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addSubrogationsToThirdParty",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ThirdParty from the gorm
		//----------------------------------------------------------------------------
		return GetThirdParty(thirdPartyId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more subrogationsIds as a Subrogations from a ThirdParty
//----------------------------------------------------------------------------
func RemoveSubrogationsFromThirdParty( thirdPartyId uuid.UUID, subrogationsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the ThirdParty with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetThirdParty(thirdPartyId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.ThirdParty so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.ThirdParty)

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
                        Call:    "removeSubrogationsFromThirdParty",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Subrogations", subrogationsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeSubrogationsFromThirdParty",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified ThirdParty from the gorm
		//----------------------------------------------------------------------------
		return GetThirdParty(thirdPartyId)

	} else {
		return parentRequestResult
	}
}

