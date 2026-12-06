class UnderwritingDecisionsController < ApplicationController
  def index
    @underwriting_decisions = UnderwritingDecision.all
  end
 
  def find
    @underwriting_decision = UnderwritingDecision.find(params[:id])
  end
 
  def new
    @underwriting_decision = UnderwritingDecision.new
  end
 
  def edit
    @underwriting_decision = UnderwritingDecision.find(params[:id])
  end
 
  def create
    @underwriting_decision = UnderwritingDecision.new(underwriting_decision_params)
 
    if @underwriting_decision.save
      redirect_to underwriting_decisions_path
    else
      render 'new'
    end
  end
 
  def update
    @underwriting_decision = UnderwritingDecision.find(params[:id])
 
    if @underwriting_decision.update(underwriting_decision_params)
      redirect_to underwriting_decisions_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @underwriting_decision = UnderwritingDecision.find(params[:id])
    @underwriting_decision.destroy
    redirect_to underwriting_decisions_path
  end

 
  private
    def underwriting_decision_params
      params.require(:underwriting_decision).permit(
        :notes,
        :decision_date,
        :decision
      )

  end
end