package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Consent")
public class Consent {
  @Id @JsonIgnore private String id;

  private ConsentType consentType;
  private LocalDate grantedOn;
  private LocalDate expiresOn;
  private ConsentStatus status;
  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private String ThirdPartyProviderId;

  public String getThirdPartyProviderId() {
    return ThirdPartyProviderId;
  }

  public void setThirdPartyProviderId(String value) {
    this.ThirdPartyProviderId = value;
  }

  @JsonIgnore private List<String> AuthorizedAccountsIds = new ArrayList<>();

  public List<String> getAuthorizedAccountsIds() {
    return AuthorizedAccountsIds;
  }

  public void setAuthorizedAccountsIds(List<String> value) {
    this.AuthorizedAccountsIds = value;
  }

  public Consent() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public ConsentType getConsentType() {
    return consentType;
  }

  public void setConsentType(ConsentType value) {
    this.consentType = value;
  }

  public LocalDate getGrantedOn() {
    return grantedOn;
  }

  public void setGrantedOn(LocalDate value) {
    this.grantedOn = value;
  }

  public LocalDate getExpiresOn() {
    return expiresOn;
  }

  public void setExpiresOn(LocalDate value) {
    this.expiresOn = value;
  }

  public ConsentStatus getStatus() {
    return status;
  }

  public void setStatus(ConsentStatus value) {
    this.status = value;
  }
}
