package com.globalbank.service;

import com.globalbank.controller.ThirdPartyProviderRequest;
import com.globalbank.model.ThirdPartyProvider;
import java.util.List;

public interface ThirdPartyProviderService {
  ThirdPartyProvider create(ThirdPartyProviderRequest request);

  ThirdPartyProvider find(String id);

  List<ThirdPartyProvider> findAll();

  ThirdPartyProvider update(String id, ThirdPartyProviderRequest request);
}
