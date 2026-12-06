require "test_helper"

class ClaimReserveControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @claim_reserve = claim_reserves(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create claim_reserve" do
    assert_difference("ClaimReserve.count") do
      post claim_reserves_url, params: { claim_reserve: {
        amount:"test value", 
set_date:1.week.ago, 
reserve_type:ClaimReserve.ReserveTypes[0], 
status:ClaimReserve.Statuss[0]
 } }
    end

    assert_redirected_to claim_reserves_url
  end

 
  
  test "should destroy claim_reserve" do
    assert_difference("ClaimReserve.count", -1) do
      delete claim_reserve_url(@claim_reserve)
    end

    assert_redirected_to claim_reserves_url
  end
  
end


