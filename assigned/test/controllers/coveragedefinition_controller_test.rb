require "test_helper"

class CoverageDefinitionControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @coverage_definition = coverage_definitions(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create coverage_definition" do
    assert_difference("CoverageDefinition.count") do
      post coverage_definitions_url, params: { coverage_definition: {
        name:"test string for name", 
default_limit:"test value", 
default_deductible:"test value", 
as_mandatory:true, 
coverage_type:CoverageDefinition.CoverageTypes[0]
 } }
    end

    assert_redirected_to coverage_definitions_url
  end

 
  
  test "should destroy coverage_definition" do
    assert_difference("CoverageDefinition.count", -1) do
      delete coverage_definition_url(@coverage_definition)
    end

    assert_redirected_to coverage_definitions_url
  end
  
end


