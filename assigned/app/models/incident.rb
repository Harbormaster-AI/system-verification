class Incident < ApplicationRecord
  enum INCIDENT_TYPE: [:AutoAccident, :Fire, :Theft, :Windstorm, :Flood, :Hail, :Earthquake, :Vandalism, :Injury, :Death]


  composed_of :address,
    class_name: "Address",
    mapping: [
      %w[address_street street], 
      %w[address_city city], 
      %w[address_state state], 
      %w[address_postal_code postal_code], 
      %w[address_country country]
    ]

  has_many :Claim, class_name: 'Claim'
  has_many :InsuredObjects, class_name: 'InsuredObject'

end

