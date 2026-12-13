
package controller

import (
    SubrogationRecoveryDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to SubrogationRecoveryDAO for database creation
// ----------------------------------------------------------------------------
func CreateSubrogationRecovery(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty SubrogationRecovery model
	// ----------------------------------------------------------------------------
	data := model.SubrogationRecovery{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a SubrogationRecovery model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery data access object to create
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.CreateSubrogationRecovery( data )
	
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
// Get controller, delegates to SubrogationRecoveryDAO to find the relevant SubrogationRecovery
// ----------------------------------------------------------------------------
func GetSubrogationRecovery(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.GetSubrogationRecovery(data.Id)
	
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
// GetAll controller, delegates to SubrogationRecoveryDAO for database read of all SubrogationRecoverys
// ----------------------------------------------------------------------------
func GetAllSubrogationRecovery(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.GetAllSubrogationRecovery()
	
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
// Update controller, delegates to SubrogationRecoveryDAO for database save
// ----------------------------------------------------------------------------
func UpdateSubrogationRecovery(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty SubrogationRecovery model
	// ----------------------------------------------------------------------------
	var data = model.SubrogationRecovery{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a SubrogationRecovery model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.UpdateSubrogationRecovery(data)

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
// Delete controller, delegates to SubrogationRecoveryDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteSubrogationRecovery(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := SubrogationRecoveryDAO.DeleteSubrogationRecovery(data.Id)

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
	// assigns a Claim on a SubrogationRecovery
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignClaimToSubrogationRecovery(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.AssignClaimToSubrogationRecovery(data.ParentId, data.ChildId)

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
	// unassigns a Claim on a SubrogationRecovery
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignClaimFromSubrogationRecovery( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.UnassignClaimFromSubrogationRecovery(data.ParentId)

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
	// assigns a Exposure on a SubrogationRecovery
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignExposureToSubrogationRecovery(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.AssignExposureToSubrogationRecovery(data.ParentId, data.ChildId)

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
	// unassigns a Exposure on a SubrogationRecovery
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignExposureFromSubrogationRecovery( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.UnassignExposureFromSubrogationRecovery(data.ParentId)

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
	// assigns a Counterparty on a SubrogationRecovery
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignCounterpartyToSubrogationRecovery(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.AssignCounterpartyToSubrogationRecovery(data.ParentId, data.ChildId)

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
	// unassigns a Counterparty on a SubrogationRecovery
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignCounterpartyFromSubrogationRecovery( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the SubrogationRecovery DAO
	// ----------------------------------------------------------------------------
	requestResult := SubrogationRecoveryDAO.UnassignCounterpartyFromSubrogationRecovery(data.ParentId)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}


