
package dao

import (
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "fmt"
    "strings"
    "github.com/google/uuid"
)


func init() {
	fmt.Println( strings.ToTitle( "Initializing InsurerDAO..." ) )
}

//----------------------------------------------------------------------------
// CreateInsurer - creates a new db entry
//----------------------------------------------------------------------------
func CreateInsurer(obj model.Insurer)(utils.RequestResult){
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
	    createMsg = fmt.Sprintf( "Created a Insurer with ID=%v", obj.ID )
	    success = true
	} else {
		createMsg = fmt.Sprintf( "Failed trying to create a Insurer. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        createMsg,
        Call:       "CreateInsurer",
        Data:       obj,
    }
}


//----------------------------------------------------------------------------
// GetInsurer - returns the matching the provided identifier
//----------------------------------------------------------------------------
func GetInsurer(id uuid.UUID)(utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Pass the reference to the ORM to create
	//----------------------------------------------------------------------------
	var obj model.Insurer

	//----------------------------------------------------------------------------
	// Retrieve the 1st occurrence from the ORM of a Insurer with a matching ID
	//----------------------------------------------------------------------------
	result := utils.GetDB().First(&obj, id).Error // find first using identifier

	if result == nil {
	    getMsg = fmt.Sprintf( "Retrieved a Insurer using ID=%v", id )
	    success = true
	} else {
		getMsg = fmt.Sprintf( "Failed trying to retrieve a Insurer using ID=%v", id )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getMsg,
        Call:       "GetInsurer",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// GetAllInsurer - returns all
//----------------------------------------------------------------------------
func GetAllInsurer()(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var getAllMsg string
	var success bool
	var objs []model.Insurer

	//----------------------------------------------------------------------------
	// Request the ORM to find all Insurer
	//----------------------------------------------------------------------------
	result := utils.GetDB().Find(&objs).Error // find all

	if result == nil {
	    getAllMsg = "Retrieved all Insurer"
	    success = true
	} else {
		getAllMsg = fmt.Sprintf( "Failed trying to retrieve all Insurer. Result: %s", result )
		success = false
	}

    return utils.RequestResult{
        Success:    success,
        Msg:        getAllMsg,
        Call:       "GetAllInsurer",
        Data:       objs,
    }

}

//----------------------------------------------------------------------------
// UpdateInsurer - updates matching the provided identifier
//----------------------------------------------------------------------------
func UpdateInsurer(obj model.Insurer)(requestResult utils.RequestResult){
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
	    updateMsg = fmt.Sprintf( "Updated a Insurer using ID=%v", obj.ID )
	    success = true
	} else {
		updateMsg = fmt.Sprintf( "Failed trying to update a Insurer using ID=%v", obj.ID )
		success = false
	}

	return utils.RequestResult{
        Success:    success,
        Msg:        updateMsg,
        Call:       "UpdateInsurer",
        Data:       obj,
    }

}

//----------------------------------------------------------------------------
// DeleteInsurer - deletes matching the provided identifier
//----------------------------------------------------------------------------
func DeleteInsurer(id uuid.UUID)(requestResult utils.RequestResult){
	//----------------------------------------------------------------------------
	// variable initialization
	//----------------------------------------------------------------------------
	var deleteMsg string
	var success bool

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	requestResult = GetInsurer(id)

	if requestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		obj,_ := requestResult.Data.(model.Insurer)

		//----------------------------------------------------------------------------
		// Make call to the ORM to delete
		//----------------------------------------------------------------------------
		result := utils.GetDB().Delete(&obj).Error // pass pointer of data to Delete

		if result == nil {
		    deleteMsg = fmt.Sprintf( "Deleted a Insurer using ID=%v", id )
		    success = true
		} else {
			deleteMsg = fmt.Sprintf( "Failed trying to delete a Insurer using ID=%v", id )
			success = false
		}

        requestResult = utils.RequestResult{
            Success:    success,
            Msg:        deleteMsg,
            Call:       "DeleteInsurer",
            Data:       requestResult.Data,
        }

	}

	return requestResult
}



