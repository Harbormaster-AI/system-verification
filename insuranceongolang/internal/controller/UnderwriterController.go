
package controller

import (
    UnderwriterDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to UnderwriterDAO for database creation
// ----------------------------------------------------------------------------
func CreateUnderwriter(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty Underwriter model
	// ----------------------------------------------------------------------------
	data := model.Underwriter{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a Underwriter model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter data access object to create
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.CreateUnderwriter( data )
	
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
// Get controller, delegates to UnderwriterDAO to find the relevant Underwriter
// ----------------------------------------------------------------------------
func GetUnderwriter(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.GetUnderwriter(data.Id)
	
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
// GetAll controller, delegates to UnderwriterDAO for database read of all Underwriters
// ----------------------------------------------------------------------------
func GetAllUnderwriter(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.GetAllUnderwriter()
	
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
// Update controller, delegates to UnderwriterDAO for database save
// ----------------------------------------------------------------------------
func UpdateUnderwriter(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty Underwriter model
	// ----------------------------------------------------------------------------
	var data = model.Underwriter{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a Underwriter model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.UpdateUnderwriter(data)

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
// Delete controller, delegates to UnderwriterDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteUnderwriter(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := UnderwriterDAO.DeleteUnderwriter(data.Id)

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
	// assigns a Insurer on a Underwriter
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignInsurerToUnderwriter(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.AssignInsurerToUnderwriter(data.ParentId, data.ChildId)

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
	// unassigns a Insurer on a Underwriter
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignInsurerFromUnderwriter( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.UnassignInsurerFromUnderwriter(data.ParentId)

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
	// adds one or more decisionsIds as a Decisions to a Underwriter
	// ----------------------------------------------------------------------------
func AddDecisionsToUnderwriter(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty AddToRequest model
	// ----------------------------------------------------------------------------
	data := model.AddToRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AddToRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.AddDecisionsToUnderwriter(data.ParentId, data.ChildIds)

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
	// removes one or more decisionsIds as a Decisions from a Underwriter
	// delegates via URI to an ORM handler
	// ----------------------------------------------------------------------------
func RemoveDecisionsFromUnderwriter(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty RemoveFromRequest model
	// ----------------------------------------------------------------------------
	data := model.RemoveFromRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a RemoveFromRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the Underwriter DAO
	// ----------------------------------------------------------------------------
	requestResult := UnderwriterDAO.RemoveDecisionsFromUnderwriter(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}
		
