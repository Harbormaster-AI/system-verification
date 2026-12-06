require "test_helper"

class PolicyCoverageControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @policy_coverage = policy_coverages(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create policy_coverage" do
    assert_difference("PolicyCoverage.count") do
      post policy_coverages_url, params: { policy_coverage: {
        limit:"test value", 
deductible:"test value", 
premium:"test value", 
coverage_type:PolicyCoverage.CoverageTypes[0]
 } }
    end

    assert_redirected_to policy_coverages_url
  end

 
  
  test "should destroy policy_coverage" do
    assert_difference("PolicyCoverage.count", -1) do
      delete policy_coverage_url(@policy_coverage)
    end

    assert_redirected_to policy_coverages_url
  end
  
end


