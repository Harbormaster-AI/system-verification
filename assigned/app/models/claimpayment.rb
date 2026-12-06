class ClaimPayment < ApplicationRecord
  enum PAYEE_TYPE: [:Claimant, :Beneficiary, :ServiceProvisioner, :Lienholder, :Attorney]
  enum METHOD: [:ACH, :CreditCard, :DebitCard, :Check, :Cash, :Wire]
  enum STATUS: [:Pending, :Settled, :Failed, :Refunded, :Reversed]


  composed_of :money,
    class_name: "Money",
    mapping: [
      %w[money_amount amount], 
      %w[money_currency currency]
    ]

  has_many :Claim, class_name: 'Claim'
  has_many :Exposure, class_name: 'Exposure'
  has_many :Beneficiary, class_name: 'Beneficiary'
  has_many :ServiceProvisioner, class_name: 'ServiceProvisioner'
  has_many :Customer, class_name: 'Customer'

end

