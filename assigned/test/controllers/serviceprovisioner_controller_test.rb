require "test_helper"

class ServiceProvisionerControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @service_provisioner = service_provisioners(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create service_provisioner" do
    assert_difference("ServiceProvisioner.count") do
      post service_provisioners_url, params: { service_provisioner: {
        name:"test string for name", 
tax_id:"test string for taxId", 
provider_type:ServiceProvisioner.ProviderTypes[0], 
network_status:ServiceProvisioner.NetworkStatuss[0]
 } }
    end

    assert_redirected_to service_provisioners_url
  end

 
  
  test "should destroy service_provisioner" do
    assert_difference("ServiceProvisioner.count", -1) do
      delete service_provisioner_url(@service_provisioner)
    end

    assert_redirected_to service_provisioners_url
  end
  
end


