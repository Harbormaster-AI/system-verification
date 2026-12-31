package com.globalbank.service;

import com.globalbank.controller.KycProfileRequest;
import com.globalbank.model.KycProfile;
import java.util.List;

public interface KycProfileService {
  KycProfile create(KycProfileRequest request);

  KycProfile find(String id);

  List<KycProfile> findAll();

  KycProfile update(String id, KycProfileRequest request);
}
