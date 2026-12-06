class ClaimReserve < ApplicationRecord
  enum RESERVE_TYPE: [:Indemnity, :Expense, :Legal, :Medical]
  enum STATUS: [:Open, :Released, :Increased, :Decreased, :Closed]


  composed_of :money,
    class_name: "Money",
    mapping: [
      %w[money_amount amount], 
      %w[money_currency currency]
    ]

  has_many :Claim, class_name: 'Claim'
  has_many :Exposure, class_name: 'Exposure'

end

