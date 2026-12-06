require "test_helper"

class InsuranceProductControllerTest < ActionDispatch::IntegrationTest
  # called before every single test
  setup do
    @insurance_product = insurance_products(:one)
  end

  # called after every single test
  teardown do
    # when controller is using cache it may be a good idea to reset it afterwards
    Rails.cache.clear
  end

  test "should create insurance_product" do
    assert_difference("InsuranceProduct.count") do
      post insurance_products_url, params: { insurance_product: {
        name:"test string for name", 
product_code:"test string for productCode", 
line_of_business:InsuranceProduct.LineOfBusinesss[0]
 } }
    end

    assert_redirected_to insurance_products_url
  end

 
  
  test "should destroy insurance_product" do
    assert_difference("InsuranceProduct.count", -1) do
      delete insurance_product_url(@insurance_product)
    end

    assert_redirected_to insurance_products_url
  end
  
end


