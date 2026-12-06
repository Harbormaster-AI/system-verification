require "test_helper"

class UnderwritingDecisionControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @underwriting_decision = underwriting_decisions(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create underwriting_decision" do
    assert_difference("UnderwritingDecision.count") do
      post underwriting_decisions_url, params: { underwriting_decision: {
        notes:"test string for notes", 
decision_date:1.week.ago, 
decision:UnderwritingDecision.Decisions[0]
 } }
    end

    assert_redirected_to underwriting_decisions_url
  end

 
  
  test "should destroy underwriting_decision" do
    assert_difference("UnderwritingDecision.count", -1) do
      delete underwriting_decision_url(@underwriting_decision)
    end

    assert_redirected_to underwriting_decisions_url
  end
  
end


