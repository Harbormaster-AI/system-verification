package com.globalbank.service;

import com.globalbank.controller.PaymentCardRequest;
import com.globalbank.model.PaymentCard;
import java.util.List;

public interface PaymentCardService {
  PaymentCard create(PaymentCardRequest request);

  PaymentCard find(String id);

  List<PaymentCard> findAll();

  PaymentCard update(String id, PaymentCardRequest request);
}
