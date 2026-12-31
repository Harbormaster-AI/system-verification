package com.globalbank.service;

import com.globalbank.controller.StandingInstructionRequest;
import com.globalbank.model.StandingInstruction;
import java.util.List;

public interface StandingInstructionService {
  StandingInstruction create(StandingInstructionRequest request);

  StandingInstruction find(String id);

  List<StandingInstruction> findAll();

  StandingInstruction update(String id, StandingInstructionRequest request);
}
