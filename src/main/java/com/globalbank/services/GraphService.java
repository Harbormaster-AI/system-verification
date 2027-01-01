package com.globalbank.services;

import com.globalbank.repositories.*;
import java.util.*;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.neo4j.driver.SessionConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.neo4j.core.DatabaseSelectionProvider;
import org.springframework.data.neo4j.core.Neo4jClient;
import org.springframework.stereotype.Service;

@Service
public class GraphService {
  private final Neo4jClient client;
  private final Driver driver;
  private final DatabaseSelectionProvider database;
  private final int searchLimit;
  private final int graphLimit;
  private final Map<String, GraphSearchRepository<?>> repositories = new TreeMap<>();
  private final Map<String, Set<String>> fields = new HashMap<>();

  public GraphService(
      Neo4jClient client,
      Driver driver,
      DatabaseSelectionProvider database,
      @Value("${graph.search-limit:50}") int searchLimit,
      @Value("${graph.relationship-limit:100}") int graphLimit,
      BankRepository repoBank,
      BranchRepository repoBranch,
      ATMRepository repoATM,
      CustomerRepository repoCustomer,
      KycProfileRepository repoKycProfile,
      IdentityDocumentRepository repoIdentityDocument,
      RiskAssessmentRepository repoRiskAssessment,
      ScreeningResultRepository repoScreeningResult,
      BankingProductRepository repoBankingProduct,
      AccountRepository repoAccount,
      AccountStatementRepository repoAccountStatement,
      TransactionRepository repoTransaction,
      ExternalAccountRepository repoExternalAccount,
      FundsTransferRepository repoFundsTransfer,
      StandingInstructionRepository repoStandingInstruction,
      PaymentCardRepository repoPaymentCard,
      LoanAccountRepository repoLoanAccount,
      RepaymentScheduleRepository repoRepaymentSchedule,
      LoanPaymentRepository repoLoanPayment,
      CollateralRepository repoCollateral,
      FeeChargeRepository repoFeeCharge,
      ExchangeRateRepository repoExchangeRate,
      FXTradeRepository repoFXTrade,
      DisputeRepository repoDispute,
      ConsentRepository repoConsent,
      ThirdPartyProviderRepository repoThirdPartyProvider) {
    this.client = client;
    this.driver = driver;
    this.database = database;
    this.searchLimit = Math.max(1, Math.min(searchLimit, 500));
    this.graphLimit = Math.max(1, Math.min(graphLimit, 500));
    repositories.put("Bank", repoBank);
    fields.put("Bank", new HashSet<>());
    fields.get("Bank").add("name");
    fields.get("Bank").add("legalName");
    fields.get("Bank").add("swiftBic");
    fields.get("Bank").add("headquartersCountry");
    fields.get("Bank").add("website");
    repositories.put("Branch", repoBranch);
    fields.put("Branch", new HashSet<>());
    fields.get("Branch").add("name");
    fields.get("Branch").add("branchCode");
    fields.get("Branch").add("address");
    fields.get("Branch").add("phone");
    fields.get("Branch").add("openingHours");
    repositories.put("ATM", repoATM);
    fields.put("ATM", new HashSet<>());
    fields.get("ATM").add("terminalId");
    fields.get("ATM").add("location");
    fields.get("ATM").add("status");
    repositories.put("Customer", repoCustomer);
    fields.put("Customer", new HashSet<>());
    fields.get("Customer").add("firstName");
    fields.get("Customer").add("lastName");
    fields.get("Customer").add("legalName");
    fields.get("Customer").add("customerType");
    fields.get("Customer").add("dateOfBirth");
    fields.get("Customer").add("taxId");
    fields.get("Customer").add("email");
    fields.get("Customer").add("phone");
    fields.get("Customer").add("address");
    fields.get("Customer").add("riskRating");
    fields.get("Customer").add("kycStatus");
    repositories.put("KycProfile", repoKycProfile);
    fields.put("KycProfile", new HashSet<>());
    fields.get("KycProfile").add("profileId");
    fields.get("KycProfile").add("status");
    fields.get("KycProfile").add("lastReviewedOn");
    repositories.put("IdentityDocument", repoIdentityDocument);
    fields.put("IdentityDocument", new HashSet<>());
    fields.get("IdentityDocument").add("documentType");
    fields.get("IdentityDocument").add("documentNumber");
    fields.get("IdentityDocument").add("issuingCountry");
    fields.get("IdentityDocument").add("expirationDate");
    repositories.put("RiskAssessment", repoRiskAssessment);
    fields.put("RiskAssessment", new HashSet<>());
    fields.get("RiskAssessment").add("score");
    fields.get("RiskAssessment").add("rating");
    fields.get("RiskAssessment").add("assessedOn");
    repositories.put("ScreeningResult", repoScreeningResult);
    fields.put("ScreeningResult", new HashSet<>());
    fields.get("ScreeningResult").add("screeningDate");
    fields.get("ScreeningResult").add("outcome");
    fields.get("ScreeningResult").add("provider");
    repositories.put("BankingProduct", repoBankingProduct);
    fields.put("BankingProduct", new HashSet<>());
    fields.get("BankingProduct").add("productCode");
    fields.get("BankingProduct").add("name");
    fields.get("BankingProduct").add("productCategory");
    fields.get("BankingProduct").add("description");
    repositories.put("Account", repoAccount);
    fields.put("Account", new HashSet<>());
    fields.get("Account").add("accountNumber");
    fields.get("Account").add("iban");
    fields.get("Account").add("accountName");
    fields.get("Account").add("accountType");
    fields.get("Account").add("ownershipType");
    fields.get("Account").add("currency");
    fields.get("Account").add("status");
    fields.get("Account").add("openedOn");
    fields.get("Account").add("closedOn");
    repositories.put("AccountStatement", repoAccountStatement);
    fields.put("AccountStatement", new HashSet<>());
    fields.get("AccountStatement").add("statementNumber");
    fields.get("AccountStatement").add("periodStart");
    fields.get("AccountStatement").add("periodEnd");
    fields.get("AccountStatement").add("openingBalance");
    fields.get("AccountStatement").add("closingBalance");
    fields.get("AccountStatement").add("deliveryMethod");
    repositories.put("Transaction", repoTransaction);
    fields.put("Transaction", new HashSet<>());
    fields.get("Transaction").add("bookingDate");
    fields.get("Transaction").add("valueDate");
    fields.get("Transaction").add("amount");
    fields.get("Transaction").add("direction");
    fields.get("Transaction").add("transactionType");
    fields.get("Transaction").add("status");
    fields.get("Transaction").add("description");
    fields.get("Transaction").add("channel");
    repositories.put("ExternalAccount", repoExternalAccount);
    fields.put("ExternalAccount", new HashSet<>());
    fields.get("ExternalAccount").add("name");
    fields.get("ExternalAccount").add("iban");
    fields.get("ExternalAccount").add("accountNumber");
    fields.get("ExternalAccount").add("bic");
    fields.get("ExternalAccount").add("bankName");
    fields.get("ExternalAccount").add("country");
    repositories.put("FundsTransfer", repoFundsTransfer);
    fields.put("FundsTransfer", new HashSet<>());
    fields.get("FundsTransfer").add("transferReference");
    fields.get("FundsTransfer").add("amount");
    fields.get("FundsTransfer").add("requestedDate");
    fields.get("FundsTransfer").add("executionDate");
    fields.get("FundsTransfer").add("method");
    fields.get("FundsTransfer").add("status");
    fields.get("FundsTransfer").add("purpose");
    fields.get("FundsTransfer").add("feeAmount");
    repositories.put("StandingInstruction", repoStandingInstruction);
    fields.put("StandingInstruction", new HashSet<>());
    fields.get("StandingInstruction").add("instructionId");
    fields.get("StandingInstruction").add("amount");
    fields.get("StandingInstruction").add("frequency");
    fields.get("StandingInstruction").add("nextExecutionDate");
    fields.get("StandingInstruction").add("status");
    repositories.put("PaymentCard", repoPaymentCard);
    fields.put("PaymentCard", new HashSet<>());
    fields.get("PaymentCard").add("cardNumber");
    fields.get("PaymentCard").add("cardType");
    fields.get("PaymentCard").add("cardStatus");
    fields.get("PaymentCard").add("embossedName");
    fields.get("PaymentCard").add("expiryMonth");
    fields.get("PaymentCard").add("expiryYear");
    fields.get("PaymentCard").add("network");
    repositories.put("LoanAccount", repoLoanAccount);
    fields.put("LoanAccount", new HashSet<>());
    fields.get("LoanAccount").add("loanNumber");
    fields.get("LoanAccount").add("loanType");
    fields.get("LoanAccount").add("principalAmount");
    fields.get("LoanAccount").add("outstandingPrincipal");
    fields.get("LoanAccount").add("interestRate");
    fields.get("LoanAccount").add("rateType");
    fields.get("LoanAccount").add("compounding");
    fields.get("LoanAccount").add("status");
    fields.get("LoanAccount").add("originationDate");
    fields.get("LoanAccount").add("maturityDate");
    fields.get("LoanAccount").add("paymentDayOfMonth");
    fields.get("LoanAccount").add("currency");
    repositories.put("RepaymentSchedule", repoRepaymentSchedule);
    fields.put("RepaymentSchedule", new HashSet<>());
    fields.get("RepaymentSchedule").add("installmentNumber");
    fields.get("RepaymentSchedule").add("dueDate");
    fields.get("RepaymentSchedule").add("principalDue");
    fields.get("RepaymentSchedule").add("interestDue");
    fields.get("RepaymentSchedule").add("totalDue");
    fields.get("RepaymentSchedule").add("status");
    repositories.put("LoanPayment", repoLoanPayment);
    fields.put("LoanPayment", new HashSet<>());
    fields.get("LoanPayment").add("paymentReference");
    fields.get("LoanPayment").add("amount");
    fields.get("LoanPayment").add("paymentDate");
    fields.get("LoanPayment").add("method");
    fields.get("LoanPayment").add("status");
    repositories.put("Collateral", repoCollateral);
    fields.put("Collateral", new HashSet<>());
    fields.get("Collateral").add("collateralIdentifier");
    fields.get("Collateral").add("collateralType");
    fields.get("Collateral").add("appraisedValue");
    fields.get("Collateral").add("description");
    fields.get("Collateral").add("location");
    repositories.put("FeeCharge", repoFeeCharge);
    fields.put("FeeCharge", new HashSet<>());
    fields.get("FeeCharge").add("feeCode");
    fields.get("FeeCharge").add("feeType");
    fields.get("FeeCharge").add("amount");
    fields.get("FeeCharge").add("appliedOn");
    repositories.put("ExchangeRate", repoExchangeRate);
    fields.put("ExchangeRate", new HashSet<>());
    fields.get("ExchangeRate").add("baseCurrency");
    fields.get("ExchangeRate").add("counterCurrency");
    fields.get("ExchangeRate").add("rate");
    fields.get("ExchangeRate").add("asOf");
    fields.get("ExchangeRate").add("source");
    repositories.put("FXTrade", repoFXTrade);
    fields.put("FXTrade", new HashSet<>());
    fields.get("FXTrade").add("tradeReference");
    fields.get("FXTrade").add("tradeDate");
    fields.get("FXTrade").add("settlementDate");
    fields.get("FXTrade").add("amountSold");
    fields.get("FXTrade").add("amountBought");
    fields.get("FXTrade").add("rate");
    fields.get("FXTrade").add("status");
    repositories.put("Dispute", repoDispute);
    fields.put("Dispute", new HashSet<>());
    fields.get("Dispute").add("disputeReference");
    fields.get("Dispute").add("raisedOn");
    fields.get("Dispute").add("reason");
    fields.get("Dispute").add("status");
    repositories.put("Consent", repoConsent);
    fields.put("Consent", new HashSet<>());
    fields.get("Consent").add("consentType");
    fields.get("Consent").add("grantedOn");
    fields.get("Consent").add("expiresOn");
    fields.get("Consent").add("status");
    repositories.put("ThirdPartyProvider", repoThirdPartyProvider);
    fields.put("ThirdPartyProvider", new HashSet<>());
    fields.get("ThirdPartyProvider").add("name");
    fields.get("ThirdPartyProvider").add("registrationId");
    fields.get("ThirdPartyProvider").add("website");
  }

