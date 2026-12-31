package com.globalbank.service;

import com.globalbank.controller.ConsentRequest;
import com.globalbank.model.Consent;
import java.util.List;

public interface ConsentService {
  Consent create(ConsentRequest request);

  Consent find(String id);

  List<Consent> findAll();

  Consent update(String id, ConsentRequest request);
}
