class Policy < ApplicationRecord
  enum STATUS: [:Quoted, :Active, :Lapsed, :Cancelled, :Expired, :PendingCancel, :PendingReinstatement]
  enum PAYMENT_PLAN: [:Annual, :SemiAnnual, :Quarterly, :Monthly, :PayInFull]


  composed_of :policy_number,
    class_name: "PolicyNumber",
    mapping: [
      %w[policy_number_value value]
    ]

  composed_of :date_range,
    class_name: "DateRange",
    mapping: [
      %w[date_range_start_date start_date], 
      %w[date_range_end_date end_date]
    ]

  composed_of :money,
    class_name: "Money",
    mapping: [
      %w[money_amount amount], 
      %w[money_currency currency]
    ]

  has_many :Insurer, class_name: 'Insurer'
  has_many :Customer, class_name: 'Customer'
  has_many :Product, class_name: 'InsuranceProduct'
  has_many :Agent, class_name: 'Agent'
  has_many :Coverages, class_name: 'PolicyCoverage'
  has_many :InsuredObjects, class_name: 'InsuredObject'
  has_many :Endorsements, class_name: 'Endorsement'
  has_many :BillingAccount, class_name: 'BillingAccount'
  has_many :Beneficiaries, class_name: 'Beneficiary'
  has_many :Claims, class_name: 'Claim'
  has_many :ReinsuranceAgreements, class_name: 'ReinsuranceAgreement'

end