  public List<String> labels() {
    return new ArrayList<>(repositories.keySet());
  }

  public List<?> search(String label, String query) {
    String selected =
        label == null || label.isBlank() ? labels().stream().findFirst().orElse("") : label;
    GraphSearchRepository<?> repository = repositories.get(selected);
    if (repository == null) throw new IllegalArgumentException("Unknown graph label");
    String term = query == null ? "" : query.trim();
    if (term.startsWith("*")) term = term.substring(1);
    if (term.endsWith("*")) term = term.substring(0, term.length() - 1);
    return repository.search(term, searchLimit);
  }

  public Optional<Map<String, Object>> details(String label, String id) {
    if (!repositories.containsKey(label)) throw new IllegalArgumentException("Unknown graph label");
    String query = "MATCH (n:`" + label + "`) WHERE n.graphId = $id RETURN properties(n) AS data";
    return client
        .query(query)
        .in(database())
        .bindAll(Map.of("id", id))
        .fetch()
        .one()
        .map(
            row -> {
              Map<String, Object> result = new LinkedHashMap<>();
              result.put("id", id);
              Map<String, Object> attributes = new LinkedHashMap<>();
              if (row.get("data") instanceof Map<?, ?> data) {
                for (var entry : data.entrySet()) {
                  if (entry.getKey() instanceof String key && visible(label, key))
                    attributes.put(key, entry.getValue());
                }
              }
              result.put("attributes", attributes);
              return result;
            });
  }

