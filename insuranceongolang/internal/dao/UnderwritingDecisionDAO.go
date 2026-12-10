
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing UnderwritingDecisionDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateUnderwritingDecision - creates a new db entry
//----------------------------------------------------------------------------
func CreateUnderwritingDecision(obj model.UnderwritingDecision)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a UnderwritingDecision with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a UnderwritingDecision. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateUnderwritingDecision",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetUnderwritingDecision - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetUnderwritingDecision(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.UnderwritingDecision

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a UnderwritingDecision with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a UnderwritingDecision using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a UnderwritingDecision using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetUnderwritingDecision",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllUnderwritingDecision - returns all
//----------------------------------------------------------------------------
func GetAllUnderwritingDecision()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.UnderwritingDecision

	//----------------------------------------------------------------------------
	// Request the ORM to find all UnderwritingDecision
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all UnderwritingDecision"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all UnderwritingDecision. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllUnderwritingDecision",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateUnderwritingDecision - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateUnderwritingDecision(obj model.UnderwritingDecision)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a UnderwritingDecision using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a UnderwritingDecision using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateUnderwritingDecision",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteUnderwritingDecision - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteUnderwritingDecision(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the UnderwritingDecision with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetUnderwritingDecision(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.UnderwritingDecision so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.UnderwritingDecision)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a UnderwritingDecision using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a UnderwritingDecision using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteUnderwritingDecision",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Quote on a UnderwritingDecision
//----------------------------------------------------------------------------
func AssignQuoteToUnderwritingDecision( underwritingDecisionId uuid.UUID, quoteId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the UnderwritingDecision with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetUnderwritingDecision(underwritingDecisionId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.UnderwritingDecision so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.UnderwritingDecision)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Quote

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Quote with a
		// matching quoteId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, quoteId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Quote	to the UnderwritingDecision
			//----------------------------------------------------------------------------
			parentObj.Quote = &childObj

			//----------------------------------------------------------------------------
			// save the UnderwritingDecision
			//----------------------------------------------------------------------------
			return UpdateUnderwritingDecision(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Quote", quoteId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignQuote",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Quote on a UnderwritingDecision
//----------------------------------------------------------------------------
func UnassignQuoteFromUnderwritingDecision(underwritingDecisionId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the UnderwritingDecision with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetUnderwritingDecision(underwritingDecisionId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.UnderwritingDecision so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.UnderwritingDecision)

		//----------------------------------------------------------------------------
		// assign an empty Quote to the Quote
		//----------------------------------------------------------------------------
		parentObj.Quote = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Quote
		//----------------------------------------------------------------------------
		parentObj.QuoteId = nil;

		//----------------------------------------------------------------------------
		// save the UnderwritingDecision
		//----------------------------------------------------------------------------
		return UpdateUnderwritingDecision(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Underwriter on a UnderwritingDecision
//----------------------------------------------------------------------------
func AssignUnderwriterToUnderwritingDecision( underwritingDecisionId uuid.UUID, underwriterId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the UnderwritingDecision with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetUnderwritingDecision(underwritingDecisionId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.UnderwritingDecision so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.UnderwritingDecision)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Underwriter

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Underwriter with a
		// matching underwriterId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, underwriterId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Underwriter	to the UnderwritingDecision
			//----------------------------------------------------------------------------
			parentObj.Underwriter = &childObj

			//----------------------------------------------------------------------------
			// save the UnderwritingDecision
			//----------------------------------------------------------------------------
			return UpdateUnderwritingDecision(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Underwriter", underwriterId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignUnderwriter",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Underwriter on a UnderwritingDecision
//----------------------------------------------------------------------------
func UnassignUnderwriterFromUnderwritingDecision(underwritingDecisionId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the UnderwritingDecision with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetUnderwritingDecision(underwritingDecisionId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.UnderwritingDecision so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.UnderwritingDecision)

		//----------------------------------------------------------------------------
		// assign an empty Underwriter to the Underwriter
		//----------------------------------------------------------------------------
		parentObj.Underwriter = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Underwriter
		//----------------------------------------------------------------------------
		parentObj.UnderwriterId = nil;

		//----------------------------------------------------------------------------
		// save the UnderwritingDecision
		//----------------------------------------------------------------------------
		return UpdateUnderwritingDecision(parentObj)

	} else {
		return parentRequestResult
	}

}


