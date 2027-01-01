export interface ModelDefinition { name: string; route: string; fields: {name: string; label: string; writable: boolean}[]; }
export const models: ModelDefinition[] = [
  { name: 'Bank', route: 'bank', fields: [
{name: 'name', label: 'Name', writable: true}, {name: 'legalName', label: 'Legal Name', writable: true}, {name: 'swiftBic', label: 'Swift Bic', writable: true}, {name: 'headquartersCountry', label: 'Headquarters Country', writable: true}, {name: 'website', label: 'Website', writable: true}  ] },
  { name: 'Branch', route: 'branch', fields: [
{name: 'name', label: 'Name', writable: true}, {name: 'branchCode', label: 'Branch Code', writable: true}, {name: 'address', label: 'Address', writable: true}, {name: 'phone', label: 'Phone', writable: true}, {name: 'openingHours', label: 'Opening Hours', writable: true}  ] },
  { name: 'ATM', route: 'aTM', fields: [
{name: 'terminalId', label: 'Terminal Id', writable: true}, {name: 'location', label: 'Location', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'Customer', route: 'customer', fields: [
{name: 'firstName', label: 'First Name', writable: true}, {name: 'lastName', label: 'Last Name', writable: true}, {name: 'legalName', label: 'Legal Name', writable: true}, {name: 'customerType', label: 'Customer Type', writable: true}, {name: 'dateOfBirth', label: 'Date Of Birth', writable: true}, {name: 'taxId', label: 'Tax Id', writable: true}, {name: 'email', label: 'Email', writable: true}, {name: 'phone', label: 'Phone', writable: true}, {name: 'address', label: 'Address', writable: true}, {name: 'riskRating', label: 'Risk Rating', writable: true}, {name: 'kycStatus', label: 'Kyc Status', writable: true}  ] },
  { name: 'KycProfile', route: 'kycProfile', fields: [
{name: 'profileId', label: 'Profile Id', writable: true}, {name: 'status', label: 'Status', writable: true}, {name: 'lastReviewedOn', label: 'Last Reviewed On', writable: true}  ] },
  { name: 'IdentityDocument', route: 'identityDocument', fields: [
{name: 'documentType', label: 'Document Type', writable: true}, {name: 'documentNumber', label: 'Document Number', writable: true}, {name: 'issuingCountry', label: 'Issuing Country', writable: true}, {name: 'expirationDate', label: 'Expiration Date', writable: true}  ] },
  { name: 'RiskAssessment', route: 'riskAssessment', fields: [
{name: 'score', label: 'Score', writable: true}, {name: 'rating', label: 'Rating', writable: true}, {name: 'assessedOn', label: 'Assessed On', writable: true}  ] },
  { name: 'ScreeningResult', route: 'screeningResult', fields: [
{name: 'screeningDate', label: 'Screening Date', writable: true}, {name: 'outcome', label: 'Outcome', writable: true}, {name: 'provider', label: 'Provider', writable: true}  ] },
  { name: 'BankingProduct', route: 'bankingProduct', fields: [
{name: 'productCode', label: 'Product Code', writable: true}, {name: 'name', label: 'Name', writable: true}, {name: 'productCategory', label: 'Product Category', writable: true}, {name: 'description', label: 'Description', writable: true}  ] },
  { name: 'Account', route: 'account', fields: [
{name: 'accountNumber', label: 'Account Number', writable: true}, {name: 'iban', label: 'Iban', writable: true}, {name: 'accountName', label: 'Account Name', writable: true}, {name: 'accountType', label: 'Account Type', writable: true}, {name: 'ownershipType', label: 'Ownership Type', writable: true}, {name: 'currency', label: 'Currency', writable: true}, {name: 'status', label: 'Status', writable: true}, {name: 'openedOn', label: 'Opened On', writable: true}, {name: 'closedOn', label: 'Closed On', writable: true}  ] },
  { name: 'AccountStatement', route: 'accountStatement', fields: [
{name: 'statementNumber', label: 'Statement Number', writable: true}, {name: 'periodStart', label: 'Period Start', writable: true}, {name: 'periodEnd', label: 'Period End', writable: true}, {name: 'openingBalance', label: 'Opening Balance', writable: true}, {name: 'closingBalance', label: 'Closing Balance', writable: true}, {name: 'deliveryMethod', label: 'Delivery Method', writable: true}  ] },
  { name: 'Transaction', route: 'transaction', fields: [
{name: 'bookingDate', label: 'Booking Date', writable: true}, {name: 'valueDate', label: 'Value Date', writable: true}, {name: 'amount', label: 'Amount', writable: true}, {name: 'direction', label: 'Direction', writable: true}, {name: 'transactionType', label: 'Transaction Type', writable: true}, {name: 'status', label: 'Status', writable: true}, {name: 'description', label: 'Description', writable: true}, {name: 'channel', label: 'Channel', writable: true}  ] },
  { name: 'ExternalAccount', route: 'externalAccount', fields: [
{name: 'name', label: 'Name', writable: true}, {name: 'iban', label: 'Iban', writable: true}, {name: 'accountNumber', label: 'Account Number', writable: true}, {name: 'bic', label: 'Bic', writable: true}, {name: 'bankName', label: 'Bank Name', writable: true}, {name: 'country', label: 'Country', writable: true}  ] },
  { name: 'FundsTransfer', route: 'fundsTransfer', fields: [
{name: 'transferReference', label: 'Transfer Reference', writable: true}, {name: 'amount', label: 'Amount', writable: true}, {name: 'requestedDate', label: 'Requested Date', writable: true}, {name: 'executionDate', label: 'Execution Date', writable: true}, {name: 'method', label: 'Method', writable: true}, {name: 'status', label: 'Status', writable: true}, {name: 'purpose', label: 'Purpose', writable: true}, {name: 'feeAmount', label: 'Fee Amount', writable: true}  ] },
  { name: 'StandingInstruction', route: 'standingInstruction', fields: [
{name: 'instructionId', label: 'Instruction Id', writable: true}, {name: 'amount', label: 'Amount', writable: true}, {name: 'frequency', label: 'Frequency', writable: true}, {name: 'nextExecutionDate', label: 'Next Execution Date', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'PaymentCard', route: 'paymentCard', fields: [
{name: 'cardNumber', label: 'Card Number', writable: true}, {name: 'cardType', label: 'Card Type', writable: true}, {name: 'cardStatus', label: 'Card Status', writable: true}, {name: 'embossedName', label: 'Embossed Name', writable: true}, {name: 'expiryMonth', label: 'Expiry Month', writable: true}, {name: 'expiryYear', label: 'Expiry Year', writable: true}, {name: 'network', label: 'Network', writable: true}  ] },
  { name: 'LoanAccount', route: 'loanAccount', fields: [
{name: 'loanNumber', label: 'Loan Number', writable: true}, {name: 'loanType', label: 'Loan Type', writable: true}, {name: 'principalAmount', label: 'Principal Amount', writable: true}, {name: 'outstandingPrincipal', label: 'Outstanding Principal', writable: true}, {name: 'interestRate', label: 'Interest Rate', writable: true}, {name: 'rateType', label: 'Rate Type', writable: true}, {name: 'compounding', label: 'Compounding', writable: true}, {name: 'status', label: 'Status', writable: true}, {name: 'originationDate', label: 'Origination Date', writable: true}, {name: 'maturityDate', label: 'Maturity Date', writable: true}, {name: 'paymentDayOfMonth', label: 'Payment Day Of Month', writable: true}, {name: 'currency', label: 'Currency', writable: true}  ] },
  { name: 'RepaymentSchedule', route: 'repaymentSchedule', fields: [
{name: 'installmentNumber', label: 'Installment Number', writable: true}, {name: 'dueDate', label: 'Due Date', writable: true}, {name: 'principalDue', label: 'Principal Due', writable: true}, {name: 'interestDue', label: 'Interest Due', writable: true}, {name: 'totalDue', label: 'Total Due', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'LoanPayment', route: 'loanPayment', fields: [
{name: 'paymentReference', label: 'Payment Reference', writable: true}, {name: 'amount', label: 'Amount', writable: true}, {name: 'paymentDate', label: 'Payment Date', writable: true}, {name: 'method', label: 'Method', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'Collateral', route: 'collateral', fields: [
{name: 'collateralIdentifier', label: 'Collateral Identifier', writable: true}, {name: 'collateralType', label: 'Collateral Type', writable: true}, {name: 'appraisedValue', label: 'Appraised Value', writable: true}, {name: 'description', label: 'Description', writable: true}, {name: 'location', label: 'Location', writable: true}  ] },
  { name: 'FeeCharge', route: 'feeCharge', fields: [
{name: 'feeCode', label: 'Fee Code', writable: true}, {name: 'feeType', label: 'Fee Type', writable: true}, {name: 'amount', label: 'Amount', writable: true}, {name: 'appliedOn', label: 'Applied On', writable: true}  ] },
  { name: 'ExchangeRate', route: 'exchangeRate', fields: [
{name: 'baseCurrency', label: 'Base Currency', writable: true}, {name: 'counterCurrency', label: 'Counter Currency', writable: true}, {name: 'rate', label: 'Rate', writable: true}, {name: 'asOf', label: 'As Of', writable: true}, {name: 'source', label: 'Source', writable: true}  ] },
  { name: 'FXTrade', route: 'fXTrade', fields: [
{name: 'tradeReference', label: 'Trade Reference', writable: true}, {name: 'tradeDate', label: 'Trade Date', writable: true}, {name: 'settlementDate', label: 'Settlement Date', writable: true}, {name: 'amountSold', label: 'Amount Sold', writable: true}, {name: 'amountBought', label: 'Amount Bought', writable: true}, {name: 'rate', label: 'Rate', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'Dispute', route: 'dispute', fields: [
{name: 'disputeReference', label: 'Dispute Reference', writable: true}, {name: 'raisedOn', label: 'Raised On', writable: true}, {name: 'reason', label: 'Reason', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'Consent', route: 'consent', fields: [
{name: 'consentType', label: 'Consent Type', writable: true}, {name: 'grantedOn', label: 'Granted On', writable: true}, {name: 'expiresOn', label: 'Expires On', writable: true}, {name: 'status', label: 'Status', writable: true}  ] },
  { name: 'ThirdPartyProvider', route: 'thirdPartyProvider', fields: [
{name: 'name', label: 'Name', writable: true}, {name: 'registrationId', label: 'Registration Id', writable: true}, {name: 'website', label: 'Website', writable: true}  ] },
];
