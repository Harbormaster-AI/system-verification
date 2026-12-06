class ServiceProvisioner < ApplicationRecord
  enum PROVIDER_TYPE: [:RepairShop, :Towing, :MedicalProvider, :Attorney, :ForensicEngineer, :RentalCar]
  enum NETWORK_STATUS: [:InNetwork, :OutOfNetwork]


  has_many :Claims, class_name: 'Claim'

end

