class ThirdPartysController < ApplicationController
  def index
    @third_partys = ThirdParty.all
  end
 
  def find
    @third_party = ThirdParty.find(params[:id])
  end
 
  def new
    @third_party = ThirdParty.new
  end
 
  def edit
    @third_party = ThirdParty.find(params[:id])
  end
 
  def create
    @third_party = ThirdParty.new(third_party_params)
 
    if @third_party.save
      redirect_to third_partys_path
    else
      render 'new'
    end
  end
 
  def update
    @third_party = ThirdParty.find(params[:id])
 
    if @third_party.update(third_party_params)
      redirect_to third_partys_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @third_party = ThirdParty.find(params[:id])
    @third_party.destroy
    redirect_to third_partys_path
  end

 
  private
    def third_party_params
      params.require(:third_party).permit(
        :name,
        :tax_id,
        :address,
        :party_type
      )

  end
end