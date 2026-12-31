package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_ThirdPartyProvider")
public class ThirdPartyProvider {
  @Id @JsonIgnore private String id;

  private String name;
  private String registrationId;
  private String website;
  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private List<String> ConsentsIds = new ArrayList<>();

  public List<String> getConsentsIds() {
    return ConsentsIds;
  }

  public void setConsentsIds(List<String> value) {
    this.ConsentsIds = value;
  }

  public ThirdPartyProvider() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getRegistrationId() {
    return registrationId;
  }

  public void setRegistrationId(String value) {
    this.registrationId = value;
  }

  public String getWebsite() {
    return website;
  }

  public void setWebsite(String value) {
    this.website = value;
  }
}
