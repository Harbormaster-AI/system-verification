
package controller

import (
    InsuranceProductDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to InsuranceProductDAO for database creation
// ----------------------------------------------------------------------------
func CreateInsuranceProduct(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty InsuranceProduct model
	// ----------------------------------------------------------------------------
	data := model.InsuranceProduct{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a InsuranceProduct model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct data access object to create
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.CreateInsuranceProduct( data )
	
	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res,_ := json.Marshal(requestResult)

	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

// ----------------------------------------------------------------------------
// Get controller, delegates to InsuranceProductDAO to find the relevant InsuranceProduct
// ----------------------------------------------------------------------------
func GetInsuranceProduct(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.GetInsuranceProduct(data.Id)
	
	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res,_ := json.Marshal(requestResult)

	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}


// ----------------------------------------------------------------------------
// GetAll controller, delegates to InsuranceProductDAO for database read of all InsuranceProducts
// ----------------------------------------------------------------------------
func GetAllInsuranceProduct(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.GetAllInsuranceProduct()
	
	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res,_ := json.Marshal(requestResult)

	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

// ----------------------------------------------------------------------------
// Update controller, delegates to InsuranceProductDAO for database save
// ----------------------------------------------------------------------------
func UpdateInsuranceProduct(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty InsuranceProduct model
	// ----------------------------------------------------------------------------
	var data = model.InsuranceProduct{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a InsuranceProduct model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.UpdateInsuranceProduct(data)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

// ----------------------------------------------------------------------------
// Delete controller, delegates to InsuranceProductDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteInsuranceProduct(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := InsuranceProductDAO.DeleteInsuranceProduct(data.Id)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

	// ----------------------------------------------------------------------------
	// assigns a Insurer on a InsuranceProduct
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignInsurerToInsuranceProduct(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct DAO
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.AssignInsurerToInsuranceProduct(data.ParentId, data.ChildId)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

	// ----------------------------------------------------------------------------
	// unassigns a Insurer on a InsuranceProduct
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignInsurerFromInsuranceProduct( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct DAO
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.UnassignInsurerFromInsuranceProduct(data.ParentId)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}


	// ----------------------------------------------------------------------------
	// adds one or more coverageDefinitionsIds as a CoverageDefinitions to a InsuranceProduct
	// ----------------------------------------------------------------------------
func AddCoverageDefinitionsToInsuranceProduct(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty AddToRequest model
	// ----------------------------------------------------------------------------
	data := model.AddToRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AddToRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct DAO
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.AddCoverageDefinitionsToInsuranceProduct(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}

	// ----------------------------------------------------------------------------
	// removes one or more coverageDefinitionsIds as a CoverageDefinitions from a InsuranceProduct
	// delegates via URI to an ORM handler
	// ----------------------------------------------------------------------------
func RemoveCoverageDefinitionsFromInsuranceProduct(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty RemoveFromRequest model
	// ----------------------------------------------------------------------------
	data := model.RemoveFromRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a RemoveFromRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the InsuranceProduct DAO
	// ----------------------------------------------------------------------------
	requestResult := InsuranceProductDAO.RemoveCoverageDefinitionsFromInsuranceProduct(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}
		
