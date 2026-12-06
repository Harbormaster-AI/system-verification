class Exposure < ApplicationRecord
  enum EXPOSURE_TYPE: [:BodilyInjury, :PropertyDamage, :Medical, :UninsuredMotorist, :PersonalInjuryProtection, :DwellingDamage, :ContentsDamage, :BusinessIncome]
  enum STATUS: [:Open, :Closed, :Pending, :Reserved]


  has_many :Claim, class_name: 'Claim'
  has_many :PolicyCoverage, class_name: 'PolicyCoverage'
  has_many :InsuredObject, class_name: 'InsuredObject'
  has_many :Reserves, class_name: 'ClaimReserve'
  has_many :Payments, class_name: 'ClaimPayment'

end

