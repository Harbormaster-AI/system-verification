package test

import (
	"testing"
    dao "insuranceongolang/internal/dao"
	"insuranceongolang/internal/model"
	"insuranceongolang/internal/utils"
	"github.com/google/go-cmp/cmp"
	"github.com/google/uuid"
	"fmt"

            
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                                "time"
                                                
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
            )

func init() {
	utils.InitializeEnvironment()
}



func TestInsurerCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Insurer
	//----------------------------------------------------------------------------
	InsurerObj := model.Insurer{
        Name:"test value for Name",
        LegalName:"test value for LegalName",
        DomicileCountry:"test value for DomicileCountry",
        NaicNumber:"test value for NaicNumber",
        Website:"test value for Website",
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createInsurerRequestResult := dao.CreateInsurer( InsurerObj )
	
	if createInsurerRequestResult.Success == false {
		t.Error(createInsurerRequestResult.Msg)
	} else {
		fmt.Println("Check Create Insurer success...")
	}
	
	createInsurerObj, ok := createInsurerRequestResult.Data.(model.Insurer)

    if !ok {
        t.Fatalf("Expected Insurer, got %T", createInsurerRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Insurer Obj ID
	// --------------------------------------------------------------	
	if createInsurerObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Insurer" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getInsurerRequestResult := dao.GetInsurer( createInsurerObj.ID )
	
	if getInsurerRequestResult.Success == false {
		t.Error(getInsurerRequestResult.Msg)
	} else {
		fmt.Println("Check Get Insurer success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getInsurerObj, ok := getInsurerRequestResult.Data.(model.Insurer)

    if !ok {
        t.Fatalf("Expected Insurer, got %T", getInsurerRequestResult.Data)
    }

	compareInsurer := cmp.Equal(createInsurerObj.ID, getInsurerObj.ID)
	
	if  compareInsurer == false	{
		t.Error( "Created Insurer object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllInsurerRequestResult := dao.GetAllInsurer()

	if getAllInsurerRequestResult.Success == false {
			t.Error(getAllInsurerRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Insurer success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllInsurerObj []model.Insurer = getAllInsurerRequestResult.Data.([]model.Insurer)
		
	equalInsurer := cmp.Equal(createInsurerObj.ID, getAllInsurerObj[len(getAllInsurerObj)-1].ID)
		
	if equalInsurer == false {
		t.Error( "Created object is not equal to the last entry in Insurer[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Insurer
	// --------------------------------------------------------------	
	deleteInsurerRequestResult := dao.DeleteInsurer( createInsurerObj.ID )

	if deleteInsurerRequestResult.Success == false {
			t.Error(deleteInsurerRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Insurer success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getInsurerRequestResult = dao.GetInsurer( createInsurerObj.ID )
	
	if getInsurerRequestResult.Success == true {
		t.Error(getInsurerRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestInsuranceProductCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for InsuranceProduct
	//----------------------------------------------------------------------------
	InsuranceProductObj := model.InsuranceProduct{
        Name:"test value for Name",
        ProductCode:"test value for ProductCode",
        LineOfBusiness:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createInsuranceProductRequestResult := dao.CreateInsuranceProduct( InsuranceProductObj )
	
	if createInsuranceProductRequestResult.Success == false {
		t.Error(createInsuranceProductRequestResult.Msg)
	} else {
		fmt.Println("Check Create InsuranceProduct success...")
	}
	
	createInsuranceProductObj, ok := createInsuranceProductRequestResult.Data.(model.InsuranceProduct)

    if !ok {
        t.Fatalf("Expected InsuranceProduct, got %T", createInsuranceProductRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check InsuranceProduct Obj ID
	// --------------------------------------------------------------	
	if createInsuranceProductObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for InsuranceProduct" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getInsuranceProductRequestResult := dao.GetInsuranceProduct( createInsuranceProductObj.ID )
	
	if getInsuranceProductRequestResult.Success == false {
		t.Error(getInsuranceProductRequestResult.Msg)
	} else {
		fmt.Println("Check Get InsuranceProduct success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getInsuranceProductObj, ok := getInsuranceProductRequestResult.Data.(model.InsuranceProduct)

    if !ok {
        t.Fatalf("Expected InsuranceProduct, got %T", getInsuranceProductRequestResult.Data)
    }

	compareInsuranceProduct := cmp.Equal(createInsuranceProductObj.ID, getInsuranceProductObj.ID)
	
	if  compareInsuranceProduct == false	{
		t.Error( "Created InsuranceProduct object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllInsuranceProductRequestResult := dao.GetAllInsuranceProduct()

	if getAllInsuranceProductRequestResult.Success == false {
			t.Error(getAllInsuranceProductRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll InsuranceProduct success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllInsuranceProductObj []model.InsuranceProduct = getAllInsuranceProductRequestResult.Data.([]model.InsuranceProduct)
		
	equalInsuranceProduct := cmp.Equal(createInsuranceProductObj.ID, getAllInsuranceProductObj[len(getAllInsuranceProductObj)-1].ID)
		
	if equalInsuranceProduct == false {
		t.Error( "Created object is not equal to the last entry in InsuranceProduct[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for InsuranceProduct
	// --------------------------------------------------------------	
	deleteInsuranceProductRequestResult := dao.DeleteInsuranceProduct( createInsuranceProductObj.ID )

	if deleteInsuranceProductRequestResult.Success == false {
			t.Error(deleteInsuranceProductRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion InsuranceProduct success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getInsuranceProductRequestResult = dao.GetInsuranceProduct( createInsuranceProductObj.ID )
	
	if getInsuranceProductRequestResult.Success == true {
		t.Error(getInsuranceProductRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestCoverageDefinitionCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for CoverageDefinition
	//----------------------------------------------------------------------------
	CoverageDefinitionObj := model.CoverageDefinition{
        Name:"test value for Name",
        DefaultLimit:model.Money{},
        DefaultDeductible:model.Money{},
        AsMandatory:true,
        CoverageType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createCoverageDefinitionRequestResult := dao.CreateCoverageDefinition( CoverageDefinitionObj )
	
	if createCoverageDefinitionRequestResult.Success == false {
		t.Error(createCoverageDefinitionRequestResult.Msg)
	} else {
		fmt.Println("Check Create CoverageDefinition success...")
	}
	
	createCoverageDefinitionObj, ok := createCoverageDefinitionRequestResult.Data.(model.CoverageDefinition)

    if !ok {
        t.Fatalf("Expected CoverageDefinition, got %T", createCoverageDefinitionRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check CoverageDefinition Obj ID
	// --------------------------------------------------------------	
	if createCoverageDefinitionObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for CoverageDefinition" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getCoverageDefinitionRequestResult := dao.GetCoverageDefinition( createCoverageDefinitionObj.ID )
	
	if getCoverageDefinitionRequestResult.Success == false {
		t.Error(getCoverageDefinitionRequestResult.Msg)
	} else {
		fmt.Println("Check Get CoverageDefinition success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getCoverageDefinitionObj, ok := getCoverageDefinitionRequestResult.Data.(model.CoverageDefinition)

    if !ok {
        t.Fatalf("Expected CoverageDefinition, got %T", getCoverageDefinitionRequestResult.Data)
    }

	compareCoverageDefinition := cmp.Equal(createCoverageDefinitionObj.ID, getCoverageDefinitionObj.ID)
	
	if  compareCoverageDefinition == false	{
		t.Error( "Created CoverageDefinition object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllCoverageDefinitionRequestResult := dao.GetAllCoverageDefinition()

	if getAllCoverageDefinitionRequestResult.Success == false {
			t.Error(getAllCoverageDefinitionRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll CoverageDefinition success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllCoverageDefinitionObj []model.CoverageDefinition = getAllCoverageDefinitionRequestResult.Data.([]model.CoverageDefinition)
		
	equalCoverageDefinition := cmp.Equal(createCoverageDefinitionObj.ID, getAllCoverageDefinitionObj[len(getAllCoverageDefinitionObj)-1].ID)
		
	if equalCoverageDefinition == false {
		t.Error( "Created object is not equal to the last entry in CoverageDefinition[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for CoverageDefinition
	// --------------------------------------------------------------	
	deleteCoverageDefinitionRequestResult := dao.DeleteCoverageDefinition( createCoverageDefinitionObj.ID )

	if deleteCoverageDefinitionRequestResult.Success == false {
			t.Error(deleteCoverageDefinitionRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion CoverageDefinition success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getCoverageDefinitionRequestResult = dao.GetCoverageDefinition( createCoverageDefinitionObj.ID )
	
	if getCoverageDefinitionRequestResult.Success == true {
		t.Error(getCoverageDefinitionRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestDistributorCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Distributor
	//----------------------------------------------------------------------------
	DistributorObj := model.Distributor{
        Name:"test value for Name",
        LicenseNumber:"test value for LicenseNumber",
        Region:"test value for Region",
        DistributorType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createDistributorRequestResult := dao.CreateDistributor( DistributorObj )
	
	if createDistributorRequestResult.Success == false {
		t.Error(createDistributorRequestResult.Msg)
	} else {
		fmt.Println("Check Create Distributor success...")
	}
	
	createDistributorObj, ok := createDistributorRequestResult.Data.(model.Distributor)

    if !ok {
        t.Fatalf("Expected Distributor, got %T", createDistributorRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Distributor Obj ID
	// --------------------------------------------------------------	
	if createDistributorObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Distributor" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getDistributorRequestResult := dao.GetDistributor( createDistributorObj.ID )
	
	if getDistributorRequestResult.Success == false {
		t.Error(getDistributorRequestResult.Msg)
	} else {
		fmt.Println("Check Get Distributor success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getDistributorObj, ok := getDistributorRequestResult.Data.(model.Distributor)

    if !ok {
        t.Fatalf("Expected Distributor, got %T", getDistributorRequestResult.Data)
    }

	compareDistributor := cmp.Equal(createDistributorObj.ID, getDistributorObj.ID)
	
	if  compareDistributor == false	{
		t.Error( "Created Distributor object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllDistributorRequestResult := dao.GetAllDistributor()

	if getAllDistributorRequestResult.Success == false {
			t.Error(getAllDistributorRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Distributor success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllDistributorObj []model.Distributor = getAllDistributorRequestResult.Data.([]model.Distributor)
		
	equalDistributor := cmp.Equal(createDistributorObj.ID, getAllDistributorObj[len(getAllDistributorObj)-1].ID)
		
	if equalDistributor == false {
		t.Error( "Created object is not equal to the last entry in Distributor[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Distributor
	// --------------------------------------------------------------	
	deleteDistributorRequestResult := dao.DeleteDistributor( createDistributorObj.ID )

	if deleteDistributorRequestResult.Success == false {
			t.Error(deleteDistributorRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Distributor success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getDistributorRequestResult = dao.GetDistributor( createDistributorObj.ID )
	
	if getDistributorRequestResult.Success == true {
		t.Error(getDistributorRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestAgentCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Agent
	//----------------------------------------------------------------------------
	AgentObj := model.Agent{
        FirstName:"test value for FirstName",
        LastName:"test value for LastName",
        LicenseId:"test value for LicenseId",
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createAgentRequestResult := dao.CreateAgent( AgentObj )
	
	if createAgentRequestResult.Success == false {
		t.Error(createAgentRequestResult.Msg)
	} else {
		fmt.Println("Check Create Agent success...")
	}
	
	createAgentObj, ok := createAgentRequestResult.Data.(model.Agent)

    if !ok {
        t.Fatalf("Expected Agent, got %T", createAgentRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Agent Obj ID
	// --------------------------------------------------------------	
	if createAgentObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Agent" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getAgentRequestResult := dao.GetAgent( createAgentObj.ID )
	
	if getAgentRequestResult.Success == false {
		t.Error(getAgentRequestResult.Msg)
	} else {
		fmt.Println("Check Get Agent success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getAgentObj, ok := getAgentRequestResult.Data.(model.Agent)

    if !ok {
        t.Fatalf("Expected Agent, got %T", getAgentRequestResult.Data)
    }

	compareAgent := cmp.Equal(createAgentObj.ID, getAgentObj.ID)
	
	if  compareAgent == false	{
		t.Error( "Created Agent object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllAgentRequestResult := dao.GetAllAgent()

	if getAllAgentRequestResult.Success == false {
			t.Error(getAllAgentRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Agent success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllAgentObj []model.Agent = getAllAgentRequestResult.Data.([]model.Agent)
		
	equalAgent := cmp.Equal(createAgentObj.ID, getAllAgentObj[len(getAllAgentObj)-1].ID)
		
	if equalAgent == false {
		t.Error( "Created object is not equal to the last entry in Agent[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Agent
	// --------------------------------------------------------------	
	deleteAgentRequestResult := dao.DeleteAgent( createAgentObj.ID )

	if deleteAgentRequestResult.Success == false {
			t.Error(deleteAgentRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Agent success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getAgentRequestResult = dao.GetAgent( createAgentObj.ID )
	
	if getAgentRequestResult.Success == true {
		t.Error(getAgentRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestCustomerCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Customer
	//----------------------------------------------------------------------------
	CustomerObj := model.Customer{
        FirstName:"test value for FirstName",
        LastName:"test value for LastName",
        OrganizationName:"test value for OrganizationName",
        TaxId:"test value for TaxId",
        DateOfBirth:time.Now(),
        PrimaryAddress:model.Address{},
        CustomerType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createCustomerRequestResult := dao.CreateCustomer( CustomerObj )
	
	if createCustomerRequestResult.Success == false {
		t.Error(createCustomerRequestResult.Msg)
	} else {
		fmt.Println("Check Create Customer success...")
	}
	
	createCustomerObj, ok := createCustomerRequestResult.Data.(model.Customer)

    if !ok {
        t.Fatalf("Expected Customer, got %T", createCustomerRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Customer Obj ID
	// --------------------------------------------------------------	
	if createCustomerObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Customer" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getCustomerRequestResult := dao.GetCustomer( createCustomerObj.ID )
	
	if getCustomerRequestResult.Success == false {
		t.Error(getCustomerRequestResult.Msg)
	} else {
		fmt.Println("Check Get Customer success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getCustomerObj, ok := getCustomerRequestResult.Data.(model.Customer)

    if !ok {
        t.Fatalf("Expected Customer, got %T", getCustomerRequestResult.Data)
    }

	compareCustomer := cmp.Equal(createCustomerObj.ID, getCustomerObj.ID)
	
	if  compareCustomer == false	{
		t.Error( "Created Customer object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllCustomerRequestResult := dao.GetAllCustomer()

	if getAllCustomerRequestResult.Success == false {
			t.Error(getAllCustomerRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Customer success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllCustomerObj []model.Customer = getAllCustomerRequestResult.Data.([]model.Customer)
		
	equalCustomer := cmp.Equal(createCustomerObj.ID, getAllCustomerObj[len(getAllCustomerObj)-1].ID)
		
	if equalCustomer == false {
		t.Error( "Created object is not equal to the last entry in Customer[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Customer
	// --------------------------------------------------------------	
	deleteCustomerRequestResult := dao.DeleteCustomer( createCustomerObj.ID )

	if deleteCustomerRequestResult.Success == false {
			t.Error(deleteCustomerRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Customer success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getCustomerRequestResult = dao.GetCustomer( createCustomerObj.ID )
	
	if getCustomerRequestResult.Success == true {
		t.Error(getCustomerRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestApplicationCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Application
	//----------------------------------------------------------------------------
	ApplicationObj := model.Application{
        ApplicationNumber:"test value for ApplicationNumber",
        SubmissionDate:time.Now(),
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createApplicationRequestResult := dao.CreateApplication( ApplicationObj )
	
	if createApplicationRequestResult.Success == false {
		t.Error(createApplicationRequestResult.Msg)
	} else {
		fmt.Println("Check Create Application success...")
	}
	
	createApplicationObj, ok := createApplicationRequestResult.Data.(model.Application)

    if !ok {
        t.Fatalf("Expected Application, got %T", createApplicationRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Application Obj ID
	// --------------------------------------------------------------	
	if createApplicationObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Application" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getApplicationRequestResult := dao.GetApplication( createApplicationObj.ID )
	
	if getApplicationRequestResult.Success == false {
		t.Error(getApplicationRequestResult.Msg)
	} else {
		fmt.Println("Check Get Application success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getApplicationObj, ok := getApplicationRequestResult.Data.(model.Application)

    if !ok {
        t.Fatalf("Expected Application, got %T", getApplicationRequestResult.Data)
    }

	compareApplication := cmp.Equal(createApplicationObj.ID, getApplicationObj.ID)
	
	if  compareApplication == false	{
		t.Error( "Created Application object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllApplicationRequestResult := dao.GetAllApplication()

	if getAllApplicationRequestResult.Success == false {
			t.Error(getAllApplicationRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Application success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllApplicationObj []model.Application = getAllApplicationRequestResult.Data.([]model.Application)
		
	equalApplication := cmp.Equal(createApplicationObj.ID, getAllApplicationObj[len(getAllApplicationObj)-1].ID)
		
	if equalApplication == false {
		t.Error( "Created object is not equal to the last entry in Application[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Application
	// --------------------------------------------------------------	
	deleteApplicationRequestResult := dao.DeleteApplication( createApplicationObj.ID )

	if deleteApplicationRequestResult.Success == false {
			t.Error(deleteApplicationRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Application success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getApplicationRequestResult = dao.GetApplication( createApplicationObj.ID )
	
	if getApplicationRequestResult.Success == true {
		t.Error(getApplicationRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestQuoteCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Quote
	//----------------------------------------------------------------------------
	QuoteObj := model.Quote{
        QuoteNumber:"test value for QuoteNumber",
        TotalPremium:model.Money{},
        RatingDate:time.Now(),
        AsBound:true,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createQuoteRequestResult := dao.CreateQuote( QuoteObj )
	
	if createQuoteRequestResult.Success == false {
		t.Error(createQuoteRequestResult.Msg)
	} else {
		fmt.Println("Check Create Quote success...")
	}
	
	createQuoteObj, ok := createQuoteRequestResult.Data.(model.Quote)

    if !ok {
        t.Fatalf("Expected Quote, got %T", createQuoteRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Quote Obj ID
	// --------------------------------------------------------------	
	if createQuoteObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Quote" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getQuoteRequestResult := dao.GetQuote( createQuoteObj.ID )
	
	if getQuoteRequestResult.Success == false {
		t.Error(getQuoteRequestResult.Msg)
	} else {
		fmt.Println("Check Get Quote success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getQuoteObj, ok := getQuoteRequestResult.Data.(model.Quote)

    if !ok {
        t.Fatalf("Expected Quote, got %T", getQuoteRequestResult.Data)
    }

	compareQuote := cmp.Equal(createQuoteObj.ID, getQuoteObj.ID)
	
	if  compareQuote == false	{
		t.Error( "Created Quote object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllQuoteRequestResult := dao.GetAllQuote()

	if getAllQuoteRequestResult.Success == false {
			t.Error(getAllQuoteRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Quote success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllQuoteObj []model.Quote = getAllQuoteRequestResult.Data.([]model.Quote)
		
	equalQuote := cmp.Equal(createQuoteObj.ID, getAllQuoteObj[len(getAllQuoteObj)-1].ID)
		
	if equalQuote == false {
		t.Error( "Created object is not equal to the last entry in Quote[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Quote
	// --------------------------------------------------------------	
	deleteQuoteRequestResult := dao.DeleteQuote( createQuoteObj.ID )

	if deleteQuoteRequestResult.Success == false {
			t.Error(deleteQuoteRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Quote success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getQuoteRequestResult = dao.GetQuote( createQuoteObj.ID )
	
	if getQuoteRequestResult.Success == true {
		t.Error(getQuoteRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestUnderwritingDecisionCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for UnderwritingDecision
	//----------------------------------------------------------------------------
	UnderwritingDecisionObj := model.UnderwritingDecision{
        Notes:"test value for Notes",
        DecisionDate:time.Now(),
        Decision:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createUnderwritingDecisionRequestResult := dao.CreateUnderwritingDecision( UnderwritingDecisionObj )
	
	if createUnderwritingDecisionRequestResult.Success == false {
		t.Error(createUnderwritingDecisionRequestResult.Msg)
	} else {
		fmt.Println("Check Create UnderwritingDecision success...")
	}
	
	createUnderwritingDecisionObj, ok := createUnderwritingDecisionRequestResult.Data.(model.UnderwritingDecision)

    if !ok {
        t.Fatalf("Expected UnderwritingDecision, got %T", createUnderwritingDecisionRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check UnderwritingDecision Obj ID
	// --------------------------------------------------------------	
	if createUnderwritingDecisionObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for UnderwritingDecision" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getUnderwritingDecisionRequestResult := dao.GetUnderwritingDecision( createUnderwritingDecisionObj.ID )
	
	if getUnderwritingDecisionRequestResult.Success == false {
		t.Error(getUnderwritingDecisionRequestResult.Msg)
	} else {
		fmt.Println("Check Get UnderwritingDecision success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getUnderwritingDecisionObj, ok := getUnderwritingDecisionRequestResult.Data.(model.UnderwritingDecision)

    if !ok {
        t.Fatalf("Expected UnderwritingDecision, got %T", getUnderwritingDecisionRequestResult.Data)
    }

	compareUnderwritingDecision := cmp.Equal(createUnderwritingDecisionObj.ID, getUnderwritingDecisionObj.ID)
	
	if  compareUnderwritingDecision == false	{
		t.Error( "Created UnderwritingDecision object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllUnderwritingDecisionRequestResult := dao.GetAllUnderwritingDecision()

	if getAllUnderwritingDecisionRequestResult.Success == false {
			t.Error(getAllUnderwritingDecisionRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll UnderwritingDecision success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllUnderwritingDecisionObj []model.UnderwritingDecision = getAllUnderwritingDecisionRequestResult.Data.([]model.UnderwritingDecision)
		
	equalUnderwritingDecision := cmp.Equal(createUnderwritingDecisionObj.ID, getAllUnderwritingDecisionObj[len(getAllUnderwritingDecisionObj)-1].ID)
		
	if equalUnderwritingDecision == false {
		t.Error( "Created object is not equal to the last entry in UnderwritingDecision[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for UnderwritingDecision
	// --------------------------------------------------------------	
	deleteUnderwritingDecisionRequestResult := dao.DeleteUnderwritingDecision( createUnderwritingDecisionObj.ID )

	if deleteUnderwritingDecisionRequestResult.Success == false {
			t.Error(deleteUnderwritingDecisionRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion UnderwritingDecision success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getUnderwritingDecisionRequestResult = dao.GetUnderwritingDecision( createUnderwritingDecisionObj.ID )
	
	if getUnderwritingDecisionRequestResult.Success == true {
		t.Error(getUnderwritingDecisionRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestUnderwriterCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Underwriter
	//----------------------------------------------------------------------------
	UnderwriterObj := model.Underwriter{
        FirstName:"test value for FirstName",
        LastName:"test value for LastName",
        EmployeeId:"test value for EmployeeId",
        AuthorityLimit:model.Money{},
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createUnderwriterRequestResult := dao.CreateUnderwriter( UnderwriterObj )
	
	if createUnderwriterRequestResult.Success == false {
		t.Error(createUnderwriterRequestResult.Msg)
	} else {
		fmt.Println("Check Create Underwriter success...")
	}
	
	createUnderwriterObj, ok := createUnderwriterRequestResult.Data.(model.Underwriter)

    if !ok {
        t.Fatalf("Expected Underwriter, got %T", createUnderwriterRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Underwriter Obj ID
	// --------------------------------------------------------------	
	if createUnderwriterObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Underwriter" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getUnderwriterRequestResult := dao.GetUnderwriter( createUnderwriterObj.ID )
	
	if getUnderwriterRequestResult.Success == false {
		t.Error(getUnderwriterRequestResult.Msg)
	} else {
		fmt.Println("Check Get Underwriter success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getUnderwriterObj, ok := getUnderwriterRequestResult.Data.(model.Underwriter)

    if !ok {
        t.Fatalf("Expected Underwriter, got %T", getUnderwriterRequestResult.Data)
    }

	compareUnderwriter := cmp.Equal(createUnderwriterObj.ID, getUnderwriterObj.ID)
	
	if  compareUnderwriter == false	{
		t.Error( "Created Underwriter object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllUnderwriterRequestResult := dao.GetAllUnderwriter()

	if getAllUnderwriterRequestResult.Success == false {
			t.Error(getAllUnderwriterRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Underwriter success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllUnderwriterObj []model.Underwriter = getAllUnderwriterRequestResult.Data.([]model.Underwriter)
		
	equalUnderwriter := cmp.Equal(createUnderwriterObj.ID, getAllUnderwriterObj[len(getAllUnderwriterObj)-1].ID)
		
	if equalUnderwriter == false {
		t.Error( "Created object is not equal to the last entry in Underwriter[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Underwriter
	// --------------------------------------------------------------	
	deleteUnderwriterRequestResult := dao.DeleteUnderwriter( createUnderwriterObj.ID )

	if deleteUnderwriterRequestResult.Success == false {
			t.Error(deleteUnderwriterRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Underwriter success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getUnderwriterRequestResult = dao.GetUnderwriter( createUnderwriterObj.ID )
	
	if getUnderwriterRequestResult.Success == true {
		t.Error(getUnderwriterRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestPolicyCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Policy
	//----------------------------------------------------------------------------
	PolicyObj := model.Policy{
        PolicyNumber:model.PolicyNumber{},
        EffectivePeriod:model.DateRange{},
        TotalPremium:model.Money{},
        Status:0,
        PaymentPlan:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createPolicyRequestResult := dao.CreatePolicy( PolicyObj )
	
	if createPolicyRequestResult.Success == false {
		t.Error(createPolicyRequestResult.Msg)
	} else {
		fmt.Println("Check Create Policy success...")
	}
	
	createPolicyObj, ok := createPolicyRequestResult.Data.(model.Policy)

    if !ok {
        t.Fatalf("Expected Policy, got %T", createPolicyRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Policy Obj ID
	// --------------------------------------------------------------	
	if createPolicyObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Policy" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getPolicyRequestResult := dao.GetPolicy( createPolicyObj.ID )
	
	if getPolicyRequestResult.Success == false {
		t.Error(getPolicyRequestResult.Msg)
	} else {
		fmt.Println("Check Get Policy success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getPolicyObj, ok := getPolicyRequestResult.Data.(model.Policy)

    if !ok {
        t.Fatalf("Expected Policy, got %T", getPolicyRequestResult.Data)
    }

	comparePolicy := cmp.Equal(createPolicyObj.ID, getPolicyObj.ID)
	
	if  comparePolicy == false	{
		t.Error( "Created Policy object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllPolicyRequestResult := dao.GetAllPolicy()

	if getAllPolicyRequestResult.Success == false {
			t.Error(getAllPolicyRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Policy success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllPolicyObj []model.Policy = getAllPolicyRequestResult.Data.([]model.Policy)
		
	equalPolicy := cmp.Equal(createPolicyObj.ID, getAllPolicyObj[len(getAllPolicyObj)-1].ID)
		
	if equalPolicy == false {
		t.Error( "Created object is not equal to the last entry in Policy[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Policy
	// --------------------------------------------------------------	
	deletePolicyRequestResult := dao.DeletePolicy( createPolicyObj.ID )

	if deletePolicyRequestResult.Success == false {
			t.Error(deletePolicyRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Policy success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getPolicyRequestResult = dao.GetPolicy( createPolicyObj.ID )
	
	if getPolicyRequestResult.Success == true {
		t.Error(getPolicyRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestEndorsementCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Endorsement
	//----------------------------------------------------------------------------
	EndorsementObj := model.Endorsement{
        EndorsementNumber:"test value for EndorsementNumber",
        EffectiveDate:time.Now(),
        Description:"test value for Description",
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createEndorsementRequestResult := dao.CreateEndorsement( EndorsementObj )
	
	if createEndorsementRequestResult.Success == false {
		t.Error(createEndorsementRequestResult.Msg)
	} else {
		fmt.Println("Check Create Endorsement success...")
	}
	
	createEndorsementObj, ok := createEndorsementRequestResult.Data.(model.Endorsement)

    if !ok {
        t.Fatalf("Expected Endorsement, got %T", createEndorsementRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Endorsement Obj ID
	// --------------------------------------------------------------	
	if createEndorsementObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Endorsement" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getEndorsementRequestResult := dao.GetEndorsement( createEndorsementObj.ID )
	
	if getEndorsementRequestResult.Success == false {
		t.Error(getEndorsementRequestResult.Msg)
	} else {
		fmt.Println("Check Get Endorsement success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getEndorsementObj, ok := getEndorsementRequestResult.Data.(model.Endorsement)

    if !ok {
        t.Fatalf("Expected Endorsement, got %T", getEndorsementRequestResult.Data)
    }

	compareEndorsement := cmp.Equal(createEndorsementObj.ID, getEndorsementObj.ID)
	
	if  compareEndorsement == false	{
		t.Error( "Created Endorsement object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllEndorsementRequestResult := dao.GetAllEndorsement()

	if getAllEndorsementRequestResult.Success == false {
			t.Error(getAllEndorsementRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Endorsement success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllEndorsementObj []model.Endorsement = getAllEndorsementRequestResult.Data.([]model.Endorsement)
		
	equalEndorsement := cmp.Equal(createEndorsementObj.ID, getAllEndorsementObj[len(getAllEndorsementObj)-1].ID)
		
	if equalEndorsement == false {
		t.Error( "Created object is not equal to the last entry in Endorsement[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Endorsement
	// --------------------------------------------------------------	
	deleteEndorsementRequestResult := dao.DeleteEndorsement( createEndorsementObj.ID )

	if deleteEndorsementRequestResult.Success == false {
			t.Error(deleteEndorsementRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Endorsement success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getEndorsementRequestResult = dao.GetEndorsement( createEndorsementObj.ID )
	
	if getEndorsementRequestResult.Success == true {
		t.Error(getEndorsementRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestPolicyCoverageCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for PolicyCoverage
	//----------------------------------------------------------------------------
	PolicyCoverageObj := model.PolicyCoverage{
        Limit:model.Money{},
        Deductible:model.Money{},
        Premium:model.Money{},
        CoverageType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createPolicyCoverageRequestResult := dao.CreatePolicyCoverage( PolicyCoverageObj )
	
	if createPolicyCoverageRequestResult.Success == false {
		t.Error(createPolicyCoverageRequestResult.Msg)
	} else {
		fmt.Println("Check Create PolicyCoverage success...")
	}
	
	createPolicyCoverageObj, ok := createPolicyCoverageRequestResult.Data.(model.PolicyCoverage)

    if !ok {
        t.Fatalf("Expected PolicyCoverage, got %T", createPolicyCoverageRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check PolicyCoverage Obj ID
	// --------------------------------------------------------------	
	if createPolicyCoverageObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for PolicyCoverage" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getPolicyCoverageRequestResult := dao.GetPolicyCoverage( createPolicyCoverageObj.ID )
	
	if getPolicyCoverageRequestResult.Success == false {
		t.Error(getPolicyCoverageRequestResult.Msg)
	} else {
		fmt.Println("Check Get PolicyCoverage success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getPolicyCoverageObj, ok := getPolicyCoverageRequestResult.Data.(model.PolicyCoverage)

    if !ok {
        t.Fatalf("Expected PolicyCoverage, got %T", getPolicyCoverageRequestResult.Data)
    }

	comparePolicyCoverage := cmp.Equal(createPolicyCoverageObj.ID, getPolicyCoverageObj.ID)
	
	if  comparePolicyCoverage == false	{
		t.Error( "Created PolicyCoverage object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllPolicyCoverageRequestResult := dao.GetAllPolicyCoverage()

	if getAllPolicyCoverageRequestResult.Success == false {
			t.Error(getAllPolicyCoverageRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll PolicyCoverage success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllPolicyCoverageObj []model.PolicyCoverage = getAllPolicyCoverageRequestResult.Data.([]model.PolicyCoverage)
		
	equalPolicyCoverage := cmp.Equal(createPolicyCoverageObj.ID, getAllPolicyCoverageObj[len(getAllPolicyCoverageObj)-1].ID)
		
	if equalPolicyCoverage == false {
		t.Error( "Created object is not equal to the last entry in PolicyCoverage[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for PolicyCoverage
	// --------------------------------------------------------------	
	deletePolicyCoverageRequestResult := dao.DeletePolicyCoverage( createPolicyCoverageObj.ID )

	if deletePolicyCoverageRequestResult.Success == false {
			t.Error(deletePolicyCoverageRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion PolicyCoverage success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getPolicyCoverageRequestResult = dao.GetPolicyCoverage( createPolicyCoverageObj.ID )
	
	if getPolicyCoverageRequestResult.Success == true {
		t.Error(getPolicyCoverageRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestInsuredObjectCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for InsuredObject
	//----------------------------------------------------------------------------
	InsuredObjectObj := model.InsuredObject{
        Description:"test value for Description",
        SerialOrId:"test value for SerialOrId",
        PrimaryAddress:model.Address{},
        ObjectType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createInsuredObjectRequestResult := dao.CreateInsuredObject( InsuredObjectObj )
	
	if createInsuredObjectRequestResult.Success == false {
		t.Error(createInsuredObjectRequestResult.Msg)
	} else {
		fmt.Println("Check Create InsuredObject success...")
	}
	
	createInsuredObjectObj, ok := createInsuredObjectRequestResult.Data.(model.InsuredObject)

    if !ok {
        t.Fatalf("Expected InsuredObject, got %T", createInsuredObjectRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check InsuredObject Obj ID
	// --------------------------------------------------------------	
	if createInsuredObjectObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for InsuredObject" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getInsuredObjectRequestResult := dao.GetInsuredObject( createInsuredObjectObj.ID )
	
	if getInsuredObjectRequestResult.Success == false {
		t.Error(getInsuredObjectRequestResult.Msg)
	} else {
		fmt.Println("Check Get InsuredObject success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getInsuredObjectObj, ok := getInsuredObjectRequestResult.Data.(model.InsuredObject)

    if !ok {
        t.Fatalf("Expected InsuredObject, got %T", getInsuredObjectRequestResult.Data)
    }

	compareInsuredObject := cmp.Equal(createInsuredObjectObj.ID, getInsuredObjectObj.ID)
	
	if  compareInsuredObject == false	{
		t.Error( "Created InsuredObject object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllInsuredObjectRequestResult := dao.GetAllInsuredObject()

	if getAllInsuredObjectRequestResult.Success == false {
			t.Error(getAllInsuredObjectRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll InsuredObject success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllInsuredObjectObj []model.InsuredObject = getAllInsuredObjectRequestResult.Data.([]model.InsuredObject)
		
	equalInsuredObject := cmp.Equal(createInsuredObjectObj.ID, getAllInsuredObjectObj[len(getAllInsuredObjectObj)-1].ID)
		
	if equalInsuredObject == false {
		t.Error( "Created object is not equal to the last entry in InsuredObject[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for InsuredObject
	// --------------------------------------------------------------	
	deleteInsuredObjectRequestResult := dao.DeleteInsuredObject( createInsuredObjectObj.ID )

	if deleteInsuredObjectRequestResult.Success == false {
			t.Error(deleteInsuredObjectRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion InsuredObject success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getInsuredObjectRequestResult = dao.GetInsuredObject( createInsuredObjectObj.ID )
	
	if getInsuredObjectRequestResult.Success == true {
		t.Error(getInsuredObjectRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestBeneficiaryCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Beneficiary
	//----------------------------------------------------------------------------
	BeneficiaryObj := model.Beneficiary{
        Name:"test value for Name",
        Share:model.Percentage{},
        Relationship:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createBeneficiaryRequestResult := dao.CreateBeneficiary( BeneficiaryObj )
	
	if createBeneficiaryRequestResult.Success == false {
		t.Error(createBeneficiaryRequestResult.Msg)
	} else {
		fmt.Println("Check Create Beneficiary success...")
	}
	
	createBeneficiaryObj, ok := createBeneficiaryRequestResult.Data.(model.Beneficiary)

    if !ok {
        t.Fatalf("Expected Beneficiary, got %T", createBeneficiaryRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Beneficiary Obj ID
	// --------------------------------------------------------------	
	if createBeneficiaryObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Beneficiary" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getBeneficiaryRequestResult := dao.GetBeneficiary( createBeneficiaryObj.ID )
	
	if getBeneficiaryRequestResult.Success == false {
		t.Error(getBeneficiaryRequestResult.Msg)
	} else {
		fmt.Println("Check Get Beneficiary success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getBeneficiaryObj, ok := getBeneficiaryRequestResult.Data.(model.Beneficiary)

    if !ok {
        t.Fatalf("Expected Beneficiary, got %T", getBeneficiaryRequestResult.Data)
    }

	compareBeneficiary := cmp.Equal(createBeneficiaryObj.ID, getBeneficiaryObj.ID)
	
	if  compareBeneficiary == false	{
		t.Error( "Created Beneficiary object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllBeneficiaryRequestResult := dao.GetAllBeneficiary()

	if getAllBeneficiaryRequestResult.Success == false {
			t.Error(getAllBeneficiaryRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Beneficiary success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllBeneficiaryObj []model.Beneficiary = getAllBeneficiaryRequestResult.Data.([]model.Beneficiary)
		
	equalBeneficiary := cmp.Equal(createBeneficiaryObj.ID, getAllBeneficiaryObj[len(getAllBeneficiaryObj)-1].ID)
		
	if equalBeneficiary == false {
		t.Error( "Created object is not equal to the last entry in Beneficiary[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Beneficiary
	// --------------------------------------------------------------	
	deleteBeneficiaryRequestResult := dao.DeleteBeneficiary( createBeneficiaryObj.ID )

	if deleteBeneficiaryRequestResult.Success == false {
			t.Error(deleteBeneficiaryRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Beneficiary success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getBeneficiaryRequestResult = dao.GetBeneficiary( createBeneficiaryObj.ID )
	
	if getBeneficiaryRequestResult.Success == true {
		t.Error(getBeneficiaryRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestBillingAccountCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for BillingAccount
	//----------------------------------------------------------------------------
	BillingAccountObj := model.BillingAccount{
        AccountNumber:"test value for AccountNumber",
        Balance:model.Money{},
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createBillingAccountRequestResult := dao.CreateBillingAccount( BillingAccountObj )
	
	if createBillingAccountRequestResult.Success == false {
		t.Error(createBillingAccountRequestResult.Msg)
	} else {
		fmt.Println("Check Create BillingAccount success...")
	}
	
	createBillingAccountObj, ok := createBillingAccountRequestResult.Data.(model.BillingAccount)

    if !ok {
        t.Fatalf("Expected BillingAccount, got %T", createBillingAccountRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check BillingAccount Obj ID
	// --------------------------------------------------------------	
	if createBillingAccountObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for BillingAccount" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getBillingAccountRequestResult := dao.GetBillingAccount( createBillingAccountObj.ID )
	
	if getBillingAccountRequestResult.Success == false {
		t.Error(getBillingAccountRequestResult.Msg)
	} else {
		fmt.Println("Check Get BillingAccount success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getBillingAccountObj, ok := getBillingAccountRequestResult.Data.(model.BillingAccount)

    if !ok {
        t.Fatalf("Expected BillingAccount, got %T", getBillingAccountRequestResult.Data)
    }

	compareBillingAccount := cmp.Equal(createBillingAccountObj.ID, getBillingAccountObj.ID)
	
	if  compareBillingAccount == false	{
		t.Error( "Created BillingAccount object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllBillingAccountRequestResult := dao.GetAllBillingAccount()

	if getAllBillingAccountRequestResult.Success == false {
			t.Error(getAllBillingAccountRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll BillingAccount success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllBillingAccountObj []model.BillingAccount = getAllBillingAccountRequestResult.Data.([]model.BillingAccount)
		
	equalBillingAccount := cmp.Equal(createBillingAccountObj.ID, getAllBillingAccountObj[len(getAllBillingAccountObj)-1].ID)
		
	if equalBillingAccount == false {
		t.Error( "Created object is not equal to the last entry in BillingAccount[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for BillingAccount
	// --------------------------------------------------------------	
	deleteBillingAccountRequestResult := dao.DeleteBillingAccount( createBillingAccountObj.ID )

	if deleteBillingAccountRequestResult.Success == false {
			t.Error(deleteBillingAccountRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion BillingAccount success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getBillingAccountRequestResult = dao.GetBillingAccount( createBillingAccountObj.ID )
	
	if getBillingAccountRequestResult.Success == true {
		t.Error(getBillingAccountRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestInvoiceCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Invoice
	//----------------------------------------------------------------------------
	InvoiceObj := model.Invoice{
        InvoiceNumber:"test value for InvoiceNumber",
        DueDate:time.Now(),
        TotalDue:model.Money{},
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createInvoiceRequestResult := dao.CreateInvoice( InvoiceObj )
	
	if createInvoiceRequestResult.Success == false {
		t.Error(createInvoiceRequestResult.Msg)
	} else {
		fmt.Println("Check Create Invoice success...")
	}
	
	createInvoiceObj, ok := createInvoiceRequestResult.Data.(model.Invoice)

    if !ok {
        t.Fatalf("Expected Invoice, got %T", createInvoiceRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Invoice Obj ID
	// --------------------------------------------------------------	
	if createInvoiceObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Invoice" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getInvoiceRequestResult := dao.GetInvoice( createInvoiceObj.ID )
	
	if getInvoiceRequestResult.Success == false {
		t.Error(getInvoiceRequestResult.Msg)
	} else {
		fmt.Println("Check Get Invoice success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getInvoiceObj, ok := getInvoiceRequestResult.Data.(model.Invoice)

    if !ok {
        t.Fatalf("Expected Invoice, got %T", getInvoiceRequestResult.Data)
    }

	compareInvoice := cmp.Equal(createInvoiceObj.ID, getInvoiceObj.ID)
	
	if  compareInvoice == false	{
		t.Error( "Created Invoice object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllInvoiceRequestResult := dao.GetAllInvoice()

	if getAllInvoiceRequestResult.Success == false {
			t.Error(getAllInvoiceRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Invoice success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllInvoiceObj []model.Invoice = getAllInvoiceRequestResult.Data.([]model.Invoice)
		
	equalInvoice := cmp.Equal(createInvoiceObj.ID, getAllInvoiceObj[len(getAllInvoiceObj)-1].ID)
		
	if equalInvoice == false {
		t.Error( "Created object is not equal to the last entry in Invoice[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Invoice
	// --------------------------------------------------------------	
	deleteInvoiceRequestResult := dao.DeleteInvoice( createInvoiceObj.ID )

	if deleteInvoiceRequestResult.Success == false {
			t.Error(deleteInvoiceRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Invoice success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getInvoiceRequestResult = dao.GetInvoice( createInvoiceObj.ID )
	
	if getInvoiceRequestResult.Success == true {
		t.Error(getInvoiceRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestPaymentCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Payment
	//----------------------------------------------------------------------------
	PaymentObj := model.Payment{
        PaymentReference:"test value for PaymentReference",
        Amount:model.Money{},
        PaymentDate:time.Now(),
        Method:0,
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createPaymentRequestResult := dao.CreatePayment( PaymentObj )
	
	if createPaymentRequestResult.Success == false {
		t.Error(createPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Create Payment success...")
	}
	
	createPaymentObj, ok := createPaymentRequestResult.Data.(model.Payment)

    if !ok {
        t.Fatalf("Expected Payment, got %T", createPaymentRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Payment Obj ID
	// --------------------------------------------------------------	
	if createPaymentObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Payment" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getPaymentRequestResult := dao.GetPayment( createPaymentObj.ID )
	
	if getPaymentRequestResult.Success == false {
		t.Error(getPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Get Payment success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getPaymentObj, ok := getPaymentRequestResult.Data.(model.Payment)

    if !ok {
        t.Fatalf("Expected Payment, got %T", getPaymentRequestResult.Data)
    }

	comparePayment := cmp.Equal(createPaymentObj.ID, getPaymentObj.ID)
	
	if  comparePayment == false	{
		t.Error( "Created Payment object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllPaymentRequestResult := dao.GetAllPayment()

	if getAllPaymentRequestResult.Success == false {
			t.Error(getAllPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Payment success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllPaymentObj []model.Payment = getAllPaymentRequestResult.Data.([]model.Payment)
		
	equalPayment := cmp.Equal(createPaymentObj.ID, getAllPaymentObj[len(getAllPaymentObj)-1].ID)
		
	if equalPayment == false {
		t.Error( "Created object is not equal to the last entry in Payment[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Payment
	// --------------------------------------------------------------	
	deletePaymentRequestResult := dao.DeletePayment( createPaymentObj.ID )

	if deletePaymentRequestResult.Success == false {
			t.Error(deletePaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Payment success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getPaymentRequestResult = dao.GetPayment( createPaymentObj.ID )
	
	if getPaymentRequestResult.Success == true {
		t.Error(getPaymentRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestClaimCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Claim
	//----------------------------------------------------------------------------
	ClaimObj := model.Claim{
        ClaimNumber:model.ClaimNumber{},
        NoticeDate:time.Now(),
        LossDate:time.Now(),
        ReportedBy:"test value for ReportedBy",
        Status:0,
        LossCause:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createClaimRequestResult := dao.CreateClaim( ClaimObj )
	
	if createClaimRequestResult.Success == false {
		t.Error(createClaimRequestResult.Msg)
	} else {
		fmt.Println("Check Create Claim success...")
	}
	
	createClaimObj, ok := createClaimRequestResult.Data.(model.Claim)

    if !ok {
        t.Fatalf("Expected Claim, got %T", createClaimRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Claim Obj ID
	// --------------------------------------------------------------	
	if createClaimObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Claim" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getClaimRequestResult := dao.GetClaim( createClaimObj.ID )
	
	if getClaimRequestResult.Success == false {
		t.Error(getClaimRequestResult.Msg)
	} else {
		fmt.Println("Check Get Claim success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getClaimObj, ok := getClaimRequestResult.Data.(model.Claim)

    if !ok {
        t.Fatalf("Expected Claim, got %T", getClaimRequestResult.Data)
    }

	compareClaim := cmp.Equal(createClaimObj.ID, getClaimObj.ID)
	
	if  compareClaim == false	{
		t.Error( "Created Claim object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllClaimRequestResult := dao.GetAllClaim()

	if getAllClaimRequestResult.Success == false {
			t.Error(getAllClaimRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Claim success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllClaimObj []model.Claim = getAllClaimRequestResult.Data.([]model.Claim)
		
	equalClaim := cmp.Equal(createClaimObj.ID, getAllClaimObj[len(getAllClaimObj)-1].ID)
		
	if equalClaim == false {
		t.Error( "Created object is not equal to the last entry in Claim[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Claim
	// --------------------------------------------------------------	
	deleteClaimRequestResult := dao.DeleteClaim( createClaimObj.ID )

	if deleteClaimRequestResult.Success == false {
			t.Error(deleteClaimRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Claim success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getClaimRequestResult = dao.GetClaim( createClaimObj.ID )
	
	if getClaimRequestResult.Success == true {
		t.Error(getClaimRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestIncidentCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Incident
	//----------------------------------------------------------------------------
	IncidentObj := model.Incident{
        Location:model.Address{},
        Description:"test value for Description",
        IncidentType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createIncidentRequestResult := dao.CreateIncident( IncidentObj )
	
	if createIncidentRequestResult.Success == false {
		t.Error(createIncidentRequestResult.Msg)
	} else {
		fmt.Println("Check Create Incident success...")
	}
	
	createIncidentObj, ok := createIncidentRequestResult.Data.(model.Incident)

    if !ok {
        t.Fatalf("Expected Incident, got %T", createIncidentRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Incident Obj ID
	// --------------------------------------------------------------	
	if createIncidentObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Incident" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getIncidentRequestResult := dao.GetIncident( createIncidentObj.ID )
	
	if getIncidentRequestResult.Success == false {
		t.Error(getIncidentRequestResult.Msg)
	} else {
		fmt.Println("Check Get Incident success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getIncidentObj, ok := getIncidentRequestResult.Data.(model.Incident)

    if !ok {
        t.Fatalf("Expected Incident, got %T", getIncidentRequestResult.Data)
    }

	compareIncident := cmp.Equal(createIncidentObj.ID, getIncidentObj.ID)
	
	if  compareIncident == false	{
		t.Error( "Created Incident object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllIncidentRequestResult := dao.GetAllIncident()

	if getAllIncidentRequestResult.Success == false {
			t.Error(getAllIncidentRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Incident success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllIncidentObj []model.Incident = getAllIncidentRequestResult.Data.([]model.Incident)
		
	equalIncident := cmp.Equal(createIncidentObj.ID, getAllIncidentObj[len(getAllIncidentObj)-1].ID)
		
	if equalIncident == false {
		t.Error( "Created object is not equal to the last entry in Incident[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Incident
	// --------------------------------------------------------------	
	deleteIncidentRequestResult := dao.DeleteIncident( createIncidentObj.ID )

	if deleteIncidentRequestResult.Success == false {
			t.Error(deleteIncidentRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Incident success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getIncidentRequestResult = dao.GetIncident( createIncidentObj.ID )
	
	if getIncidentRequestResult.Success == true {
		t.Error(getIncidentRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestExposureCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Exposure
	//----------------------------------------------------------------------------
	ExposureObj := model.Exposure{
        ExposureType:0,
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createExposureRequestResult := dao.CreateExposure( ExposureObj )
	
	if createExposureRequestResult.Success == false {
		t.Error(createExposureRequestResult.Msg)
	} else {
		fmt.Println("Check Create Exposure success...")
	}
	
	createExposureObj, ok := createExposureRequestResult.Data.(model.Exposure)

    if !ok {
        t.Fatalf("Expected Exposure, got %T", createExposureRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Exposure Obj ID
	// --------------------------------------------------------------	
	if createExposureObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Exposure" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getExposureRequestResult := dao.GetExposure( createExposureObj.ID )
	
	if getExposureRequestResult.Success == false {
		t.Error(getExposureRequestResult.Msg)
	} else {
		fmt.Println("Check Get Exposure success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getExposureObj, ok := getExposureRequestResult.Data.(model.Exposure)

    if !ok {
        t.Fatalf("Expected Exposure, got %T", getExposureRequestResult.Data)
    }

	compareExposure := cmp.Equal(createExposureObj.ID, getExposureObj.ID)
	
	if  compareExposure == false	{
		t.Error( "Created Exposure object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllExposureRequestResult := dao.GetAllExposure()

	if getAllExposureRequestResult.Success == false {
			t.Error(getAllExposureRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Exposure success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllExposureObj []model.Exposure = getAllExposureRequestResult.Data.([]model.Exposure)
		
	equalExposure := cmp.Equal(createExposureObj.ID, getAllExposureObj[len(getAllExposureObj)-1].ID)
		
	if equalExposure == false {
		t.Error( "Created object is not equal to the last entry in Exposure[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Exposure
	// --------------------------------------------------------------	
	deleteExposureRequestResult := dao.DeleteExposure( createExposureObj.ID )

	if deleteExposureRequestResult.Success == false {
			t.Error(deleteExposureRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Exposure success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getExposureRequestResult = dao.GetExposure( createExposureObj.ID )
	
	if getExposureRequestResult.Success == true {
		t.Error(getExposureRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestAdjusterCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Adjuster
	//----------------------------------------------------------------------------
	AdjusterObj := model.Adjuster{
        FirstName:"test value for FirstName",
        LastName:"test value for LastName",
        LicenseNumber:"test value for LicenseNumber",
        AdjusterType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createAdjusterRequestResult := dao.CreateAdjuster( AdjusterObj )
	
	if createAdjusterRequestResult.Success == false {
		t.Error(createAdjusterRequestResult.Msg)
	} else {
		fmt.Println("Check Create Adjuster success...")
	}
	
	createAdjusterObj, ok := createAdjusterRequestResult.Data.(model.Adjuster)

    if !ok {
        t.Fatalf("Expected Adjuster, got %T", createAdjusterRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Adjuster Obj ID
	// --------------------------------------------------------------	
	if createAdjusterObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Adjuster" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getAdjusterRequestResult := dao.GetAdjuster( createAdjusterObj.ID )
	
	if getAdjusterRequestResult.Success == false {
		t.Error(getAdjusterRequestResult.Msg)
	} else {
		fmt.Println("Check Get Adjuster success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getAdjusterObj, ok := getAdjusterRequestResult.Data.(model.Adjuster)

    if !ok {
        t.Fatalf("Expected Adjuster, got %T", getAdjusterRequestResult.Data)
    }

	compareAdjuster := cmp.Equal(createAdjusterObj.ID, getAdjusterObj.ID)
	
	if  compareAdjuster == false	{
		t.Error( "Created Adjuster object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllAdjusterRequestResult := dao.GetAllAdjuster()

	if getAllAdjusterRequestResult.Success == false {
			t.Error(getAllAdjusterRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Adjuster success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllAdjusterObj []model.Adjuster = getAllAdjusterRequestResult.Data.([]model.Adjuster)
		
	equalAdjuster := cmp.Equal(createAdjusterObj.ID, getAllAdjusterObj[len(getAllAdjusterObj)-1].ID)
		
	if equalAdjuster == false {
		t.Error( "Created object is not equal to the last entry in Adjuster[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Adjuster
	// --------------------------------------------------------------	
	deleteAdjusterRequestResult := dao.DeleteAdjuster( createAdjusterObj.ID )

	if deleteAdjusterRequestResult.Success == false {
			t.Error(deleteAdjusterRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Adjuster success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getAdjusterRequestResult = dao.GetAdjuster( createAdjusterObj.ID )
	
	if getAdjusterRequestResult.Success == true {
		t.Error(getAdjusterRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestClaimReserveCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for ClaimReserve
	//----------------------------------------------------------------------------
	ClaimReserveObj := model.ClaimReserve{
        Amount:model.Money{},
        SetDate:time.Now(),
        ReserveType:0,
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createClaimReserveRequestResult := dao.CreateClaimReserve( ClaimReserveObj )
	
	if createClaimReserveRequestResult.Success == false {
		t.Error(createClaimReserveRequestResult.Msg)
	} else {
		fmt.Println("Check Create ClaimReserve success...")
	}
	
	createClaimReserveObj, ok := createClaimReserveRequestResult.Data.(model.ClaimReserve)

    if !ok {
        t.Fatalf("Expected ClaimReserve, got %T", createClaimReserveRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check ClaimReserve Obj ID
	// --------------------------------------------------------------	
	if createClaimReserveObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for ClaimReserve" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getClaimReserveRequestResult := dao.GetClaimReserve( createClaimReserveObj.ID )
	
	if getClaimReserveRequestResult.Success == false {
		t.Error(getClaimReserveRequestResult.Msg)
	} else {
		fmt.Println("Check Get ClaimReserve success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getClaimReserveObj, ok := getClaimReserveRequestResult.Data.(model.ClaimReserve)

    if !ok {
        t.Fatalf("Expected ClaimReserve, got %T", getClaimReserveRequestResult.Data)
    }

	compareClaimReserve := cmp.Equal(createClaimReserveObj.ID, getClaimReserveObj.ID)
	
	if  compareClaimReserve == false	{
		t.Error( "Created ClaimReserve object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllClaimReserveRequestResult := dao.GetAllClaimReserve()

	if getAllClaimReserveRequestResult.Success == false {
			t.Error(getAllClaimReserveRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll ClaimReserve success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllClaimReserveObj []model.ClaimReserve = getAllClaimReserveRequestResult.Data.([]model.ClaimReserve)
		
	equalClaimReserve := cmp.Equal(createClaimReserveObj.ID, getAllClaimReserveObj[len(getAllClaimReserveObj)-1].ID)
		
	if equalClaimReserve == false {
		t.Error( "Created object is not equal to the last entry in ClaimReserve[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for ClaimReserve
	// --------------------------------------------------------------	
	deleteClaimReserveRequestResult := dao.DeleteClaimReserve( createClaimReserveObj.ID )

	if deleteClaimReserveRequestResult.Success == false {
			t.Error(deleteClaimReserveRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion ClaimReserve success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getClaimReserveRequestResult = dao.GetClaimReserve( createClaimReserveObj.ID )
	
	if getClaimReserveRequestResult.Success == true {
		t.Error(getClaimReserveRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestClaimPaymentCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for ClaimPayment
	//----------------------------------------------------------------------------
	ClaimPaymentObj := model.ClaimPayment{
        PaymentNumber:"test value for PaymentNumber",
        Amount:model.Money{},
        PaymentDate:time.Now(),
        PayeeType:0,
        Method:0,
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createClaimPaymentRequestResult := dao.CreateClaimPayment( ClaimPaymentObj )
	
	if createClaimPaymentRequestResult.Success == false {
		t.Error(createClaimPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Create ClaimPayment success...")
	}
	
	createClaimPaymentObj, ok := createClaimPaymentRequestResult.Data.(model.ClaimPayment)

    if !ok {
        t.Fatalf("Expected ClaimPayment, got %T", createClaimPaymentRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check ClaimPayment Obj ID
	// --------------------------------------------------------------	
	if createClaimPaymentObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for ClaimPayment" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getClaimPaymentRequestResult := dao.GetClaimPayment( createClaimPaymentObj.ID )
	
	if getClaimPaymentRequestResult.Success == false {
		t.Error(getClaimPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Get ClaimPayment success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getClaimPaymentObj, ok := getClaimPaymentRequestResult.Data.(model.ClaimPayment)

    if !ok {
        t.Fatalf("Expected ClaimPayment, got %T", getClaimPaymentRequestResult.Data)
    }

	compareClaimPayment := cmp.Equal(createClaimPaymentObj.ID, getClaimPaymentObj.ID)
	
	if  compareClaimPayment == false	{
		t.Error( "Created ClaimPayment object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllClaimPaymentRequestResult := dao.GetAllClaimPayment()

	if getAllClaimPaymentRequestResult.Success == false {
			t.Error(getAllClaimPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll ClaimPayment success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllClaimPaymentObj []model.ClaimPayment = getAllClaimPaymentRequestResult.Data.([]model.ClaimPayment)
		
	equalClaimPayment := cmp.Equal(createClaimPaymentObj.ID, getAllClaimPaymentObj[len(getAllClaimPaymentObj)-1].ID)
		
	if equalClaimPayment == false {
		t.Error( "Created object is not equal to the last entry in ClaimPayment[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for ClaimPayment
	// --------------------------------------------------------------	
	deleteClaimPaymentRequestResult := dao.DeleteClaimPayment( createClaimPaymentObj.ID )

	if deleteClaimPaymentRequestResult.Success == false {
			t.Error(deleteClaimPaymentRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion ClaimPayment success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getClaimPaymentRequestResult = dao.GetClaimPayment( createClaimPaymentObj.ID )
	
	if getClaimPaymentRequestResult.Success == true {
		t.Error(getClaimPaymentRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestServiceProvisionerCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for ServiceProvisioner
	//----------------------------------------------------------------------------
	ServiceProvisionerObj := model.ServiceProvisioner{
        Name:"test value for Name",
        TaxId:"test value for TaxId",
        ProviderType:0,
        NetworkStatus:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createServiceProvisionerRequestResult := dao.CreateServiceProvisioner( ServiceProvisionerObj )
	
	if createServiceProvisionerRequestResult.Success == false {
		t.Error(createServiceProvisionerRequestResult.Msg)
	} else {
		fmt.Println("Check Create ServiceProvisioner success...")
	}
	
	createServiceProvisionerObj, ok := createServiceProvisionerRequestResult.Data.(model.ServiceProvisioner)

    if !ok {
        t.Fatalf("Expected ServiceProvisioner, got %T", createServiceProvisionerRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check ServiceProvisioner Obj ID
	// --------------------------------------------------------------	
	if createServiceProvisionerObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for ServiceProvisioner" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getServiceProvisionerRequestResult := dao.GetServiceProvisioner( createServiceProvisionerObj.ID )
	
	if getServiceProvisionerRequestResult.Success == false {
		t.Error(getServiceProvisionerRequestResult.Msg)
	} else {
		fmt.Println("Check Get ServiceProvisioner success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getServiceProvisionerObj, ok := getServiceProvisionerRequestResult.Data.(model.ServiceProvisioner)

    if !ok {
        t.Fatalf("Expected ServiceProvisioner, got %T", getServiceProvisionerRequestResult.Data)
    }

	compareServiceProvisioner := cmp.Equal(createServiceProvisionerObj.ID, getServiceProvisionerObj.ID)
	
	if  compareServiceProvisioner == false	{
		t.Error( "Created ServiceProvisioner object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllServiceProvisionerRequestResult := dao.GetAllServiceProvisioner()

	if getAllServiceProvisionerRequestResult.Success == false {
			t.Error(getAllServiceProvisionerRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll ServiceProvisioner success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllServiceProvisionerObj []model.ServiceProvisioner = getAllServiceProvisionerRequestResult.Data.([]model.ServiceProvisioner)
		
	equalServiceProvisioner := cmp.Equal(createServiceProvisionerObj.ID, getAllServiceProvisionerObj[len(getAllServiceProvisionerObj)-1].ID)
		
	if equalServiceProvisioner == false {
		t.Error( "Created object is not equal to the last entry in ServiceProvisioner[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for ServiceProvisioner
	// --------------------------------------------------------------	
	deleteServiceProvisionerRequestResult := dao.DeleteServiceProvisioner( createServiceProvisionerObj.ID )

	if deleteServiceProvisionerRequestResult.Success == false {
			t.Error(deleteServiceProvisionerRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion ServiceProvisioner success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getServiceProvisionerRequestResult = dao.GetServiceProvisioner( createServiceProvisionerObj.ID )
	
	if getServiceProvisionerRequestResult.Success == true {
		t.Error(getServiceProvisionerRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestReinsuranceAgreementCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for ReinsuranceAgreement
	//----------------------------------------------------------------------------
	ReinsuranceAgreementObj := model.ReinsuranceAgreement{
        AgreementNumber:"test value for AgreementNumber",
        EffectivePeriod:model.DateRange{},
        Retention:model.Money{},
        Limit:model.Money{},
        CessionPercentage:model.Percentage{},
        ReinsuranceType:0,
        TreatyType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createReinsuranceAgreementRequestResult := dao.CreateReinsuranceAgreement( ReinsuranceAgreementObj )
	
	if createReinsuranceAgreementRequestResult.Success == false {
		t.Error(createReinsuranceAgreementRequestResult.Msg)
	} else {
		fmt.Println("Check Create ReinsuranceAgreement success...")
	}
	
	createReinsuranceAgreementObj, ok := createReinsuranceAgreementRequestResult.Data.(model.ReinsuranceAgreement)

    if !ok {
        t.Fatalf("Expected ReinsuranceAgreement, got %T", createReinsuranceAgreementRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check ReinsuranceAgreement Obj ID
	// --------------------------------------------------------------	
	if createReinsuranceAgreementObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for ReinsuranceAgreement" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getReinsuranceAgreementRequestResult := dao.GetReinsuranceAgreement( createReinsuranceAgreementObj.ID )
	
	if getReinsuranceAgreementRequestResult.Success == false {
		t.Error(getReinsuranceAgreementRequestResult.Msg)
	} else {
		fmt.Println("Check Get ReinsuranceAgreement success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getReinsuranceAgreementObj, ok := getReinsuranceAgreementRequestResult.Data.(model.ReinsuranceAgreement)

    if !ok {
        t.Fatalf("Expected ReinsuranceAgreement, got %T", getReinsuranceAgreementRequestResult.Data)
    }

	compareReinsuranceAgreement := cmp.Equal(createReinsuranceAgreementObj.ID, getReinsuranceAgreementObj.ID)
	
	if  compareReinsuranceAgreement == false	{
		t.Error( "Created ReinsuranceAgreement object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllReinsuranceAgreementRequestResult := dao.GetAllReinsuranceAgreement()

	if getAllReinsuranceAgreementRequestResult.Success == false {
			t.Error(getAllReinsuranceAgreementRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll ReinsuranceAgreement success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllReinsuranceAgreementObj []model.ReinsuranceAgreement = getAllReinsuranceAgreementRequestResult.Data.([]model.ReinsuranceAgreement)
		
	equalReinsuranceAgreement := cmp.Equal(createReinsuranceAgreementObj.ID, getAllReinsuranceAgreementObj[len(getAllReinsuranceAgreementObj)-1].ID)
		
	if equalReinsuranceAgreement == false {
		t.Error( "Created object is not equal to the last entry in ReinsuranceAgreement[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for ReinsuranceAgreement
	// --------------------------------------------------------------	
	deleteReinsuranceAgreementRequestResult := dao.DeleteReinsuranceAgreement( createReinsuranceAgreementObj.ID )

	if deleteReinsuranceAgreementRequestResult.Success == false {
			t.Error(deleteReinsuranceAgreementRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion ReinsuranceAgreement success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getReinsuranceAgreementRequestResult = dao.GetReinsuranceAgreement( createReinsuranceAgreementObj.ID )
	
	if getReinsuranceAgreementRequestResult.Success == true {
		t.Error(getReinsuranceAgreementRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestSubrogationRecoveryCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for SubrogationRecovery
	//----------------------------------------------------------------------------
	SubrogationRecoveryObj := model.SubrogationRecovery{
        RecoveryReference:"test value for RecoveryReference",
        Amount:model.Money{},
        RecoveryDate:time.Now(),
        Status:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createSubrogationRecoveryRequestResult := dao.CreateSubrogationRecovery( SubrogationRecoveryObj )
	
	if createSubrogationRecoveryRequestResult.Success == false {
		t.Error(createSubrogationRecoveryRequestResult.Msg)
	} else {
		fmt.Println("Check Create SubrogationRecovery success...")
	}
	
	createSubrogationRecoveryObj, ok := createSubrogationRecoveryRequestResult.Data.(model.SubrogationRecovery)

    if !ok {
        t.Fatalf("Expected SubrogationRecovery, got %T", createSubrogationRecoveryRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check SubrogationRecovery Obj ID
	// --------------------------------------------------------------	
	if createSubrogationRecoveryObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for SubrogationRecovery" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getSubrogationRecoveryRequestResult := dao.GetSubrogationRecovery( createSubrogationRecoveryObj.ID )
	
	if getSubrogationRecoveryRequestResult.Success == false {
		t.Error(getSubrogationRecoveryRequestResult.Msg)
	} else {
		fmt.Println("Check Get SubrogationRecovery success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getSubrogationRecoveryObj, ok := getSubrogationRecoveryRequestResult.Data.(model.SubrogationRecovery)

    if !ok {
        t.Fatalf("Expected SubrogationRecovery, got %T", getSubrogationRecoveryRequestResult.Data)
    }

	compareSubrogationRecovery := cmp.Equal(createSubrogationRecoveryObj.ID, getSubrogationRecoveryObj.ID)
	
	if  compareSubrogationRecovery == false	{
		t.Error( "Created SubrogationRecovery object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllSubrogationRecoveryRequestResult := dao.GetAllSubrogationRecovery()

	if getAllSubrogationRecoveryRequestResult.Success == false {
			t.Error(getAllSubrogationRecoveryRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll SubrogationRecovery success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllSubrogationRecoveryObj []model.SubrogationRecovery = getAllSubrogationRecoveryRequestResult.Data.([]model.SubrogationRecovery)
		
	equalSubrogationRecovery := cmp.Equal(createSubrogationRecoveryObj.ID, getAllSubrogationRecoveryObj[len(getAllSubrogationRecoveryObj)-1].ID)
		
	if equalSubrogationRecovery == false {
		t.Error( "Created object is not equal to the last entry in SubrogationRecovery[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for SubrogationRecovery
	// --------------------------------------------------------------	
	deleteSubrogationRecoveryRequestResult := dao.DeleteSubrogationRecovery( createSubrogationRecoveryObj.ID )

	if deleteSubrogationRecoveryRequestResult.Success == false {
			t.Error(deleteSubrogationRecoveryRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion SubrogationRecovery success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getSubrogationRecoveryRequestResult = dao.GetSubrogationRecovery( createSubrogationRecoveryObj.ID )
	
	if getSubrogationRecoveryRequestResult.Success == true {
		t.Error(getSubrogationRecoveryRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestThirdPartyCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for ThirdParty
	//----------------------------------------------------------------------------
	ThirdPartyObj := model.ThirdParty{
        Name:"test value for Name",
        TaxId:"test value for TaxId",
        Address:model.Address{},
        PartyType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createThirdPartyRequestResult := dao.CreateThirdParty( ThirdPartyObj )
	
	if createThirdPartyRequestResult.Success == false {
		t.Error(createThirdPartyRequestResult.Msg)
	} else {
		fmt.Println("Check Create ThirdParty success...")
	}
	
	createThirdPartyObj, ok := createThirdPartyRequestResult.Data.(model.ThirdParty)

    if !ok {
        t.Fatalf("Expected ThirdParty, got %T", createThirdPartyRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check ThirdParty Obj ID
	// --------------------------------------------------------------	
	if createThirdPartyObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for ThirdParty" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getThirdPartyRequestResult := dao.GetThirdParty( createThirdPartyObj.ID )
	
	if getThirdPartyRequestResult.Success == false {
		t.Error(getThirdPartyRequestResult.Msg)
	} else {
		fmt.Println("Check Get ThirdParty success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getThirdPartyObj, ok := getThirdPartyRequestResult.Data.(model.ThirdParty)

    if !ok {
        t.Fatalf("Expected ThirdParty, got %T", getThirdPartyRequestResult.Data)
    }

	compareThirdParty := cmp.Equal(createThirdPartyObj.ID, getThirdPartyObj.ID)
	
	if  compareThirdParty == false	{
		t.Error( "Created ThirdParty object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllThirdPartyRequestResult := dao.GetAllThirdParty()

	if getAllThirdPartyRequestResult.Success == false {
			t.Error(getAllThirdPartyRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll ThirdParty success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllThirdPartyObj []model.ThirdParty = getAllThirdPartyRequestResult.Data.([]model.ThirdParty)
		
	equalThirdParty := cmp.Equal(createThirdPartyObj.ID, getAllThirdPartyObj[len(getAllThirdPartyObj)-1].ID)
		
	if equalThirdParty == false {
		t.Error( "Created object is not equal to the last entry in ThirdParty[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for ThirdParty
	// --------------------------------------------------------------	
	deleteThirdPartyRequestResult := dao.DeleteThirdParty( createThirdPartyObj.ID )

	if deleteThirdPartyRequestResult.Success == false {
			t.Error(deleteThirdPartyRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion ThirdParty success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getThirdPartyRequestResult = dao.GetThirdParty( createThirdPartyObj.ID )
	
	if getThirdPartyRequestResult.Success == true {
		t.Error(getThirdPartyRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}


func TestDocumentCRUD(t *testing.T) {

	//----------------------------------------------------------------------------
	// Test CRUD for Document
	//----------------------------------------------------------------------------
	DocumentObj := model.Document{
        FileName:"test value for FileName",
        UploadedDate:time.Now(),
        DocumentType:0,
	}

	// --------------------------------------------------------------
	// Check Create
	// --------------------------------------------------------------
	createDocumentRequestResult := dao.CreateDocument( DocumentObj )
	
	if createDocumentRequestResult.Success == false {
		t.Error(createDocumentRequestResult.Msg)
	} else {
		fmt.Println("Check Create Document success...")
	}
	
	createDocumentObj, ok := createDocumentRequestResult.Data.(model.Document)

    if !ok {
        t.Fatalf("Expected Document, got %T", createDocumentRequestResult.Data)
    }

	// --------------------------------------------------------------
	// Check Document Obj ID
	// --------------------------------------------------------------	
	if createDocumentObj.ID == uuid.Nil {
	    t.Error( "The ORM failed to assign and ID for Document" )
	}	

	// --------------------------------------------------------------
	// Check Get
	// --------------------------------------------------------------	
	getDocumentRequestResult := dao.GetDocument( createDocumentObj.ID )
	
	if getDocumentRequestResult.Success == false {
		t.Error(getDocumentRequestResult.Msg)
	} else {
		fmt.Println("Check Get Document success...")
	}
	
	// --------------------------------------------------------------
	// Check returned struct from Get equals original created obj
	// --------------------------------------------------------------	
	getDocumentObj, ok := getDocumentRequestResult.Data.(model.Document)

    if !ok {
        t.Fatalf("Expected Document, got %T", getDocumentRequestResult.Data)
    }

	compareDocument := cmp.Equal(createDocumentObj.ID, getDocumentObj.ID)
	
	if  compareDocument == false	{
		t.Error( "Created Document object is not equal to read object." )
	}
	
	// --------------------------------------------------------------
	// Check GetAll
	// --------------------------------------------------------------	
	getAllDocumentRequestResult := dao.GetAllDocument()

	if getAllDocumentRequestResult.Success == false {
			t.Error(getAllDocumentRequestResult.Msg)
	} else {
		fmt.Println("Check GetAll Document success...")
	}
	
	// --------------------------------------------------------------
	// Check GetAll returns an array with zero index equal 
	// to initially created object
	// --------------------------------------------------------------		
	var getAllDocumentObj []model.Document = getAllDocumentRequestResult.Data.([]model.Document)
		
	equalDocument := cmp.Equal(createDocumentObj.ID, getAllDocumentObj[len(getAllDocumentObj)-1].ID)
		
	if equalDocument == false {
		t.Error( "Created object is not equal to the last entry in Document[] returned by GetAll" )
    }
    
	// --------------------------------------------------------------
	// Check deletion for Document
	// --------------------------------------------------------------	
	deleteDocumentRequestResult := dao.DeleteDocument( createDocumentObj.ID )

	if deleteDocumentRequestResult.Success == false {
			t.Error(deleteDocumentRequestResult.Msg)
	} else {
		fmt.Println("Check Deletion Document success...")
	}


	// --------------------------------------------------------------
	// Check deletion causes Get to fail
	// --------------------------------------------------------------		
	getDocumentRequestResult = dao.GetDocument( createDocumentObj.ID )
	
	if getDocumentRequestResult.Success == true {
		t.Error(getDocumentRequestResult.Msg)
	} else {
		fmt.Println("Validate deletion success...")
	}	
	
}

