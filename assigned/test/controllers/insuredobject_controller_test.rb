require "test_helper"

class InsuredObjectControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @insured_object = insured_objects(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create insured_object" do
    assert_difference("InsuredObject.count") do
      post insured_objects_url, params: { insured_object: {
        description:"test string for description", 
serial_or_id:"test string for serialOrId", 
primary_address:"test value", 
object_type:InsuredObject.ObjectTypes[0]
 } }
    end

    assert_redirected_to insured_objects_url
  end

 
  
  test "should destroy insured_object" do
    assert_difference("InsuredObject.count", -1) do
      delete insured_object_url(@insured_object)
    end

    assert_redirected_to insured_objects_url
  end
  
end