  public Map<String, List<Object>> graph() {
    List<Object> nodes = new ArrayList<>();
    List<Object> links = new ArrayList<>();
    Map<String, Integer> indexes = new HashMap<>();
    String databaseName = database();
    try (Session session =
        databaseName == null
            ? driver.session()
            : driver.session(SessionConfig.forDatabase(databaseName))) {
      var records =
          session.executeRead(
              tx ->
                  tx.run(
                          """
          MATCH (a)-[r]->(b)
          WHERE any(label IN labels(a) WHERE label IN $labels)
            AND any(label IN labels(b) WHERE label IN $labels)
          RETURN elementId(a) AS source, labels(a)[0] AS sourceLabel,
                 elementId(b) AS target, labels(b)[0] AS targetLabel, type(r) AS type
          LIMIT $limit
          """,
                          Map.of("labels", labels(), "limit", graphLimit))
                      .list());
      for (var record : records) {
        String source = record.get("source").asString();
        String target = record.get("target").asString();
        int sourceIndex =
            indexes.computeIfAbsent(
                source,
                key -> {
                  int index = nodes.size();
                  nodes.add(Map.of("id", key, "label", record.get("sourceLabel").asString()));
                  return index;
                });
        int targetIndex =
            indexes.computeIfAbsent(
                target,
                key -> {
                  int index = nodes.size();
                  nodes.add(Map.of("id", key, "label", record.get("targetLabel").asString()));
                  return index;
                });
        links.add(
            Map.of(
                "source",
                sourceIndex,
                "target",
                targetIndex,
                "type",
                record.get("type").asString()));
      }
    }
    return Map.of("nodes", nodes, "links", links);
  }

  private boolean visible(String label, String key) {
    return fields.getOrDefault(label, Set.of()).stream()
        .anyMatch(field -> key.equals(field) || key.startsWith(field + "."));
  }

  private String database() {
    String value = database.getDatabaseSelection().getValue();
    return value == null || value.isBlank() ? "neo4j" : value;
  }
}
