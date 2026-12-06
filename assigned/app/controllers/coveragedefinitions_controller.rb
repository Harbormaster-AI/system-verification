class CoverageDefinitionsController < ApplicationController
  def index
    @coverage_definitions = CoverageDefinition.all
  end
 
  def find
    @coverage_definition = CoverageDefinition.find(params[:id])
  end
 
  def new
    @coverage_definition = CoverageDefinition.new
  end
 
  def edit
    @coverage_definition = CoverageDefinition.find(params[:id])
  end
 
  def create
    @coverage_definition = CoverageDefinition.new(coverage_definition_params)
 
    if @coverage_definition.save
      redirect_to coverage_definitions_path
    else
      render 'new'
    end
  end
 
  def update
    @coverage_definition = CoverageDefinition.find(params[:id])
 
    if @coverage_definition.update(coverage_definition_params)
      redirect_to coverage_definitions_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @coverage_definition = CoverageDefinition.find(params[:id])
    @coverage_definition.destroy
    redirect_to coverage_definitions_path
  end

 
  private
    def coverage_definition_params
      params.require(:coverage_definition).permit(
        :name,
        :default_limit,
        :default_deductible,
        :as_mandatory,
        :coverage_type
      )

  end
end