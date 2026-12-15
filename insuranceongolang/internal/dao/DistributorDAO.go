
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing DistributorDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateDistributor - creates a new db entry
//----------------------------------------------------------------------------
func CreateDistributor(obj model.Distributor)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Distributor with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Distributor. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateDistributor",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetDistributor - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetDistributor(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Distributor

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Distributor with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Distributor using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Distributor using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetDistributor",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllDistributor - returns all
//----------------------------------------------------------------------------
func GetAllDistributor()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Distributor

	//----------------------------------------------------------------------------
	// Request the ORM to find all Distributor
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Distributor"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Distributor. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllDistributor",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateDistributor - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateDistributor(obj model.Distributor)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Distributor using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Distributor using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateDistributor",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteDistributor - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteDistributor(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetDistributor(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Distributor)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Distributor using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Distributor using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteDistributor",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}



//----------------------------------------------------------------------------
// adds one or more insurersIds as a Insurers to a Distributor
//----------------------------------------------------------------------------
func AddInsurersToDistributor ( distributorId uuid.UUID, insurersIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

		for _, insurersId:= range insurersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Insurer

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Insurer
			// with a matching insurersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , insurersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Insurers using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Insurers").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addInsurersToDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Insurers", insurersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addInsurersToDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more insurersIds as a Insurers from a Distributor
//----------------------------------------------------------------------------
func RemoveInsurersFromDistributor( distributorId uuid.UUID, insurersIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

		for _, insurersId:= range insurersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Insurer

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Insurer
			// with a matching insurersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , insurersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove InsurerObj from the Insurers array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Insurers").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeInsurersFromDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Insurers", insurersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeInsurersFromDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more agentsIds as a Agents to a Distributor
//----------------------------------------------------------------------------
func AddAgentsToDistributor ( distributorId uuid.UUID, agentsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

		for _, agentsId:= range agentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Agent

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Agent
			// with a matching agentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , agentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Agents using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Agents").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addAgentsToDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Agents", agentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addAgentsToDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more agentsIds as a Agents from a Distributor
//----------------------------------------------------------------------------
func RemoveAgentsFromDistributor( distributorId uuid.UUID, agentsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

		for _, agentsId:= range agentsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Agent

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Agent
			// with a matching agentsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , agentsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove AgentObj from the Agents array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Agents").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeAgentsFromDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Agents", agentsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeAgentsFromDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more policiesIds as a Policies to a Distributor
//----------------------------------------------------------------------------
func AddPoliciesToDistributor ( distributorId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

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
                        Call:    "addPoliciesToDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addPoliciesToDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more policiesIds as a Policies from a Distributor
//----------------------------------------------------------------------------
func RemovePoliciesFromDistributor( distributorId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Distributor with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetDistributor(distributorId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Distributor so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Distributor)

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
                        Call:    "removePoliciesFromDistributor",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removePoliciesFromDistributor",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Distributor from the gorm
		//----------------------------------------------------------------------------
		return GetDistributor(distributorId)

	} else {
		return parentRequestResult
	}
}

