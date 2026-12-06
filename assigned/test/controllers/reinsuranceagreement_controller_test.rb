require "test_helper"

class ReinsuranceAgreementControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @reinsurance_agreement = reinsurance_agreements(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create reinsurance_agreement" do
    assert_difference("ReinsuranceAgreement.count") do
      post reinsurance_agreements_url, params: { reinsurance_agreement: {
        agreement_number:"test string for agreementNumber", 
effective_period:1.week.ago, 
retention:"test value", 
limit:"test value", 
cession_percentage:"test value", 
reinsurance_type:ReinsuranceAgreement.ReinsuranceTypes[0], 
treaty_type:ReinsuranceAgreement.TreatyTypes[0]
 } }
    end

    assert_redirected_to reinsurance_agreements_url
  end

 
  
  test "should destroy reinsurance_agreement" do
    assert_difference("ReinsuranceAgreement.count", -1) do
      delete reinsurance_agreement_url(@reinsurance_agreement)
    end

    assert_redirected_to reinsurance_agreements_url
  end
  
end


