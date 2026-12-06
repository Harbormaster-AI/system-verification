require "test_helper"

class ClaimPaymentControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @claim_payment = claim_payments(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create claim_payment" do
    assert_difference("ClaimPayment.count") do
      post claim_payments_url, params: { claim_payment: {
        payment_number:"test string for paymentNumber", 
amount:"test value", 
payment_date:1.week.ago, 
payee_type:ClaimPayment.PayeeTypes[0], 
method:ClaimPayment.Methods[0], 
status:ClaimPayment.Statuss[0]
 } }
    end

    assert_redirected_to claim_payments_url
  end

 
  
  test "should destroy claim_payment" do
    assert_difference("ClaimPayment.count", -1) do
      delete claim_payment_url(@claim_payment)
    end

    assert_redirected_to claim_payments_url
  end
  
end


