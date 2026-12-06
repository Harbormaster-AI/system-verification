class InsuranceProductsController < ApplicationController
  def index
    @insurance_products = InsuranceProduct.all
  end
 
  def find
    @insurance_product = InsuranceProduct.find(params[:id])
  end
 
  def new
    @insurance_product = InsuranceProduct.new
  end
 
  def edit
    @insurance_product = InsuranceProduct.find(params[:id])
  end
 
  def create
    @insurance_product = InsuranceProduct.new(insurance_product_params)
 
    if @insurance_product.save
      redirect_to insurance_products_path
    else
      render 'new'
    end
  end
 
  def update
    @insurance_product = InsuranceProduct.find(params[:id])
 
    if @insurance_product.update(insurance_product_params)
      redirect_to insurance_products_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @insurance_product = InsuranceProduct.find(params[:id])
    @insurance_product.destroy
    redirect_to insurance_products_path
  end

 
  private
    def insurance_product_params
      params.require(:insurance_product).permit(
        :name,
        :product_code,
        :line_of_business
      )

  end
end