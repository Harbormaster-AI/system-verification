package com.globalbank.service;

import com.globalbank.controller.IdentityDocumentRequest;
import com.globalbank.model.IdentityDocument;
import java.util.List;

public interface IdentityDocumentService {
  IdentityDocument create(IdentityDocumentRequest request);

  IdentityDocument find(String id);

  List<IdentityDocument> findAll();

  IdentityDocument update(String id, IdentityDocumentRequest request);
}
