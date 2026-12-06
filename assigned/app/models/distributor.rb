class Distributor < ApplicationRecord
  enum DISTRIBUTOR_TYPE: [:Agency, :Broker, :Direct, :Bancassurance, :AffinityPartner, :OnlineAggregator]


  has_many :Insurers, class_name: 'Insurer'
  has_many :Agents, class_name: 'Agent'
  has_many :Policies, class_name: 'Policy'

end

