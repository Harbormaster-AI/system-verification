class InsuredObject < ApplicationRecord
  enum OBJECT_TYPE: [:Vehicle, :Property, :Person, :Equipment, :LiabilityExposure]


  composed_of :address,
    class_name: "Address",
    mapping: [
      %w[address_street street], 
      %w[address_city city], 
      %w[address_state state], 
      %w[address_postal_code postal_code], 
      %w[address_country country]
    ]

  has_many :Policy, class_name: 'Policy'
  has_many :Coverages, class_name: 'PolicyCoverage'

end

