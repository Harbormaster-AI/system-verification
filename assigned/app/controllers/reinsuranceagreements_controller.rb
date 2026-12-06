class ReinsuranceAgreementsController < ApplicationController
  def index
    @reinsurance_agreements = ReinsuranceAgreement.all
  end
 
  def find
    @reinsurance_agreement = ReinsuranceAgreement.find(params[:id])
  end
 
  def new
    @reinsurance_agreement = ReinsuranceAgreement.new
  end
 
  def edit
    @reinsurance_agreement = ReinsuranceAgreement.find(params[:id])
  end
 
  def create
    @reinsurance_agreement = ReinsuranceAgreement.new(reinsurance_agreement_params)
 
    if @reinsurance_agreement.save
      redirect_to reinsurance_agreements_path
    else
      render 'new'
    end
  end
 
  def update
    @reinsurance_agreement = ReinsuranceAgreement.find(params[:id])
 
    if @reinsurance_agreement.update(reinsurance_agreement_params)
      redirect_to reinsurance_agreements_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @reinsurance_agreement = ReinsuranceAgreement.find(params[:id])
    @reinsurance_agreement.destroy
    redirect_to reinsurance_agreements_path
  end

 
  private
    def reinsurance_agreement_params
      params.require(:reinsurance_agreement).permit(
        :agreement_number,
        :effective_period,
        :retention,
        :limit,
        :cession_percentage,
        :reinsurance_type,
        :treaty_type
      )

  end
end