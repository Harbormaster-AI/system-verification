class PolicyCoveragesController < ApplicationController
  def index
    @policy_coverages = PolicyCoverage.all
  end
 
  def find
    @policy_coverage = PolicyCoverage.find(params[:id])
  end
 
  def new
    @policy_coverage = PolicyCoverage.new
  end
 
  def edit
    @policy_coverage = PolicyCoverage.find(params[:id])
  end
 
  def create
    @policy_coverage = PolicyCoverage.new(policy_coverage_params)
 
    if @policy_coverage.save
      redirect_to policy_coverages_path
    else
      render 'new'
    end
  end
 
  def update
    @policy_coverage = PolicyCoverage.find(params[:id])
 
    if @policy_coverage.update(policy_coverage_params)
      redirect_to policy_coverages_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @policy_coverage = PolicyCoverage.find(params[:id])
    @policy_coverage.destroy
    redirect_to policy_coverages_path
  end

 
  private
    def policy_coverage_params
      params.require(:policy_coverage).permit(
        :limit,
        :deductible,
        :premium,
        :coverage_type
      )

  end
end