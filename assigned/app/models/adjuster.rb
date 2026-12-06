class Adjuster < ApplicationRecord
  enum ADJUSTER_TYPE: [:Staff, :Independent, :Public]


  has_many :Claims, class_name: 'Claim'
  has_many :ServiceProviders, class_name: 'ServiceProvisioner'

end

