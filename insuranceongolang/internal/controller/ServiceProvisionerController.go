
package controller

import (
    ServiceProvisionerDAO "insuranceongolang/internal/dao"
    "insuranceongolang/internal/model"
    "insuranceongolang/internal/utils"
    "net/http"
    "encoding/json"
    "log"
)

// ----------------------------------------------------------------------------
// Create controller, delegates to ServiceProvisionerDAO for database creation
// ----------------------------------------------------------------------------
func CreateServiceProvisioner(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty ServiceProvisioner model
	// ----------------------------------------------------------------------------
	data := model.ServiceProvisioner{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a ServiceProvisioner model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner data access object to create
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.CreateServiceProvisioner( data )
	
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
// Get controller, delegates to ServiceProvisionerDAO to find the relevant ServiceProvisioner
// ----------------------------------------------------------------------------
func GetServiceProvisioner(w http.ResponseWriter, r *http.Request) {

	// ----------------------------------------------------------------------------
	// Initialize an empty GetRequest model
	// ----------------------------------------------------------------------------
	data := model.GetRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a GetRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner data access object
	// find the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.GetServiceProvisioner(data.Id)
	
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
// GetAll controller, delegates to ServiceProvisionerDAO for database read of all ServiceProvisioners
// ----------------------------------------------------------------------------
func GetAllServiceProvisioner(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner data access object to get all
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.GetAllServiceProvisioner()
	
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
// Update controller, delegates to ServiceProvisionerDAO for database save
// ----------------------------------------------------------------------------
func UpdateServiceProvisioner(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty ServiceProvisioner model
	// ----------------------------------------------------------------------------
	var data = model.ServiceProvisioner{}
	
	// ----------------------------------------------------------------------------
	// Parse the body into a ServiceProvisioner model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner data access object
	// update the one with the matching identifier
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.UpdateServiceProvisioner(data)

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
// Delete controller, delegates to ServiceProvisionerDAO for database deletion
// ----------------------------------------------------------------------------
func DeleteServiceProvisioner(w http.ResponseWriter, r *http.Request) {
	// ----------------------------------------------------------------------------
	// Initialize an empty DeleteRequest model
	// ----------------------------------------------------------------------------
	data := model.DeleteRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a DeleteRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner data access object
	// delete the one with the matching identifier
	// ----------------------------------------------------------------------------	
	requestResult := ServiceProvisionerDAO.DeleteServiceProvisioner(data.Id)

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
	// adds one or more claimsIds as a Claims to a ServiceProvisioner
	// ----------------------------------------------------------------------------
func AddClaimsToServiceProvisioner(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty AddToRequest model
	// ----------------------------------------------------------------------------
	data := model.AddToRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a AddToRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner DAO
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.AddClaimsToServiceProvisioner(data.ParentId, data.ChildIds)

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
	// removes one or more claimsIds as a Claims from a ServiceProvisioner
	// delegates via URI to an ORM handler
	// ----------------------------------------------------------------------------
func RemoveClaimsFromServiceProvisioner(w http.ResponseWriter, r *http.Request)  {

	// ----------------------------------------------------------------------------
	// Initialize an empty RemoveFromRequest model
	// ----------------------------------------------------------------------------
	data := model.RemoveFromRequest{}

	// ----------------------------------------------------------------------------
	// Parse the body into a RemoveFromRequest model structure
	// ----------------------------------------------------------------------------
	utils.ParseBody(r, &data)

	// ----------------------------------------------------------------------------
	// Delegate to the ServiceProvisioner DAO
	// ----------------------------------------------------------------------------
	requestResult := ServiceProvisionerDAO.RemoveClaimsFromServiceProvisioner(data.ParentId, data.ChildIds)

	// ----------------------------------------------------------------------------
	// Marshal the model into a JSON object
	// ----------------------------------------------------------------------------
	res, _ := json.Marshal(requestResult)
	w.WriteHeader(http.StatusOK)
	if _, err := w.Write(res); err != nil {
        log.Printf("Failed to write response: %v", err)
    }
}
		