//----------------------------------------------------------------------------
// adds one or more productsIds as a Products to a Insurer
//----------------------------------------------------------------------------
func AddProductsToInsurer ( insurerId uuid.UUID, productsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, productsId:= range productsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.InsuranceProduct

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a InsuranceProduct
			// with a matching productsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , productsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the Products using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("Products").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addProductsToInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Products", productsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addProductsToInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more productsIds as a Products from a Insurer
//----------------------------------------------------------------------------
func RemoveProductsFromInsurer( insurerId uuid.UUID, productsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, productsId:= range productsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.InsuranceProduct

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a InsuranceProduct
			// with a matching productsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , productsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove InsuranceProductObj from the Products array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("Products").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeProductsFromInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Products", productsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeProductsFromInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more distributionPartnersIds as a DistributionPartners to a Insurer
//----------------------------------------------------------------------------
func AddDistributionPartnersToInsurer ( insurerId uuid.UUID, distributionPartnersIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, distributionPartnersId:= range distributionPartnersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Distributor

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Distributor
			// with a matching distributionPartnersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , distributionPartnersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the DistributionPartners using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("DistributionPartners").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addDistributionPartnersToInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "DistributionPartners", distributionPartnersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addDistributionPartnersToInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more distributionPartnersIds as a DistributionPartners from a Insurer
//----------------------------------------------------------------------------
func RemoveDistributionPartnersFromInsurer( insurerId uuid.UUID, distributionPartnersIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, distributionPartnersId:= range distributionPartnersIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.Distributor

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a Distributor
			// with a matching distributionPartnersId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , distributionPartnersId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove DistributorObj from the DistributionPartners array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("DistributionPartners").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeDistributionPartnersFromInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "DistributionPartners", distributionPartnersId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeDistributionPartnersFromInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more policiesIds as a Policies to a Insurer
//----------------------------------------------------------------------------
func AddPoliciesToInsurer ( insurerId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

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
                        Call:    "addPoliciesToInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addPoliciesToInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more policiesIds as a Policies from a Insurer
//----------------------------------------------------------------------------
func RemovePoliciesFromInsurer( insurerId uuid.UUID, policiesIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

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
                        Call:    "removePoliciesFromInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Policies", policiesId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removePoliciesFromInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more claimsIds as a Claims to a Insurer
//----------------------------------------------------------------------------
func AddClaimsToInsurer ( insurerId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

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
                        Call:    "addClaimsToInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addClaimsToInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more claimsIds as a Claims from a Insurer
//----------------------------------------------------------------------------
func RemoveClaimsFromInsurer( insurerId uuid.UUID, claimsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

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
                        Call:    "removeClaimsFromInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "Claims", claimsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeClaimsFromInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// adds one or more reinsuranceAgreementsIds as a ReinsuranceAgreements to a Insurer
//----------------------------------------------------------------------------
func AddReinsuranceAgreementsToInsurer ( insurerId uuid.UUID, reinsuranceAgreementsIds []uuid.UUID )(utils.RequestResult) {

	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, reinsuranceAgreementsId:= range reinsuranceAgreementsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ReinsuranceAgreement

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ReinsuranceAgreement
			// with a matching reinsuranceAgreementsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , reinsuranceAgreementsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// append to the ReinsuranceAgreements using the gorm mechanism
				//----------------------------------------------------------------------------
                if err := utils.GetDB().Model(&parentObj).Association("ReinsuranceAgreements").Append(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "addReinsuranceAgreementsToInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ReinsuranceAgreements", reinsuranceAgreementsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "addReinsuranceAgreementsToInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

//----------------------------------------------------------------------------
// removes one or more reinsuranceAgreementsIds as a ReinsuranceAgreements from a Insurer
//----------------------------------------------------------------------------
func RemoveReinsuranceAgreementsFromInsurer( insurerId uuid.UUID, reinsuranceAgreementsIds []uuid.UUID )(utils.RequestResult) {
	//----------------------------------------------------------------------------
	// Obtain the Insurer with the matching identifier
	//----------------------------------------------------------------------------
	parentRequestResult := GetInsurer(insurerId)

	if parentRequestResult.Success {
		//----------------------------------------------------------------------------
		// Need to cast the interface to a model.Insurer so the ORM can figure
		// out which table to deal with
		//----------------------------------------------------------------------------
		parentObj,_ := parentRequestResult.Data. (model.Insurer)

		for _, reinsuranceAgreementsId:= range reinsuranceAgreementsIds {
			//----------------------------------------------------------------------------
			// Pass the reference to the ORM to get
			//----------------------------------------------------------------------------
			var childObj model.ReinsuranceAgreement

			//----------------------------------------------------------------------------
			// Retrieve the 1st occurrence from the ORM of a ReinsuranceAgreement
			// with a matching reinsuranceAgreementsId
			//----------------------------------------------------------------------------
			childRequestResult := utils.GetDB().First(&childObj , reinsuranceAgreementsId).Error // find first using identifier

			if childRequestResult == nil {
				//----------------------------------------------------------------------------
				// remove ReinsuranceAgreementObj from the ReinsuranceAgreements array, but wont delete it from db
				//----------------------------------------------------------------------------
				if err := utils.GetDB().Model(&parentObj).Association("ReinsuranceAgreements").Delete(&childObj); err != nil {
                    return utils.RequestResult {
                        Success: false,
                        Msg:     err.Error(),
                        Call:    "removeReinsuranceAgreementsFromInsurer",
                        Data:    nil,
                    }
                }
			} else {
				msg := fmt.Sprintf( "Failed trying to read %s using ID=%v", "ReinsuranceAgreements", reinsuranceAgreementsId )

                return utils.RequestResult{
                    Success:    false,
                    Msg:        msg,
                    Call:       "removeReinsuranceAgreementsFromInsurer",
                    Data:       childObj,
                }
			}
		}

		//----------------------------------------------------------------------------
		// retrieve the modified Insurer from the gorm
		//----------------------------------------------------------------------------
		return GetInsurer(insurerId)

	} else {
		return parentRequestResult
	}
}

