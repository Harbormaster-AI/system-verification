require "test_helper"

class SubrogationRecoveryControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @subrogation_recovery = subrogation_recoverys(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create subrogation_recovery" do
    assert_difference("SubrogationRecovery.count") do
      post subrogation_recoverys_url, params: { subrogation_recovery: {
        recovery_reference:"test string for recoveryReference", 
amount:"test value", 
recovery_date:1.week.ago, 
status:SubrogationRecovery.Statuss[0]
 } }
    end

    assert_redirected_to subrogation_recoverys_url
  end

 
  
  test "should destroy subrogation_recovery" do
    assert_difference("SubrogationRecovery.count", -1) do
      delete subrogation_recovery_url(@subrogation_recovery)
    end

    assert_redirected_to subrogation_recoverys_url
  end
  
end


