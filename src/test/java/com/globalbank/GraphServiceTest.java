package com.globalbank;

import static org.assertj.core.api.Assertions.assertThat;

import com.globalbank.services.GraphService;
import java.util.*;
import org.junit.jupiter.api.*;
import org.neo4j.driver.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.Neo4jContainer;

@SpringBootTest
class GraphServiceTest {
  private static Neo4jContainer<?> owned;

  @DynamicPropertySource
  static void properties(DynamicPropertyRegistry registry) {
    if (System.getenv("SPRING_NEO4J_URI") != null) return;
    if (owned == null) {
      owned = new Neo4jContainer<>("neo4j:5").withAdminPassword("verification-password");
      owned.start();
    }
    registry.add("spring.neo4j.uri", owned::getBoltUrl);
    registry.add("spring.neo4j.authentication.username", () -> "neo4j");
    registry.add("spring.neo4j.authentication.password", () -> "verification-password");
    registry.add("spring.data.neo4j.database", () -> "neo4j");
  }

  @AfterAll
  static void stop() {
    if (owned != null) owned.stop();
  }

  @Autowired GraphService service;
  @Autowired Driver driver;

  @Test
  void searchesDetailsAndTraversesOnlyGeneratedLabels() {
    assertThat(service.labels()).isNotEmpty();
    String label = service.labels().get(0);
    String field = searchField(label);
    String one = UUID.randomUUID().toString();
    String two = UUID.randomUUID().toString();
    String term = field.equals("graphId") ? one : "synthetic-search";
    try (var session = driver.session()) {
      session.executeWrite(
          tx -> {
            tx.run(
                    "CREATE (a:`"
                        + label
                        + "` {graphId:$one})-[:TEST_LINK]->(b:`"
                        + label
                        + "` {graphId:$two}) SET a.`"
                        + field
                        + "` = $term",
                    Map.of("one", one, "two", two, "term", term))
                .consume();
            return null;
          });
    }
    assertThat(service.search(label, term)).isNotEmpty();
    assertThat(service.details(label, one)).isPresent();
    assertThat(service.details(label, one).orElseThrow().get("id")).isEqualTo(one);
    assertThat(service.graph().get("links"))
        .anyMatch(link -> link instanceof Map<?, ?> value && "TEST_LINK".equals(value.get("type")));
  }

  private String searchField(String label) {
    return switch (label) {
      case "Bank" -> "name";
      case "Branch" -> "name";
      case "ATM" -> "terminalId";
      case "Customer" -> "firstName";
      case "KycProfile" -> "profileId";
      case "IdentityDocument" -> "documentNumber";
      case "RiskAssessment" -> " graphId";
      case "ScreeningResult" -> "provider";
      case "BankingProduct" -> "productCode";
      case "Account" -> "accountName";
      case "AccountStatement" -> "statementNumber";
      case "Transaction" -> "description";
      case "ExternalAccount" -> "name";
      case "FundsTransfer" -> "transferReference";
      case "StandingInstruction" -> "instructionId";
      case "PaymentCard" -> "embossedName";
      case "LoanAccount" -> "loanNumber";
      case "RepaymentSchedule" -> " graphId";
      case "LoanPayment" -> "paymentReference";
      case "Collateral" -> "collateralIdentifier";
      case "FeeCharge" -> "feeCode";
      case "ExchangeRate" -> "baseCurrency";
      case "FXTrade" -> "tradeReference";
      case "Dispute" -> "disputeReference";
      case "Consent" -> " graphId";
      case "ThirdPartyProvider" -> "name";
      default -> "graphId";
    };
  }
}
