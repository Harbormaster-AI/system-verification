class InsuredObjectsController < ApplicationController
  def index
    @insured_objects = InsuredObject.all
  end
 
  def find
    @insured_object = InsuredObject.find(params[:id])
  end
 
  def new
    @insured_object = InsuredObject.new
  end
 
  def edit
    @insured_object = InsuredObject.find(params[:id])
  end
 
  def create
    @insured_object = InsuredObject.new(insured_object_params)
 
    if @insured_object.save
      redirect_to insured_objects_path
    else
      render 'new'
    end
  end
 
  def update
    @insured_object = InsuredObject.find(params[:id])
 
    if @insured_object.update(insured_object_params)
      redirect_to insured_objects_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @insured_object = InsuredObject.find(params[:id])
    @insured_object.destroy
    redirect_to insured_objects_path
  end

 
  private
    def insured_object_params
      params.require(:insured_object).permit(
        :description,
        :serial_or_id,
        :primary_address,
        :object_type
      )

  end
end