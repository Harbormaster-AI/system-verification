class SubrogationRecoverysController < ApplicationController
  def index
    @subrogation_recoverys = SubrogationRecovery.all
  end
 
  def find
    @subrogation_recovery = SubrogationRecovery.find(params[:id])
  end
 
  def new
    @subrogation_recovery = SubrogationRecovery.new
  end
 
  def edit
    @subrogation_recovery = SubrogationRecovery.find(params[:id])
  end
 
  def create
    @subrogation_recovery = SubrogationRecovery.new(subrogation_recovery_params)
 
    if @subrogation_recovery.save
      redirect_to subrogation_recoverys_path
    else
      render 'new'
    end
  end
 
  def update
    @subrogation_recovery = SubrogationRecovery.find(params[:id])
 
    if @subrogation_recovery.update(subrogation_recovery_params)
      redirect_to subrogation_recoverys_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @subrogation_recovery = SubrogationRecovery.find(params[:id])
    @subrogation_recovery.destroy
    redirect_to subrogation_recoverys_path
  end

 
  private
    def subrogation_recovery_params
      params.require(:subrogation_recovery).permit(
        :recovery_reference,
        :amount,
        :recovery_date,
        :status
      )

  end
end