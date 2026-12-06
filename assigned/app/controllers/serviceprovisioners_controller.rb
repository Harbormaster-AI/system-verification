class ServiceProvisionersController < ApplicationController
  def index
    @service_provisioners = ServiceProvisioner.all
  end
 
  def find
    @service_provisioner = ServiceProvisioner.find(params[:id])
  end
 
  def new
    @service_provisioner = ServiceProvisioner.new
  end
 
  def edit
    @service_provisioner = ServiceProvisioner.find(params[:id])
  end
 
  def create
    @service_provisioner = ServiceProvisioner.new(service_provisioner_params)
 
    if @service_provisioner.save
      redirect_to service_provisioners_path
    else
      render 'new'
    end
  end
 
  def update
    @service_provisioner = ServiceProvisioner.find(params[:id])
 
    if @service_provisioner.update(service_provisioner_params)
      redirect_to service_provisioners_path
    else
      render 'edit'
    end
  end
 
  def destroy
    @service_provisioner = ServiceProvisioner.find(params[:id])
    @service_provisioner.destroy
    redirect_to service_provisioners_path
  end

 
  private
    def service_provisioner_params
      params.require(:service_provisioner).permit(
        :name,
        :tax_id,
        :provider_type,
        :network_status
      )

  end
end