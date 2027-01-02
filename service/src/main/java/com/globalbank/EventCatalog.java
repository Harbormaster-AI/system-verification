package com.globalbank;

import java.io.InputStream;
import java.util.*;
import org.apache.avro.Schema;
import org.springframework.stereotype.Component;

@Component
public class EventCatalog {
  private final KafkaOptions options;
  private final Map<String, Schema> commands = new TreeMap<>();
  private final Map<String, Schema> events = new TreeMap<>();
  private final Map<String, Set<String>> required = new HashMap<>();

  public EventCatalog(KafkaOptions options) {
    this.options = options;
    commands.put("Bank", schema("BankCommand"));
    events.put("Bank", schema("BankEvent"));
    required.put("Bank", new HashSet<>());
    required.get("Bank").add("name");
    required.get("Bank").add("legalName");
    required.get("Bank").add("swiftBic");
    required.get("Bank").add("headquartersCountry");
    required.get("Bank").add("website");
    commands.put("Branch", schema("BranchCommand"));
    events.put("Branch", schema("BranchEvent"));
    required.put("Branch", new HashSet<>());
    required.get("Branch").add("name");
    required.get("Branch").add("branchCode");
    required.get("Branch").add("address");
    required.get("Branch").add("phone");
    required.get("Branch").add("openingHours");
    commands.put("ATM", schema("ATMCommand"));
    events.put("ATM", schema("ATMEvent"));
    required.put("ATM", new HashSet<>());
    required.get("ATM").add("terminalId");
    required.get("ATM").add("location");
    required.get("ATM").add("status");
    commands.put("Customer", schema("CustomerCommand"));
    events.put("Customer", schema("CustomerEvent"));
    required.put("Customer", new HashSet<>());
    required.get("Customer").add("firstName");
    required.get("Customer").add("lastName");
    required.get("Customer").add("legalName");
    required.get("Customer").add("customerType");
    required.get("Customer").add("dateOfBirth");
    required.get("Customer").add("taxId");
    required.get("Customer").add("email");
    required.get("Customer").add("phone");
    required.get("Customer").add("address");
    required.get("Customer").add("riskRating");
    required.get("Customer").add("kycStatus");
    commands.put("KycProfile", schema("KycProfileCommand"));
    events.put("KycProfile", schema("KycProfileEvent"));
    required.put("KycProfile", new HashSet<>());
    required.get("KycProfile").add("profileId");
    required.get("KycProfile").add("status");
    required.get("KycProfile").add("lastReviewedOn");
    commands.put("IdentityDocument", schema("IdentityDocumentCommand"));
    events.put("IdentityDocument", schema("IdentityDocumentEvent"));
    required.put("IdentityDocument", new HashSet<>());
    required.get("IdentityDocument").add("documentType");
    required.get("IdentityDocument").add("documentNumber");
    required.get("IdentityDocument").add("issuingCountry");
    required.get("IdentityDocument").add("expirationDate");
    commands.put("RiskAssessment", schema("RiskAssessmentCommand"));
    events.put("RiskAssessment", schema("RiskAssessmentEvent"));
    required.put("RiskAssessment", new HashSet<>());
    required.get("RiskAssessment").add("score");
    required.get("RiskAssessment").add("rating");
    required.get("RiskAssessment").add("assessedOn");
    commands.put("ScreeningResult", schema("ScreeningResultCommand"));
    events.put("ScreeningResult", schema("ScreeningResultEvent"));
    required.put("ScreeningResult", new HashSet<>());
    required.get("ScreeningResult").add("screeningDate");
    required.get("ScreeningResult").add("outcome");
    required.get("ScreeningResult").add("provider");
    commands.put("BankingProduct", schema("BankingProductCommand"));
    events.put("BankingProduct", schema("BankingProductEvent"));
    required.put("BankingProduct", new HashSet<>());
    required.get("BankingProduct").add("productCode");
    required.get("BankingProduct").add("name");
    required.get("BankingProduct").add("productCategory");
    required.get("BankingProduct").add("description");
    commands.put("Account", schema("AccountCommand"));
    events.put("Account", schema("AccountEvent"));
    required.put("Account", new HashSet<>());
    required.get("Account").add("accountNumber");
    required.get("Account").add("iban");
    required.get("Account").add("accountName");
    required.get("Account").add("accountType");
    required.get("Account").add("ownershipType");
    required.get("Account").add("currency");
    required.get("Account").add("status");
    required.get("Account").add("openedOn");
    required.get("Account").add("closedOn");
    commands.put("AccountStatement", schema("AccountStatementCommand"));
    events.put("AccountStatement", schema("AccountStatementEvent"));
    required.put("AccountStatement", new HashSet<>());
    required.get("AccountStatement").add("statementNumber");
    required.get("AccountStatement").add("periodStart");
    required.get("AccountStatement").add("periodEnd");
    required.get("AccountStatement").add("openingBalance");
    required.get("AccountStatement").add("closingBalance");
    required.get("AccountStatement").add("deliveryMethod");
    commands.put("Transaction", schema("TransactionCommand"));
    events.put("Transaction", schema("TransactionEvent"));
    required.put("Transaction", new HashSet<>());
    required.get("Transaction").add("bookingDate");
    required.get("Transaction").add("valueDate");
    required.get("Transaction").add("amount");
    required.get("Transaction").add("direction");
    required.get("Transaction").add("transactionType");
    required.get("Transaction").add("status");
    required.get("Transaction").add("description");
    required.get("Transaction").add("channel");
    commands.put("ExternalAccount", schema("ExternalAccountCommand"));
    events.put("ExternalAccount", schema("ExternalAccountEvent"));
    required.put("ExternalAccount", new HashSet<>());
    required.get("ExternalAccount").add("name");
    required.get("ExternalAccount").add("iban");
    required.get("ExternalAccount").add("accountNumber");
    required.get("ExternalAccount").add("bic");
    required.get("ExternalAccount").add("bankName");
    required.get("ExternalAccount").add("country");
    commands.put("FundsTransfer", schema("FundsTransferCommand"));
    events.put("FundsTransfer", schema("FundsTransferEvent"));
    required.put("FundsTransfer", new HashSet<>());
    required.get("FundsTransfer").add("transferReference");
    required.get("FundsTransfer").add("amount");
    required.get("FundsTransfer").add("requestedDate");
    required.get("FundsTransfer").add("executionDate");
    required.get("FundsTransfer").add("method");
    required.get("FundsTransfer").add("status");
    required.get("FundsTransfer").add("purpose");
    required.get("FundsTransfer").add("feeAmount");
    commands.put("StandingInstruction", schema("StandingInstructionCommand"));
    events.put("StandingInstruction", schema("StandingInstructionEvent"));
    required.put("StandingInstruction", new HashSet<>());
    required.get("StandingInstruction").add("instructionId");
    required.get("StandingInstruction").add("amount");
    required.get("StandingInstruction").add("frequency");
    required.get("StandingInstruction").add("nextExecutionDate");
    required.get("StandingInstruction").add("status");
    commands.put("PaymentCard", schema("PaymentCardCommand"));
    events.put("PaymentCard", schema("PaymentCardEvent"));
    required.put("PaymentCard", new HashSet<>());
    required.get("PaymentCard").add("cardNumber");
    required.get("PaymentCard").add("cardType");
    required.get("PaymentCard").add("cardStatus");
    required.get("PaymentCard").add("embossedName");
    required.get("PaymentCard").add("expiryMonth");
    required.get("PaymentCard").add("expiryYear");
    required.get("PaymentCard").add("network");
    commands.put("LoanAccount", schema("LoanAccountCommand"));
    events.put("LoanAccount", schema("LoanAccountEvent"));
    required.put("LoanAccount", new HashSet<>());
    required.get("LoanAccount").add("loanNumber");
    required.get("LoanAccount").add("loanType");
    required.get("LoanAccount").add("principalAmount");
    required.get("LoanAccount").add("outstandingPrincipal");
    required.get("LoanAccount").add("interestRate");
    required.get("LoanAccount").add("rateType");
    required.get("LoanAccount").add("compounding");
    required.get("LoanAccount").add("status");
    required.get("LoanAccount").add("originationDate");
    required.get("LoanAccount").add("maturityDate");
    required.get("LoanAccount").add("paymentDayOfMonth");
    required.get("LoanAccount").add("currency");
    commands.put("RepaymentSchedule", schema("RepaymentScheduleCommand"));
    events.put("RepaymentSchedule", schema("RepaymentScheduleEvent"));
    required.put("RepaymentSchedule", new HashSet<>());
    required.get("RepaymentSchedule").add("installmentNumber");
    required.get("RepaymentSchedule").add("dueDate");
    required.get("RepaymentSchedule").add("principalDue");
    required.get("RepaymentSchedule").add("interestDue");
    required.get("RepaymentSchedule").add("totalDue");
    required.get("RepaymentSchedule").add("status");
    commands.put("LoanPayment", schema("LoanPaymentCommand"));
    events.put("LoanPayment", schema("LoanPaymentEvent"));
    required.put("LoanPayment", new HashSet<>());
    required.get("LoanPayment").add("paymentReference");
    required.get("LoanPayment").add("amount");
    required.get("LoanPayment").add("paymentDate");
    required.get("LoanPayment").add("method");
    required.get("LoanPayment").add("status");
    commands.put("Collateral", schema("CollateralCommand"));
    events.put("Collateral", schema("CollateralEvent"));
    required.put("Collateral", new HashSet<>());
    required.get("Collateral").add("collateralIdentifier");
    required.get("Collateral").add("collateralType");
    required.get("Collateral").add("appraisedValue");
    required.get("Collateral").add("description");
    required.get("Collateral").add("location");
    commands.put("FeeCharge", schema("FeeChargeCommand"));
    events.put("FeeCharge", schema("FeeChargeEvent"));
    required.put("FeeCharge", new HashSet<>());
    required.get("FeeCharge").add("feeCode");
    required.get("FeeCharge").add("feeType");
    required.get("FeeCharge").add("amount");
    required.get("FeeCharge").add("appliedOn");
    commands.put("ExchangeRate", schema("ExchangeRateCommand"));
    events.put("ExchangeRate", schema("ExchangeRateEvent"));
    required.put("ExchangeRate", new HashSet<>());
    required.get("ExchangeRate").add("baseCurrency");
    required.get("ExchangeRate").add("counterCurrency");
    required.get("ExchangeRate").add("rate");
    required.get("ExchangeRate").add("asOf");
    required.get("ExchangeRate").add("source");
    commands.put("FXTrade", schema("FXTradeCommand"));
    events.put("FXTrade", schema("FXTradeEvent"));
    required.put("FXTrade", new HashSet<>());
    required.get("FXTrade").add("tradeReference");
    required.get("FXTrade").add("tradeDate");
    required.get("FXTrade").add("settlementDate");
    required.get("FXTrade").add("amountSold");
    required.get("FXTrade").add("amountBought");
    required.get("FXTrade").add("rate");
    required.get("FXTrade").add("status");
    commands.put("Dispute", schema("DisputeCommand"));
    events.put("Dispute", schema("DisputeEvent"));
    required.put("Dispute", new HashSet<>());
    required.get("Dispute").add("disputeReference");
    required.get("Dispute").add("raisedOn");
    required.get("Dispute").add("reason");
    required.get("Dispute").add("status");
    commands.put("Consent", schema("ConsentCommand"));
    events.put("Consent", schema("ConsentEvent"));
    required.put("Consent", new HashSet<>());
    required.get("Consent").add("consentType");
    required.get("Consent").add("grantedOn");
    required.get("Consent").add("expiresOn");
    required.get("Consent").add("status");
    commands.put("ThirdPartyProvider", schema("ThirdPartyProviderCommand"));
    events.put("ThirdPartyProvider", schema("ThirdPartyProviderEvent"));
    required.put("ThirdPartyProvider", new HashSet<>());
    required.get("ThirdPartyProvider").add("name");
    required.get("ThirdPartyProvider").add("registrationId");
    required.get("ThirdPartyProvider").add("website");
  }

