class UnderwritingDecision < ApplicationRecord
  enum DECISION: [:Approve, :ConditionalApprove, :Refer, :Decline]


  has_many :Quote, class_name: 'Quote'
  has_many :Underwriter, class_name: 'Underwriter'

end

