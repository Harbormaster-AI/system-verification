require "test_helper"

class ThirdPartyControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @third_party = third_partys(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create third_party" do
    assert_difference("ThirdParty.count") do
      post third_partys_url, params: { third_party: {
        name:"test string for name", 
tax_id:"test string for taxId", 
address:"test value", 
party_type:ThirdParty.PartyTypes[0]
 } }
    end

    assert_redirected_to third_partys_url
  end

 
  
  test "should destroy third_party" do
    assert_difference("ThirdParty.count", -1) do
      delete third_party_url(@third_party)
    end

    assert_redirected_to third_partys_url
  end
  
end


