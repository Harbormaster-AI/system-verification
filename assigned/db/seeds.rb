# This file should contain all the record creation needed to seed the database with its default values.
# The data can then be loaded with the bin/rails db:seed command (or created alongside the database with db:setup).
#
# Examples:
#
#   movies = Movie.create([{ name: 'Star Wars' }, { name: 'Lord of the Rings' }])
#   Character.create(name: 'Luke', movie: movies.first)


5.times do |i|
  Insurer.create( name:"test string for name", 
legal_name:"test string for legalName", 
domicile_country:"test string for domicileCountry", 
naic_number:"test string for naicNumber", 
website:"test string for website"
  )
  InsuranceProduct.create( name:"test string for name", 
product_code:"test string for productCode", 
line_of_business:0
  )
  CoverageDefinition.create( name:"test string for name", 
default_limit:"test value", 
default_deductible:"test value", 
as_mandatory:true, 
coverage_type:0
  )
  Distributor.create( name:"test string for name", 
license_number:"test string for licenseNumber", 
region:"test string for region", 
distributor_type:0
  )
  Agent.create( first_name:"test string for firstName", 
last_name:"test string for lastName", 
license_id:"test string for licenseId", 
status:0
  )
  Customer.create( first_name:"test string for firstName", 
last_name:"test string for lastName", 
organization_name:"test string for organizationName", 
tax_id:"test string for taxId", 
date_of_birth:1.week.ago, 
primary_address:"test value", 
customer_type:0
  )
  Application.create( application_number:"test string for applicationNumber", 
submission_date:1.week.ago, 
status:0
  )
  Quote.create( quote_number:"test string for quoteNumber", 
total_premium:"test value", 
rating_date:1.week.ago, 
as_bound:true
  )
  UnderwritingDecision.create( notes:"test string for notes", 
decision_date:1.week.ago, 
decision:0
  )
  Underwriter.create( first_name:"test string for firstName", 
last_name:"test string for lastName", 
employee_id:"test string for employeeId", 
authority_limit:"test value"
  )
  Policy.create( policy_number:"test value", 
effective_period:1.week.ago, 
total_premium:"test value", 
status:0, 
payment_plan:0
  )
  Endorsement.create( endorsement_number:"test string for endorsementNumber", 
effective_date:1.week.ago, 
description:"test string for description"
  )
  PolicyCoverage.create( limit:"test value", 
deductible:"test value", 
premium:"test value", 
coverage_type:0
  )
  InsuredObject.create( description:"test string for description", 
serial_or_id:"test string for serialOrId", 
primary_address:"test value", 
object_type:0
  )
  Beneficiary.create( name:"test string for name", 
share:"test value", 
relationship:0
  )
  BillingAccount.create( account_number:"test string for accountNumber", 
balance:"test value", 
status:0
  )
  Invoice.create( invoice_number:"test string for invoiceNumber", 
due_date:1.week.ago, 
total_due:"test value", 
status:0
  )
  Payment.create( payment_reference:"test string for paymentReference", 
amount:"test value", 
payment_date:1.week.ago, 
method:0, 
status:0
  )
  Claim.create( claim_number:"test value", 
notice_date:1.week.ago, 
loss_date:1.week.ago, 
reported_by:"test string for reportedBy", 
status:0, 
loss_cause:0
  )
  Incident.create( location:"test value", 
description:"test string for description", 
incident_type:0
  )
  Exposure.create( exposure_type:0, 
status:0
  )
  Adjuster.create( first_name:"test string for firstName", 
last_name:"test string for lastName", 
license_number:"test string for licenseNumber", 
adjuster_type:0
  )
  ClaimReserve.create( amount:"test value", 
set_date:1.week.ago, 
reserve_type:0, 
status:0
  )
  ClaimPayment.create( payment_number:"test string for paymentNumber", 
amount:"test value", 
payment_date:1.week.ago, 
payee_type:0, 
method:0, 
status:0
  )
  ServiceProvisioner.create( name:"test string for name", 
tax_id:"test string for taxId", 
provider_type:0, 
network_status:0
  )
  ReinsuranceAgreement.create( agreement_number:"test string for agreementNumber", 
effective_period:1.week.ago, 
retention:"test value", 
limit:"test value", 
cession_percentage:"test value", 
reinsurance_type:0, 
treaty_type:0
  )
  SubrogationRecovery.create( recovery_reference:"test string for recoveryReference", 
amount:"test value", 
recovery_date:1.week.ago, 
status:0
  )
  ThirdParty.create( name:"test string for name", 
tax_id:"test string for taxId", 
address:"test value", 
party_type:0
  )
  Document.create( file_name:"test string for fileName", 
uploaded_date:1.week.ago, 
document_type:0
  )
end
