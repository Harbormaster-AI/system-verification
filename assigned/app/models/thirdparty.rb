class ThirdParty < ApplicationRecord
  enum PARTY_TYPE: [:Individual, :Company, :GovernmentAgency]


  composed_of :address,
    class_name: "Address",
    mapping: [
      %w[address_street street], 
      %w[address_city city], 
      %w[address_state state], 
      %w[address_postal_code postal_code], 
      %w[address_country country]
    ]

  has_many :Subrogations, class_name: 'SubrogationRecovery'

end

