package com.globalbank.service;

import com.globalbank.controller.BranchRequest;
import com.globalbank.model.Branch;
import java.util.List;

public interface BranchService {
  Branch create(BranchRequest request);

  Branch find(String id);

  List<Branch> findAll();

  Branch update(String id, BranchRequest request);
}
