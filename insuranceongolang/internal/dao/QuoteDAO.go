
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing QuoteDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateQuote - creates a new db entry
//----------------------------------------------------------------------------
func CreateQuote(obj model.Quote)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Quote with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Quote. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateQuote",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetQuote - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetQuote(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Quote

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Quote with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Quote using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Quote using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetQuote",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllQuote - returns all
//----------------------------------------------------------------------------
func GetAllQuote()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Quote

	//----------------------------------------------------------------------------
	// Request the ORM to find all Quote
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Quote"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Quote. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllQuote",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateQuote - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateQuote(obj model.Quote)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Quote using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Quote using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateQuote",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteQuote - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteQuote(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetQuote(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Quote)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Quote using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Quote using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteQuote",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Application on a Quote
//----------------------------------------------------------------------------
func AssignApplicationToQuote( quoteId uuid.UUID, applicationId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Application

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Application with a
		// matching applicationId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, applicationId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Application	to the Quote
			//----------------------------------------------------------------------------
			parentObj.Application = &childObj

			//----------------------------------------------------------------------------
			// save the Quote
			//----------------------------------------------------------------------------
			return UpdateQuote(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Application", applicationId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignApplication",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Application on a Quote
//----------------------------------------------------------------------------
func UnassignApplicationFromQuote(quoteId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

		//----------------------------------------------------------------------------
		// assign an empty Application to the Application
		//----------------------------------------------------------------------------
		parentObj.Application = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Application
		//----------------------------------------------------------------------------
		parentObj.ApplicationId = nil;

		//----------------------------------------------------------------------------
		// save the Quote
		//----------------------------------------------------------------------------
		return UpdateQuote(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Policy on a Quote
//----------------------------------------------------------------------------
func AssignPolicyToQuote( quoteId uuid.UUID, policyId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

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
			// assign the Policy	to the Quote
			//----------------------------------------------------------------------------
			parentObj.Policy = &childObj

			//----------------------------------------------------------------------------
			// save the Quote
			//----------------------------------------------------------------------------
			return UpdateQuote(parentObj)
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
// unassigns a Policy on a Quote
//----------------------------------------------------------------------------
func UnassignPolicyFromQuote(quoteId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

		//----------------------------------------------------------------------------
		// assign an empty Policy to the Policy
		//----------------------------------------------------------------------------
		parentObj.Policy = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Policy
		//----------------------------------------------------------------------------
		parentObj.PolicyId = nil;

		//----------------------------------------------------------------------------
		// save the Quote
		//----------------------------------------------------------------------------
		return UpdateQuote(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more underwritingDecisionsIds as a UnderwritingDecisions to a Quote
//----------------------------------------------------------------------------
func AddUnderwritingDecisionsToQuote ( quoteId uuid.UUID, underwritingDecisionsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

		for _, underwritingDecisionsId:= range underwritingDecisionsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.UnderwritingDecision

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a UnderwritingDecision
			// with a matching underwritingDecisionsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , underwritingDecisionsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the UnderwritingDecisions using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("UnderwritingDecisions").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addUnderwritingDecisionsToQuote",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "UnderwritingDecisions", underwritingDecisionsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addUnderwritingDecisionsToQuote",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Quote from the gorm
		//----------------------------------------------------------------------------
		return GetQuote(quoteId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more underwritingDecisionsIds as a UnderwritingDecisions from a Quote
//----------------------------------------------------------------------------
func RemoveUnderwritingDecisionsFromQuote( quoteId uuid.UUID, underwritingDecisionsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Quote with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetQuote(quoteId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Quote so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Quote)

		for _, underwritingDecisionsId:= range underwritingDecisionsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.UnderwritingDecision

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a UnderwritingDecision
			// with a matching underwritingDecisionsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , underwritingDecisionsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove UnderwritingDecisionObj from the UnderwritingDecisions array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("UnderwritingDecisions").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeUnderwritingDecisionsFromQuote",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "UnderwritingDecisions", underwritingDecisionsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeUnderwritingDecisionsFromQuote",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Quote from the gorm
		//----------------------------------------------------------------------------
		return GetQuote(quoteId)

	} else {
		return parentRequestResult
	}
}

