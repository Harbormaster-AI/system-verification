
package controller

import (
    UnderwritingDecisionDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to UnderwritingDecisionDAO for database creation
// ----------------------------------------------------------------------------
func CreateUnderwritingDecision(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty UnderwritingDecision model
	// ----------------------------------------------------------------------------
	data := model.UnderwritingDecision{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a UnderwritingDecision model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision data access object to create
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.CreateUnderwritingDecision( data )
	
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
// Get controller, delegates to UnderwritingDecisionDAO to find the relevant UnderwritingDecision
// ----------------------------------------------------------------------------
func GetUnderwritingDecision(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.GetUnderwritingDecision(data.Id)
	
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
// GetAll controller, delegates to UnderwritingDecisionDAO for database read of all UnderwritingDecisions
// ----------------------------------------------------------------------------
func GetAllUnderwritingDecision(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.GetAllUnderwritingDecision()
	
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
// Update controller, delegates to UnderwritingDecisionDAO for database save
// ----------------------------------------------------------------------------
func UpdateUnderwritingDecision(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty UnderwritingDecision model
	// ----------------------------------------------------------------------------
	var data = model.UnderwritingDecision{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a UnderwritingDecision model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.UpdateUnderwritingDecision(data)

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
// Delete controller, delegates to UnderwritingDecisionDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteUnderwritingDecision(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := UnderwritingDecisionDAO.DeleteUnderwritingDecision(data.Id)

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
	// assigns a Quote on a UnderwritingDecision
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignQuoteToUnderwritingDecision(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.AssignQuoteToUnderwritingDecision(data.ParentId, data.ChildId)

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
	// unassigns a Quote on a UnderwritingDecision
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignQuoteFromUnderwritingDecision( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.UnassignQuoteFromUnderwritingDecision(data.ParentId)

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
	// assigns a Underwriter on a UnderwritingDecision
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignUnderwriterToUnderwritingDecision(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.AssignUnderwriterToUnderwritingDecision(data.ParentId, data.ChildId)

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
	// unassigns a Underwriter on a UnderwritingDecision
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignUnderwriterFromUnderwritingDecision( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the UnderwritingDecision DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwritingDecisionDAO.UnassignUnderwriterFromUnderwritingDecision(data.ParentId)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}


