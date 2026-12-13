
package controller

import (
    CoverageDefinitionDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to CoverageDefinitionDAO for database creation
// ----------------------------------------------------------------------------
func CreateCoverageDefinition(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty CoverageDefinition model
	// ----------------------------------------------------------------------------
	data := model.CoverageDefinition{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a CoverageDefinition model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition data access object to create
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.CreateCoverageDefinition( data )
	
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
// Get controller, delegates to CoverageDefinitionDAO to find the relevant CoverageDefinition
// ----------------------------------------------------------------------------
func GetCoverageDefinition(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.GetCoverageDefinition(data.Id)
	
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
// GetAll controller, delegates to CoverageDefinitionDAO for database read of all CoverageDefinitions
// ----------------------------------------------------------------------------
func GetAllCoverageDefinition(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.GetAllCoverageDefinition()
	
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
// Update controller, delegates to CoverageDefinitionDAO for database save
// ----------------------------------------------------------------------------
func UpdateCoverageDefinition(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty CoverageDefinition model
	// ----------------------------------------------------------------------------
	var data = model.CoverageDefinition{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a CoverageDefinition model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.UpdateCoverageDefinition(data)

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
// Delete controller, delegates to CoverageDefinitionDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteCoverageDefinition(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := CoverageDefinitionDAO.DeleteCoverageDefinition(data.Id)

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
	// assigns a Product on a CoverageDefinition
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignProductToCoverageDefinition(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition DAO
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.AssignProductToCoverageDefinition(data.ParentId, data.ChildId)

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
	// unassigns a Product on a CoverageDefinition
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignProductFromCoverageDefinition( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the CoverageDefinition DAO
	// ----------------------------------------------------------------------------
	requestResult := CoverageDefinitionDAO.UnassignProductFromCoverageDefinition(data.ParentId)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}


