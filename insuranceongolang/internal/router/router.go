package router

import (
    controller "insuranceongolang/internal/controller"
    jsonResponseFormatter "insuranceongolang/internal/response"
    "github.com/gorilla/mux"
)

// Router is exported and used in main.go
func Router() *mux.Router {

    router := mux.NewRouter()

    //----------------------------------------------------------------------------
    // default controllers for health and availability checking
    //----------------------------------------------------------------------------

    router.HandleFunc("/", jsonResponseFormatter.FormatToJSON(controller.Default__)).Methods("GET", "OPTIONS")
    router.HandleFunc("/health", jsonResponseFormatter.FormatToJSON(controller.Health__)).Methods("GET", "OPTIONS")


    //----------------------------------------------------------------------------
    // Insurer Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Insurer/get", jsonResponseFormatter.FormatToJSON(controller.GetInsurer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InsurergetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllInsurer)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Insurer/create", jsonResponseFormatter.FormatToJSON(controller.CreateInsurer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Insurer/update", jsonResponseFormatter.FormatToJSON(controller.UpdateInsurer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteInsurer/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteInsurer)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Insurer/addToProducts/", jsonResponseFormatter.FormatToJSON(controller.AddProductsToInsurer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsurerremoveFromProducts/", jsonResponseFormatter.FormatToJSON(controller.RemoveProductsFromInsurer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Insurer/addToDistributionPartners/", jsonResponseFormatter.FormatToJSON(controller.AddDistributionPartnersToInsurer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsurerremoveFromDistributionPartners/", jsonResponseFormatter.FormatToJSON(controller.RemoveDistributionPartnersFromInsurer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Insurer/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToInsurer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsurerremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromInsurer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Insurer/addToClaims/", jsonResponseFormatter.FormatToJSON(controller.AddClaimsToInsurer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsurerremoveFromClaims/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimsFromInsurer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Insurer/addToReinsuranceAgreements/", jsonResponseFormatter.FormatToJSON(controller.AddReinsuranceAgreementsToInsurer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsurerremoveFromReinsuranceAgreements/", jsonResponseFormatter.FormatToJSON(controller.RemoveReinsuranceAgreementsFromInsurer)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // InsuranceProduct Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuranceProduct/get", jsonResponseFormatter.FormatToJSON(controller.GetInsuranceProduct)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InsuranceProductgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllInsuranceProduct)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/InsuranceProduct/create", jsonResponseFormatter.FormatToJSON(controller.CreateInsuranceProduct)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InsuranceProduct/update", jsonResponseFormatter.FormatToJSON(controller.UpdateInsuranceProduct)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteInsuranceProduct/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteInsuranceProduct)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuranceProduct/assignInsurer", jsonResponseFormatter.FormatToJSON(controller.AssignInsurerToInsuranceProduct)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsuranceProduct/unassignInsurer", jsonResponseFormatter.FormatToJSON(controller.UnassignInsurerFromInsuranceProduct)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuranceProduct/addToCoverageDefinitions/", jsonResponseFormatter.FormatToJSON(controller.AddCoverageDefinitionsToInsuranceProduct)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsuranceProductremoveFromCoverageDefinitions/", jsonResponseFormatter.FormatToJSON(controller.RemoveCoverageDefinitionsFromInsuranceProduct)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // CoverageDefinition Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/CoverageDefinition/get", jsonResponseFormatter.FormatToJSON(controller.GetCoverageDefinition)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/CoverageDefinitiongetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllCoverageDefinition)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/CoverageDefinition/create", jsonResponseFormatter.FormatToJSON(controller.CreateCoverageDefinition)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/CoverageDefinition/update", jsonResponseFormatter.FormatToJSON(controller.UpdateCoverageDefinition)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteCoverageDefinition/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteCoverageDefinition)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/CoverageDefinition/assignProduct", jsonResponseFormatter.FormatToJSON(controller.AssignProductToCoverageDefinition)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CoverageDefinition/unassignProduct", jsonResponseFormatter.FormatToJSON(controller.UnassignProductFromCoverageDefinition)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Distributor Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Distributor/get", jsonResponseFormatter.FormatToJSON(controller.GetDistributor)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DistributorgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllDistributor)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Distributor/create", jsonResponseFormatter.FormatToJSON(controller.CreateDistributor)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Distributor/update", jsonResponseFormatter.FormatToJSON(controller.UpdateDistributor)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteDistributor/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteDistributor)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Distributor/addToInsurers/", jsonResponseFormatter.FormatToJSON(controller.AddInsurersToDistributor)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/DistributorremoveFromInsurers/", jsonResponseFormatter.FormatToJSON(controller.RemoveInsurersFromDistributor)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Distributor/addToAgents/", jsonResponseFormatter.FormatToJSON(controller.AddAgentsToDistributor)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/DistributorremoveFromAgents/", jsonResponseFormatter.FormatToJSON(controller.RemoveAgentsFromDistributor)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Distributor/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToDistributor)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/DistributorremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromDistributor)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Agent Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Agent/get", jsonResponseFormatter.FormatToJSON(controller.GetAgent)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/AgentgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllAgent)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Agent/create", jsonResponseFormatter.FormatToJSON(controller.CreateAgent)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Agent/update", jsonResponseFormatter.FormatToJSON(controller.UpdateAgent)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteAgent/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteAgent)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Agent/assignDistributor", jsonResponseFormatter.FormatToJSON(controller.AssignDistributorToAgent)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Agent/unassignDistributor", jsonResponseFormatter.FormatToJSON(controller.UnassignDistributorFromAgent)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Agent/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToAgent)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/AgentremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromAgent)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Agent/addToCustomers/", jsonResponseFormatter.FormatToJSON(controller.AddCustomersToAgent)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/AgentremoveFromCustomers/", jsonResponseFormatter.FormatToJSON(controller.RemoveCustomersFromAgent)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Customer Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Customer/get", jsonResponseFormatter.FormatToJSON(controller.GetCustomer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/CustomergetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllCustomer)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Customer/create", jsonResponseFormatter.FormatToJSON(controller.CreateCustomer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Customer/update", jsonResponseFormatter.FormatToJSON(controller.UpdateCustomer)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteCustomer/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteCustomer)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Customer/addToApplications/", jsonResponseFormatter.FormatToJSON(controller.AddApplicationsToCustomer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CustomerremoveFromApplications/", jsonResponseFormatter.FormatToJSON(controller.RemoveApplicationsFromCustomer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Customer/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToCustomer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CustomerremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromCustomer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Customer/addToClaims/", jsonResponseFormatter.FormatToJSON(controller.AddClaimsToCustomer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CustomerremoveFromClaims/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimsFromCustomer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Customer/addToAgents/", jsonResponseFormatter.FormatToJSON(controller.AddAgentsToCustomer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CustomerremoveFromAgents/", jsonResponseFormatter.FormatToJSON(controller.RemoveAgentsFromCustomer)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Customer/addToBeneficiaries/", jsonResponseFormatter.FormatToJSON(controller.AddBeneficiariesToCustomer)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/CustomerremoveFromBeneficiaries/", jsonResponseFormatter.FormatToJSON(controller.RemoveBeneficiariesFromCustomer)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Application Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Application/get", jsonResponseFormatter.FormatToJSON(controller.GetApplication)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ApplicationgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllApplication)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Application/create", jsonResponseFormatter.FormatToJSON(controller.CreateApplication)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Application/update", jsonResponseFormatter.FormatToJSON(controller.UpdateApplication)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteApplication/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteApplication)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Application/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToApplication)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Application/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromApplication)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Application/assignProduct", jsonResponseFormatter.FormatToJSON(controller.AssignProductToApplication)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Application/unassignProduct", jsonResponseFormatter.FormatToJSON(controller.UnassignProductFromApplication)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Application/assignDistributor", jsonResponseFormatter.FormatToJSON(controller.AssignDistributorToApplication)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Application/unassignDistributor", jsonResponseFormatter.FormatToJSON(controller.UnassignDistributorFromApplication)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Application/assignSelectedQuote", jsonResponseFormatter.FormatToJSON(controller.AssignSelectedQuoteToApplication)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Application/unassignSelectedQuote", jsonResponseFormatter.FormatToJSON(controller.UnassignSelectedQuoteFromApplication)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Application/addToQuotes/", jsonResponseFormatter.FormatToJSON(controller.AddQuotesToApplication)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ApplicationremoveFromQuotes/", jsonResponseFormatter.FormatToJSON(controller.RemoveQuotesFromApplication)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Quote Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Quote/get", jsonResponseFormatter.FormatToJSON(controller.GetQuote)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/QuotegetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllQuote)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Quote/create", jsonResponseFormatter.FormatToJSON(controller.CreateQuote)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Quote/update", jsonResponseFormatter.FormatToJSON(controller.UpdateQuote)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteQuote/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteQuote)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Quote/assignApplication", jsonResponseFormatter.FormatToJSON(controller.AssignApplicationToQuote)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Quote/unassignApplication", jsonResponseFormatter.FormatToJSON(controller.UnassignApplicationFromQuote)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Quote/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToQuote)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Quote/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromQuote)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Quote/addToUnderwritingDecisions/", jsonResponseFormatter.FormatToJSON(controller.AddUnderwritingDecisionsToQuote)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/QuoteremoveFromUnderwritingDecisions/", jsonResponseFormatter.FormatToJSON(controller.RemoveUnderwritingDecisionsFromQuote)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // UnderwritingDecision Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/UnderwritingDecision/get", jsonResponseFormatter.FormatToJSON(controller.GetUnderwritingDecision)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/UnderwritingDecisiongetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllUnderwritingDecision)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/UnderwritingDecision/create", jsonResponseFormatter.FormatToJSON(controller.CreateUnderwritingDecision)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/UnderwritingDecision/update", jsonResponseFormatter.FormatToJSON(controller.UpdateUnderwritingDecision)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteUnderwritingDecision/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteUnderwritingDecision)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/UnderwritingDecision/assignQuote", jsonResponseFormatter.FormatToJSON(controller.AssignQuoteToUnderwritingDecision)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/UnderwritingDecision/unassignQuote", jsonResponseFormatter.FormatToJSON(controller.UnassignQuoteFromUnderwritingDecision)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/UnderwritingDecision/assignUnderwriter", jsonResponseFormatter.FormatToJSON(controller.AssignUnderwriterToUnderwritingDecision)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/UnderwritingDecision/unassignUnderwriter", jsonResponseFormatter.FormatToJSON(controller.UnassignUnderwriterFromUnderwritingDecision)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Underwriter Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Underwriter/get", jsonResponseFormatter.FormatToJSON(controller.GetUnderwriter)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/UnderwritergetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllUnderwriter)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Underwriter/create", jsonResponseFormatter.FormatToJSON(controller.CreateUnderwriter)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Underwriter/update", jsonResponseFormatter.FormatToJSON(controller.UpdateUnderwriter)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteUnderwriter/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteUnderwriter)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Underwriter/assignInsurer", jsonResponseFormatter.FormatToJSON(controller.AssignInsurerToUnderwriter)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Underwriter/unassignInsurer", jsonResponseFormatter.FormatToJSON(controller.UnassignInsurerFromUnderwriter)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Underwriter/addToDecisions/", jsonResponseFormatter.FormatToJSON(controller.AddDecisionsToUnderwriter)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/UnderwriterremoveFromDecisions/", jsonResponseFormatter.FormatToJSON(controller.RemoveDecisionsFromUnderwriter)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Policy Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Policy/get", jsonResponseFormatter.FormatToJSON(controller.GetPolicy)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/PolicygetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllPolicy)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Policy/create", jsonResponseFormatter.FormatToJSON(controller.CreatePolicy)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Policy/update", jsonResponseFormatter.FormatToJSON(controller.UpdatePolicy)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeletePolicy/delete", jsonResponseFormatter.FormatToJSON(controller.DeletePolicy)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Policy/assignInsurer", jsonResponseFormatter.FormatToJSON(controller.AssignInsurerToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Policy/unassignInsurer", jsonResponseFormatter.FormatToJSON(controller.UnassignInsurerFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Policy/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/assignProduct", jsonResponseFormatter.FormatToJSON(controller.AssignProductToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Policy/unassignProduct", jsonResponseFormatter.FormatToJSON(controller.UnassignProductFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/assignAgent", jsonResponseFormatter.FormatToJSON(controller.AssignAgentToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Policy/unassignAgent", jsonResponseFormatter.FormatToJSON(controller.UnassignAgentFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/assignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.AssignBillingAccountToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Policy/unassignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.UnassignBillingAccountFromPolicy)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Policy/addToCoverages/", jsonResponseFormatter.FormatToJSON(controller.AddCoveragesToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromCoverages/", jsonResponseFormatter.FormatToJSON(controller.RemoveCoveragesFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/addToInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.AddInsuredObjectsToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.RemoveInsuredObjectsFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/addToEndorsements/", jsonResponseFormatter.FormatToJSON(controller.AddEndorsementsToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromEndorsements/", jsonResponseFormatter.FormatToJSON(controller.RemoveEndorsementsFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/addToBeneficiaries/", jsonResponseFormatter.FormatToJSON(controller.AddBeneficiariesToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromBeneficiaries/", jsonResponseFormatter.FormatToJSON(controller.RemoveBeneficiariesFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/addToClaims/", jsonResponseFormatter.FormatToJSON(controller.AddClaimsToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromClaims/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimsFromPolicy)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Policy/addToReinsuranceAgreements/", jsonResponseFormatter.FormatToJSON(controller.AddReinsuranceAgreementsToPolicy)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyremoveFromReinsuranceAgreements/", jsonResponseFormatter.FormatToJSON(controller.RemoveReinsuranceAgreementsFromPolicy)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Endorsement Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Endorsement/get", jsonResponseFormatter.FormatToJSON(controller.GetEndorsement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/EndorsementgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllEndorsement)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Endorsement/create", jsonResponseFormatter.FormatToJSON(controller.CreateEndorsement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Endorsement/update", jsonResponseFormatter.FormatToJSON(controller.UpdateEndorsement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteEndorsement/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteEndorsement)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Endorsement/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToEndorsement)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Endorsement/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromEndorsement)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // PolicyCoverage Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/PolicyCoverage/get", jsonResponseFormatter.FormatToJSON(controller.GetPolicyCoverage)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/PolicyCoveragegetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllPolicyCoverage)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/PolicyCoverage/create", jsonResponseFormatter.FormatToJSON(controller.CreatePolicyCoverage)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/PolicyCoverage/update", jsonResponseFormatter.FormatToJSON(controller.UpdatePolicyCoverage)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeletePolicyCoverage/delete", jsonResponseFormatter.FormatToJSON(controller.DeletePolicyCoverage)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/PolicyCoverage/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToPolicyCoverage)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyCoverage/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromPolicyCoverage)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/PolicyCoverage/addToInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.AddInsuredObjectsToPolicyCoverage)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/PolicyCoverageremoveFromInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.RemoveInsuredObjectsFromPolicyCoverage)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // InsuredObject Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuredObject/get", jsonResponseFormatter.FormatToJSON(controller.GetInsuredObject)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InsuredObjectgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllInsuredObject)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/InsuredObject/create", jsonResponseFormatter.FormatToJSON(controller.CreateInsuredObject)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InsuredObject/update", jsonResponseFormatter.FormatToJSON(controller.UpdateInsuredObject)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteInsuredObject/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteInsuredObject)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuredObject/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToInsuredObject)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsuredObject/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromInsuredObject)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/InsuredObject/addToCoverages/", jsonResponseFormatter.FormatToJSON(controller.AddCoveragesToInsuredObject)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InsuredObjectremoveFromCoverages/", jsonResponseFormatter.FormatToJSON(controller.RemoveCoveragesFromInsuredObject)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Beneficiary Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Beneficiary/get", jsonResponseFormatter.FormatToJSON(controller.GetBeneficiary)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/BeneficiarygetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllBeneficiary)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Beneficiary/create", jsonResponseFormatter.FormatToJSON(controller.CreateBeneficiary)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Beneficiary/update", jsonResponseFormatter.FormatToJSON(controller.UpdateBeneficiary)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteBeneficiary/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteBeneficiary)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Beneficiary/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToBeneficiary)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Beneficiary/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromBeneficiary)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Beneficiary/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToBeneficiary)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Beneficiary/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromBeneficiary)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // BillingAccount Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/BillingAccount/get", jsonResponseFormatter.FormatToJSON(controller.GetBillingAccount)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/BillingAccountgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllBillingAccount)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/BillingAccount/create", jsonResponseFormatter.FormatToJSON(controller.CreateBillingAccount)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/BillingAccount/update", jsonResponseFormatter.FormatToJSON(controller.UpdateBillingAccount)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteBillingAccount/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteBillingAccount)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/BillingAccount/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToBillingAccount)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/BillingAccount/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromBillingAccount)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/BillingAccount/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToBillingAccount)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/BillingAccountremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromBillingAccount)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/BillingAccount/addToInvoices/", jsonResponseFormatter.FormatToJSON(controller.AddInvoicesToBillingAccount)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/BillingAccountremoveFromInvoices/", jsonResponseFormatter.FormatToJSON(controller.RemoveInvoicesFromBillingAccount)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/BillingAccount/addToPayments/", jsonResponseFormatter.FormatToJSON(controller.AddPaymentsToBillingAccount)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/BillingAccountremoveFromPayments/", jsonResponseFormatter.FormatToJSON(controller.RemovePaymentsFromBillingAccount)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Invoice Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Invoice/get", jsonResponseFormatter.FormatToJSON(controller.GetInvoice)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/InvoicegetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllInvoice)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Invoice/create", jsonResponseFormatter.FormatToJSON(controller.CreateInvoice)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Invoice/update", jsonResponseFormatter.FormatToJSON(controller.UpdateInvoice)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteInvoice/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteInvoice)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Invoice/assignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.AssignBillingAccountToInvoice)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Invoice/unassignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.UnassignBillingAccountFromInvoice)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Invoice/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToInvoice)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Invoice/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromInvoice)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Invoice/addToPayments/", jsonResponseFormatter.FormatToJSON(controller.AddPaymentsToInvoice)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/InvoiceremoveFromPayments/", jsonResponseFormatter.FormatToJSON(controller.RemovePaymentsFromInvoice)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Payment Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Payment/get", jsonResponseFormatter.FormatToJSON(controller.GetPayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/PaymentgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllPayment)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Payment/create", jsonResponseFormatter.FormatToJSON(controller.CreatePayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Payment/update", jsonResponseFormatter.FormatToJSON(controller.UpdatePayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeletePayment/delete", jsonResponseFormatter.FormatToJSON(controller.DeletePayment)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Payment/assignInvoice", jsonResponseFormatter.FormatToJSON(controller.AssignInvoiceToPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Payment/unassignInvoice", jsonResponseFormatter.FormatToJSON(controller.UnassignInvoiceFromPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Payment/assignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.AssignBillingAccountToPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Payment/unassignBillingAccount", jsonResponseFormatter.FormatToJSON(controller.UnassignBillingAccountFromPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Payment/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Payment/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromPayment)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Claim Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Claim/get", jsonResponseFormatter.FormatToJSON(controller.GetClaim)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ClaimgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllClaim)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Claim/create", jsonResponseFormatter.FormatToJSON(controller.CreateClaim)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Claim/update", jsonResponseFormatter.FormatToJSON(controller.UpdateClaim)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteClaim/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteClaim)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Claim/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Claim/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Claim/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/assignAdjuster", jsonResponseFormatter.FormatToJSON(controller.AssignAdjusterToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Claim/unassignAdjuster", jsonResponseFormatter.FormatToJSON(controller.UnassignAdjusterFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/assignIncident", jsonResponseFormatter.FormatToJSON(controller.AssignIncidentToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Claim/unassignIncident", jsonResponseFormatter.FormatToJSON(controller.UnassignIncidentFromClaim)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Claim/addToExposures/", jsonResponseFormatter.FormatToJSON(controller.AddExposuresToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimremoveFromExposures/", jsonResponseFormatter.FormatToJSON(controller.RemoveExposuresFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/addToReserves/", jsonResponseFormatter.FormatToJSON(controller.AddReservesToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimremoveFromReserves/", jsonResponseFormatter.FormatToJSON(controller.RemoveReservesFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/addToClaimPayments/", jsonResponseFormatter.FormatToJSON(controller.AddClaimPaymentsToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimremoveFromClaimPayments/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimPaymentsFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/addToServiceProviders/", jsonResponseFormatter.FormatToJSON(controller.AddServiceProvidersToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimremoveFromServiceProviders/", jsonResponseFormatter.FormatToJSON(controller.RemoveServiceProvidersFromClaim)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Claim/addToSubrogations/", jsonResponseFormatter.FormatToJSON(controller.AddSubrogationsToClaim)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimremoveFromSubrogations/", jsonResponseFormatter.FormatToJSON(controller.RemoveSubrogationsFromClaim)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Incident Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Incident/get", jsonResponseFormatter.FormatToJSON(controller.GetIncident)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/IncidentgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllIncident)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Incident/create", jsonResponseFormatter.FormatToJSON(controller.CreateIncident)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Incident/update", jsonResponseFormatter.FormatToJSON(controller.UpdateIncident)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteIncident/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteIncident)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Incident/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToIncident)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Incident/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromIncident)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Incident/addToInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.AddInsuredObjectsToIncident)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/IncidentremoveFromInsuredObjects/", jsonResponseFormatter.FormatToJSON(controller.RemoveInsuredObjectsFromIncident)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Exposure Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Exposure/get", jsonResponseFormatter.FormatToJSON(controller.GetExposure)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ExposuregetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllExposure)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Exposure/create", jsonResponseFormatter.FormatToJSON(controller.CreateExposure)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Exposure/update", jsonResponseFormatter.FormatToJSON(controller.UpdateExposure)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteExposure/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteExposure)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Exposure/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToExposure)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Exposure/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromExposure)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Exposure/assignPolicyCoverage", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyCoverageToExposure)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Exposure/unassignPolicyCoverage", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyCoverageFromExposure)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Exposure/assignInsuredObject", jsonResponseFormatter.FormatToJSON(controller.AssignInsuredObjectToExposure)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Exposure/unassignInsuredObject", jsonResponseFormatter.FormatToJSON(controller.UnassignInsuredObjectFromExposure)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Exposure/addToReserves/", jsonResponseFormatter.FormatToJSON(controller.AddReservesToExposure)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ExposureremoveFromReserves/", jsonResponseFormatter.FormatToJSON(controller.RemoveReservesFromExposure)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Exposure/addToPayments/", jsonResponseFormatter.FormatToJSON(controller.AddPaymentsToExposure)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ExposureremoveFromPayments/", jsonResponseFormatter.FormatToJSON(controller.RemovePaymentsFromExposure)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Adjuster Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Adjuster/get", jsonResponseFormatter.FormatToJSON(controller.GetAdjuster)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/AdjustergetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllAdjuster)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Adjuster/create", jsonResponseFormatter.FormatToJSON(controller.CreateAdjuster)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Adjuster/update", jsonResponseFormatter.FormatToJSON(controller.UpdateAdjuster)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteAdjuster/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteAdjuster)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Adjuster/addToClaims/", jsonResponseFormatter.FormatToJSON(controller.AddClaimsToAdjuster)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/AdjusterremoveFromClaims/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimsFromAdjuster)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Adjuster/addToServiceProviders/", jsonResponseFormatter.FormatToJSON(controller.AddServiceProvidersToAdjuster)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/AdjusterremoveFromServiceProviders/", jsonResponseFormatter.FormatToJSON(controller.RemoveServiceProvidersFromAdjuster)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // ClaimReserve Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ClaimReserve/get", jsonResponseFormatter.FormatToJSON(controller.GetClaimReserve)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ClaimReservegetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllClaimReserve)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/ClaimReserve/create", jsonResponseFormatter.FormatToJSON(controller.CreateClaimReserve)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ClaimReserve/update", jsonResponseFormatter.FormatToJSON(controller.UpdateClaimReserve)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteClaimReserve/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteClaimReserve)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ClaimReserve/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToClaimReserve)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimReserve/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromClaimReserve)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/ClaimReserve/assignExposure", jsonResponseFormatter.FormatToJSON(controller.AssignExposureToClaimReserve)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimReserve/unassignExposure", jsonResponseFormatter.FormatToJSON(controller.UnassignExposureFromClaimReserve)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // ClaimPayment Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ClaimPayment/get", jsonResponseFormatter.FormatToJSON(controller.GetClaimPayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ClaimPaymentgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllClaimPayment)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/create", jsonResponseFormatter.FormatToJSON(controller.CreateClaimPayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/update", jsonResponseFormatter.FormatToJSON(controller.UpdateClaimPayment)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteClaimPayment/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteClaimPayment)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ClaimPayment/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToClaimPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromClaimPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/ClaimPayment/assignExposure", jsonResponseFormatter.FormatToJSON(controller.AssignExposureToClaimPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/unassignExposure", jsonResponseFormatter.FormatToJSON(controller.UnassignExposureFromClaimPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/ClaimPayment/assignBeneficiary", jsonResponseFormatter.FormatToJSON(controller.AssignBeneficiaryToClaimPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/unassignBeneficiary", jsonResponseFormatter.FormatToJSON(controller.UnassignBeneficiaryFromClaimPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/ClaimPayment/assignServiceProvisioner", jsonResponseFormatter.FormatToJSON(controller.AssignServiceProvisionerToClaimPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/unassignServiceProvisioner", jsonResponseFormatter.FormatToJSON(controller.UnassignServiceProvisionerFromClaimPayment)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/ClaimPayment/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToClaimPayment)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ClaimPayment/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromClaimPayment)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // ServiceProvisioner Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ServiceProvisioner/get", jsonResponseFormatter.FormatToJSON(controller.GetServiceProvisioner)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ServiceProvisionergetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllServiceProvisioner)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/ServiceProvisioner/create", jsonResponseFormatter.FormatToJSON(controller.CreateServiceProvisioner)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ServiceProvisioner/update", jsonResponseFormatter.FormatToJSON(controller.UpdateServiceProvisioner)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteServiceProvisioner/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteServiceProvisioner)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ServiceProvisioner/addToClaims/", jsonResponseFormatter.FormatToJSON(controller.AddClaimsToServiceProvisioner)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ServiceProvisionerremoveFromClaims/", jsonResponseFormatter.FormatToJSON(controller.RemoveClaimsFromServiceProvisioner)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // ReinsuranceAgreement Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ReinsuranceAgreement/get", jsonResponseFormatter.FormatToJSON(controller.GetReinsuranceAgreement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ReinsuranceAgreementgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllReinsuranceAgreement)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/ReinsuranceAgreement/create", jsonResponseFormatter.FormatToJSON(controller.CreateReinsuranceAgreement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ReinsuranceAgreement/update", jsonResponseFormatter.FormatToJSON(controller.UpdateReinsuranceAgreement)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteReinsuranceAgreement/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteReinsuranceAgreement)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ReinsuranceAgreement/assignInsurer", jsonResponseFormatter.FormatToJSON(controller.AssignInsurerToReinsuranceAgreement)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ReinsuranceAgreement/unassignInsurer", jsonResponseFormatter.FormatToJSON(controller.UnassignInsurerFromReinsuranceAgreement)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ReinsuranceAgreement/addToPolicies/", jsonResponseFormatter.FormatToJSON(controller.AddPoliciesToReinsuranceAgreement)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ReinsuranceAgreementremoveFromPolicies/", jsonResponseFormatter.FormatToJSON(controller.RemovePoliciesFromReinsuranceAgreement)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // SubrogationRecovery Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/SubrogationRecovery/get", jsonResponseFormatter.FormatToJSON(controller.GetSubrogationRecovery)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecoverygetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllSubrogationRecovery)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecovery/create", jsonResponseFormatter.FormatToJSON(controller.CreateSubrogationRecovery)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecovery/update", jsonResponseFormatter.FormatToJSON(controller.UpdateSubrogationRecovery)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteSubrogationRecovery/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteSubrogationRecovery)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/SubrogationRecovery/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToSubrogationRecovery)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecovery/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromSubrogationRecovery)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/SubrogationRecovery/assignExposure", jsonResponseFormatter.FormatToJSON(controller.AssignExposureToSubrogationRecovery)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecovery/unassignExposure", jsonResponseFormatter.FormatToJSON(controller.UnassignExposureFromSubrogationRecovery)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/SubrogationRecovery/assignCounterparty", jsonResponseFormatter.FormatToJSON(controller.AssignCounterpartyToSubrogationRecovery)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/SubrogationRecovery/unassignCounterparty", jsonResponseFormatter.FormatToJSON(controller.UnassignCounterpartyFromSubrogationRecovery)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // ThirdParty Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ThirdParty/get", jsonResponseFormatter.FormatToJSON(controller.GetThirdParty)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ThirdPartygetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllThirdParty)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/ThirdParty/create", jsonResponseFormatter.FormatToJSON(controller.CreateThirdParty)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/ThirdParty/update", jsonResponseFormatter.FormatToJSON(controller.UpdateThirdParty)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteThirdParty/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteThirdParty)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/ThirdParty/addToSubrogations/", jsonResponseFormatter.FormatToJSON(controller.AddSubrogationsToThirdParty)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/ThirdPartyremoveFromSubrogations/", jsonResponseFormatter.FormatToJSON(controller.RemoveSubrogationsFromThirdParty)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Document Routes to JSON response formatter first
    // then to the correct Controller function
    //----------------------------------------------------------------------------

    //----------------------------------------------------------------------------
    // Standard Lifecycle Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Document/get", jsonResponseFormatter.FormatToJSON(controller.GetDocument)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DocumentgetAll", jsonResponseFormatter.FormatToJSON(controller.GetAllDocument)).Methods("GET", "OPTIONS")
    router.HandleFunc("/api/Document/create", jsonResponseFormatter.FormatToJSON(controller.CreateDocument)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/Document/update", jsonResponseFormatter.FormatToJSON(controller.UpdateDocument)).Methods("POST", "OPTIONS")
    router.HandleFunc("/api/DeleteDocument/delete", jsonResponseFormatter.FormatToJSON(controller.DeleteDocument)).Methods("POST", "OPTIONS")



    //----------------------------------------------------------------------------
    // Single Association Routers
    //----------------------------------------------------------------------------
    router.HandleFunc("/api/Document/assignPolicy", jsonResponseFormatter.FormatToJSON(controller.AssignPolicyToDocument)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Document/unassignPolicy", jsonResponseFormatter.FormatToJSON(controller.UnassignPolicyFromDocument)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Document/assignClaim", jsonResponseFormatter.FormatToJSON(controller.AssignClaimToDocument)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Document/unassignClaim", jsonResponseFormatter.FormatToJSON(controller.UnassignClaimFromDocument)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Document/assignApplication", jsonResponseFormatter.FormatToJSON(controller.AssignApplicationToDocument)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Document/unassignApplication", jsonResponseFormatter.FormatToJSON(controller.UnassignApplicationFromDocument)).Methods("DELETE", "OPTIONS")

    router.HandleFunc("/api/Document/assignCustomer", jsonResponseFormatter.FormatToJSON(controller.AssignCustomerToDocument)).Methods("PUT", "OPTIONS")
    router.HandleFunc("/api/Document/unassignCustomer", jsonResponseFormatter.FormatToJSON(controller.UnassignCustomerFromDocument)).Methods("DELETE", "OPTIONS")


    //----------------------------------------------------------------------------
    // Multiple Association Routers
    //----------------------------------------------------------------------------

    return router
}
