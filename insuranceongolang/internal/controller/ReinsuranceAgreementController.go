
package controller

import (
    ReinsuranceAgreementDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to ReinsuranceAgreementDAO for database creation
// ----------------------------------------------------------------------------
func CreateReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty ReinsuranceAgreement model
	// ----------------------------------------------------------------------------
	data := model.ReinsuranceAgreement{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a ReinsuranceAgreement model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement data access object to create
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.CreateReinsuranceAgreement( data )
	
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
// Get controller, delegates to ReinsuranceAgreementDAO to find the relevant ReinsuranceAgreement
// ----------------------------------------------------------------------------
func GetReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.GetReinsuranceAgreement(data.Id)
	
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
// GetAll controller, delegates to ReinsuranceAgreementDAO for database read of all ReinsuranceAgreements
// ----------------------------------------------------------------------------
func GetAllReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.GetAllReinsuranceAgreement()
	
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
// Update controller, delegates to ReinsuranceAgreementDAO for database save
// ----------------------------------------------------------------------------
func UpdateReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty ReinsuranceAgreement model
	// ----------------------------------------------------------------------------
	var data = model.ReinsuranceAgreement{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a ReinsuranceAgreement model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.UpdateReinsuranceAgreement(data)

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
// Delete controller, delegates to ReinsuranceAgreementDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := ReinsuranceAgreementDAO.DeleteReinsuranceAgreement(data.Id)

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
	// assigns a Insurer on a ReinsuranceAgreement
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignInsurerToReinsuranceAgreement(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement DAO
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.AssignInsurerToReinsuranceAgreement(data.ParentId, data.ChildId)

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
	// unassigns a Insurer on a ReinsuranceAgreement
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignInsurerFromReinsuranceAgreement( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement DAO
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.UnassignInsurerFromReinsuranceAgreement(data.ParentId)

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
	// adds one or more policiesIds as a Policies to a ReinsuranceAgreement
	// ----------------------------------------------------------------------------
func AddPoliciesToReinsuranceAgreement(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty AddToRequest model
	// ----------------------------------------------------------------------------
	data := model.AddToRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AddToRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement DAO
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.AddPoliciesToReinsuranceAgreement(data.ParentId, data.ChildIds)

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
	// removes one or more policiesIds as a Policies from a ReinsuranceAgreement
	// delegates via URI to an ORM handler
	// ----------------------------------------------------------------------------
func RemovePoliciesFromReinsuranceAgreement(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty RemoveFromRequest model
	// ----------------------------------------------------------------------------
	data := model.RemoveFromRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a RemoveFromRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ReinsuranceAgreement DAO
	// ----------------------------------------------------------------------------
	requestResult := ReinsuranceAgreementDAO.RemovePoliciesFromReinsuranceAgreement(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}
		
