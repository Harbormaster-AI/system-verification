package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record BranchResponse(
    String name, String branchCode, Address address, String phone, String openingHours) {
  public static BranchResponse from(Branch value) {
    return new BranchResponse(
        value.getName(),
        value.getBranchCode(),
        value.getAddress(),
        value.getPhone(),
        value.getOpeningHours());
  }
}
