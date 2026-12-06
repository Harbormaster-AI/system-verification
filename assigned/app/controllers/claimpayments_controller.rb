class ClaimPaymentsController < ApplicationController
  def index
    @claim_payments = ClaimPayment.all
  end
 
  def find
    @claim_payment = ClaimPayment.find(params[:id])
  end
 
  def new
    @claim_payment = ClaimPayment.new
  end
 
  def edit
    @claim_payment = ClaimPayment.find(params[:id])
  end
 
  def create
    @claim_payment = ClaimPayment.new(claim_payment_params)
 
    if @claim_payment.save
      redirect_to claim_payments_path
    else
      render 'new'
    end
  end
 
  def update
    @claim_payment = ClaimPayment.find(params[:id])
 
    if @claim_payment.update(claim_payment_params)
      redirect_to claim_payments_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @claim_payment = ClaimPayment.find(params[:id])
    @claim_payment.destroy
    redirect_to claim_payments_path
  end

 
  private
    def claim_payment_params
      params.require(:claim_payment).permit(
        :payment_number,
        :amount,
        :payment_date,
        :payee_type,
        :method,
        :status
      )

  end
end