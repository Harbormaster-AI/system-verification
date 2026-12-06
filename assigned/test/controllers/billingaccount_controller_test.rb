require "test_helper"

class BillingAccountControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @billing_account = billing_accounts(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create billing_account" do
    assert_difference("BillingAccount.count") do
      post billing_accounts_url, params: { billing_account: {
        account_number:"test string for accountNumber", 
balance:"test value", 
status:BillingAccount.Statuss[0]
 } }
    end

    assert_redirected_to billing_accounts_url
  end

 
  
  test "should destroy billing_account" do
    assert_difference("BillingAccount.count", -1) do
      delete billing_account_url(@billing_account)
    end

    assert_redirected_to billing_accounts_url
  end
  
end


