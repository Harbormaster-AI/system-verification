package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record CollateralResponse(
    String collateralIdentifier,
    CollateralType collateralType,
    Money appraisedValue,
    String description,
    Address location) {
  public static CollateralResponse from(Collateral value) {
    return new CollateralResponse(
        value.getCollateralIdentifier(),
        value.getCollateralType(),
        value.getAppraisedValue(),
        value.getDescription(),
        value.getLocation());
  }
}