  public List<String> entities() {
    return new ArrayList<>(commands.keySet());
  }

  public String selected() {
    String value = options.getEventEntity();
    if (value != null && !value.isBlank()) {
      if (!commands.containsKey(value)) throw new IllegalArgumentException("Unknown event entity");
      return value;
    }
    return entities().stream()
        .findFirst()
        .orElseThrow(() -> new IllegalStateException("No model entities"));
  }

  public Schema commandSchema() {
    return commands.get(selected());
  }

  public Schema eventSchema() {
    return events.get(selected());
  }

  public Set<String> requiredFields() {
    return required.getOrDefault(selected(), Set.of());
  }

  public String inboundTopic() {
    return options.getInboundTopic() == null || options.getInboundTopic().isBlank()
        ? selected().toLowerCase(Locale.ROOT) + "-command"
        : options.getInboundTopic();
  }

  public String outboundTopic() {
    return options.getOutboundTopic() == null || options.getOutboundTopic().isBlank()
        ? selected().toLowerCase(Locale.ROOT) + "-event"
        : options.getOutboundTopic();
  }

  public String groupId() {
    return options.getGroupId();
  }

  private Schema schema(String name) {
    try (InputStream stream = getClass().getResourceAsStream("/avro/" + name + ".avsc")) {
      if (stream == null) throw new IllegalStateException("Missing generated Avro schema " + name);
      return new Schema.Parser().parse(stream);
    } catch (Exception error) {
      throw new IllegalStateException("Unable to parse generated Avro schema " + name, error);
    }
  }
}
