class ReinsuranceAgreement < ApplicationRecord
  enum REINSURANCE_TYPE: [:Treaty, :Facultative]
  enum TREATY_TYPE: [:QuotaShare, :Surplus, :ExcessOfLoss, :StopLoss]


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

  composed_of :money,
    class_name: "Money",
    mapping: [
      %w[money_amount amount], 
      %w[money_currency currency]
    ]

  composed_of :percentage,
    class_name: "Percentage",
    mapping: [
      %w[percentage_value value]
    ]

  has_many :Insurer, class_name: 'Insurer'
  has_many :Policies, class_name: 'Policy'

end

