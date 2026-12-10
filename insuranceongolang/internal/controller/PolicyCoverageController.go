
package controller

import (
    PolicyCoverageDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to PolicyCoverageDAO for database creation
// ----------------------------------------------------------------------------
func CreatePolicyCoverage(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty PolicyCoverage model
	// ----------------------------------------------------------------------------
	data := model.PolicyCoverage{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a PolicyCoverage model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage data access object to create
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.CreatePolicyCoverage( data )
	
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
// Get controller, delegates to PolicyCoverageDAO to find the relevant PolicyCoverage
// ----------------------------------------------------------------------------
func GetPolicyCoverage(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.GetPolicyCoverage(data.Id)
	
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
// GetAll controller, delegates to PolicyCoverageDAO for database read of all PolicyCoverages
// ----------------------------------------------------------------------------
func GetAllPolicyCoverage(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.GetAllPolicyCoverage()
	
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
// Update controller, delegates to PolicyCoverageDAO for database save
// ----------------------------------------------------------------------------
func UpdatePolicyCoverage(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty PolicyCoverage model
	// ----------------------------------------------------------------------------
	var data = model.PolicyCoverage{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a PolicyCoverage model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.UpdatePolicyCoverage(data)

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
// Delete controller, delegates to PolicyCoverageDAO for database deletion
// ----------------------------------------------------------------------------
func DeletePolicyCoverage(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := PolicyCoverageDAO.DeletePolicyCoverage(data.Id)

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
	// assigns a Policy on a PolicyCoverage
	// delegates to an ORM handler
	// ----------------------------------------------------------------------------
func AssignPolicyToPolicyCoverage(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty AssignRequest model
	// ----------------------------------------------------------------------------
	data := model.AssignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AssignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage DAO
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.AssignPolicyToPolicyCoverage(data.ParentId, data.ChildId)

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
	// unassigns a Policy on a PolicyCoverage
	// delegates to the ORM handler
	// ----------------------------------------------------------------------------
func UnassignPolicyFromPolicyCoverage( w http.ResponseWriter, r *http.Request ) {

	// ----------------------------------------------------------------------------
	// Initialize an empty UnassignRequest model
	// ----------------------------------------------------------------------------
	data := model.UnassignRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a UnassignRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage DAO
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.UnassignPolicyFromPolicyCoverage(data.ParentId)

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
	// adds one or more insuredObjectsIds as a InsuredObjects to a PolicyCoverage
	// ----------------------------------------------------------------------------
func AddInsuredObjectsToPolicyCoverage(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty AddToRequest model
	// ----------------------------------------------------------------------------
	data := model.AddToRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AddToRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage DAO
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.AddInsuredObjectsToPolicyCoverage(data.ParentId, data.ChildIds)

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
	// removes one or more insuredObjectsIds as a InsuredObjects from a PolicyCoverage
	// delegates via URI to an ORM handler
	// ----------------------------------------------------------------------------
func RemoveInsuredObjectsFromPolicyCoverage(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty RemoveFromRequest model
	// ----------------------------------------------------------------------------
	data := model.RemoveFromRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a RemoveFromRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the PolicyCoverage DAO
	// ----------------------------------------------------------------------------
	requestResult := PolicyCoverageDAO.RemoveInsuredObjectsFromPolicyCoverage(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}
		
