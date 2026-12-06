class ClaimReservesController < ApplicationController
  def index
    @claim_reserves = ClaimReserve.all
  end
 
  def find
    @claim_reserve = ClaimReserve.find(params[:id])
  end
 
  def new
    @claim_reserve = ClaimReserve.new
  end
 
  def edit
    @claim_reserve = ClaimReserve.find(params[:id])
  end
 
  def create
    @claim_reserve = ClaimReserve.new(claim_reserve_params)
 
    if @claim_reserve.save
      redirect_to claim_reserves_path
    else
      render 'new'
    end
  end
 
  def update
    @claim_reserve = ClaimReserve.find(params[:id])
 
    if @claim_reserve.update(claim_reserve_params)
      redirect_to claim_reserves_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @claim_reserve = ClaimReserve.find(params[:id])
    @claim_reserve.destroy
    redirect_to claim_reserves_path
  end

 
  private
    def claim_reserve_params
      params.require(:claim_reserve).permit(
        :amount,
        :set_date,
        :reserve_type,
        :status
      )

  end
end