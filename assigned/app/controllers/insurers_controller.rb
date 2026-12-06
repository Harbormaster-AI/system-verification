class InsurersController < ApplicationController
  def index
    @insurers = Insurer.all
  end
 
  def find
    @insurer = Insurer.find(params[:id])
  end
 
  def new
    @insurer = Insurer.new
  end
 
  def edit
    @insurer = Insurer.find(params[:id])
  end
 
  def create
    @insurer = Insurer.new(insurer_params)
 
    if @insurer.save
      redirect_to insurers_path
    else
      render 'new'
    end
  end
 
  def update
    @insurer = Insurer.find(params[:id])
 
    if @insurer.update(insurer_params)
      redirect_to insurers_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @insurer = Insurer.find(params[:id])
    @insurer.destroy
    redirect_to insurers_path
  end

 
  private
    def insurer_params
      params.require(:insurer).permit(
        :name,
        :legal_name,
        :domicile_country,
        :naic_number,
        :website
      )

  end
end