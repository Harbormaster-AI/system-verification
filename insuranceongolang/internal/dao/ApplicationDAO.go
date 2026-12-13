
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing ApplicationDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateApplication - creates a new db entry
//----------------------------------------------------------------------------
func CreateApplication(obj model.Application)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Application with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Application. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateApplication",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetApplication - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetApplication(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Application

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Application with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Application using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Application using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetApplication",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllApplication - returns all
//----------------------------------------------------------------------------
func GetAllApplication()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Application

	//----------------------------------------------------------------------------
	// Request the ORM to find all Application
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Application"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Application. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllApplication",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateApplication - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateApplication(obj model.Application)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Application using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Application using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateApplication",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteApplication - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteApplication(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetApplication(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Application)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Application using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Application using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteApplication",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}


//----------------------------------------------------------------------------
// assigns a Customer on a Application
//----------------------------------------------------------------------------
func AssignCustomerToApplication( applicationId uuid.UUID, customerId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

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
			// assign the Customer	to the Application
			//----------------------------------------------------------------------------
			parentObj.Customer = &childObj

			//----------------------------------------------------------------------------
			// save the Application
			//----------------------------------------------------------------------------
			return UpdateApplication(parentObj)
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
// unassigns a Customer on a Application
//----------------------------------------------------------------------------
func UnassignCustomerFromApplication(applicationId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// assign an empty Customer to the Customer
		//----------------------------------------------------------------------------
		parentObj.Customer = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Customer
		//----------------------------------------------------------------------------
		parentObj.CustomerId = nil;

		//----------------------------------------------------------------------------
		// save the Application
		//----------------------------------------------------------------------------
		return UpdateApplication(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Product on a Application
//----------------------------------------------------------------------------
func AssignProductToApplication( applicationId uuid.UUID, productId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.InsuranceProduct

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a InsuranceProduct with a
		// matching productId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, productId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Product	to the Application
			//----------------------------------------------------------------------------
			parentObj.Product = &childObj

			//----------------------------------------------------------------------------
			// save the Application
			//----------------------------------------------------------------------------
			return UpdateApplication(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Product", productId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignProduct",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Product on a Application
//----------------------------------------------------------------------------
func UnassignProductFromApplication(applicationId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// assign an empty InsuranceProduct to the Product
		//----------------------------------------------------------------------------
		parentObj.Product = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Product
		//----------------------------------------------------------------------------
		parentObj.ProductId = nil;

		//----------------------------------------------------------------------------
		// save the Application
		//----------------------------------------------------------------------------
		return UpdateApplication(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a Distributor on a Application
//----------------------------------------------------------------------------
func AssignDistributorToApplication( applicationId uuid.UUID, distributorId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Distributor

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Distributor with a
		// matching distributorId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, distributorId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the Distributor	to the Application
			//----------------------------------------------------------------------------
			parentObj.Distributor = &childObj

			//----------------------------------------------------------------------------
			// save the Application
			//----------------------------------------------------------------------------
			return UpdateApplication(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Distributor", distributorId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignDistributor",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a Distributor on a Application
//----------------------------------------------------------------------------
func UnassignDistributorFromApplication(applicationId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// assign an empty Distributor to the Distributor
		//----------------------------------------------------------------------------
		parentObj.Distributor = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the Distributor
		//----------------------------------------------------------------------------
		parentObj.DistributorId = nil;

		//----------------------------------------------------------------------------
		// save the Application
		//----------------------------------------------------------------------------
		return UpdateApplication(parentObj)

	} else {
		return parentRequestResult
	}

}

//----------------------------------------------------------------------------
// assigns a SelectedQuote on a Application
//----------------------------------------------------------------------------
func AssignSelectedQuoteToApplication( applicationId uuid.UUID, selectedQuoteId uuid.UUID )(utils.RequestResult){

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// Pass the reference to the ORM to get
		//----------------------------------------------------------------------------
		var childObj model.Quote

		//----------------------------------------------------------------------------
		// Retrieve the 1st occurrence from the ORM of a Quote with a
		// matching selectedQuoteId
		//----------------------------------------------------------------------------
		childRequestResult := utils.GetDB().First(&childObj, selectedQuoteId).Error // find first using identifier

		if childRequestResult == nil {
			//----------------------------------------------------------------------------
			// assign the SelectedQuote	to the Application
			//----------------------------------------------------------------------------
			parentObj.SelectedQuote = &childObj

			//----------------------------------------------------------------------------
			// save the Application
			//----------------------------------------------------------------------------
			return UpdateApplication(parentObj)
		} else {
			msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "SelectedQuote", selectedQuoteId )

            return utils.RequestResult{
                        Success:    false,
                        Msg:        msg,
                        Call:       "assignSelectedQuote",
                        Data:       childObj,
            }
		}
	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// unassigns a SelectedQuote on a Application
//----------------------------------------------------------------------------
func UnassignSelectedQuoteFromApplication(applicationId uuid.UUID)(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		//----------------------------------------------------------------------------
		// assign an empty Quote to the SelectedQuote
		//----------------------------------------------------------------------------
		parentObj.SelectedQuote = nil;

		//----------------------------------------------------------------------------
		// assign  nil to the SelectedQuote
		//----------------------------------------------------------------------------
		parentObj.SelectedQuoteId = nil;

		//----------------------------------------------------------------------------
		// save the Application
		//----------------------------------------------------------------------------
		return UpdateApplication(parentObj)

	} else {
		return parentRequestResult
	}

}


//----------------------------------------------------------------------------
// adds one or more quotesIds as a Quotes to a Application
//----------------------------------------------------------------------------
func AddQuotesToApplication ( applicationId uuid.UUID, quotesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		for _, quotesId:= range quotesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Quote

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Quote
			// with a matching quotesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , quotesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Quotes using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Quotes").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addQuotesToApplication",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Quotes", quotesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addQuotesToApplication",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Application from the gorm
		//----------------------------------------------------------------------------
		return GetApplication(applicationId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more quotesIds as a Quotes from a Application
//----------------------------------------------------------------------------
func RemoveQuotesFromApplication( applicationId uuid.UUID, quotesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Application with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetApplication(applicationId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Application so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Application)

		for _, quotesId:= range quotesIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Quote

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Quote
			// with a matching quotesId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , quotesId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove QuoteObj from the Quotes array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Quotes").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeQuotesFromApplication",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Quotes", quotesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeQuotesFromApplication",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Application from the gorm
		//----------------------------------------------------------------------------
		return GetApplication(applicationId)

	} else {
		return parentRequestResult
	}
}

