package com.globalbank.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.globalbank.controller.StandingInstructionRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.StandingInstruction;
import com.globalbank.repository.StandingInstructionRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StandingInstructionServiceTest {
  @Mock StandingInstructionRepository repository;
  @InjectMocks StandingInstructionServiceImpl service;

  @Test void missingResourceUsesDomainException() {
    when(repository.findById("missing")).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> service.find("missing"));
  }

  @Test void createsTechnicalIdentifier() {
    assertThrows(IllegalArgumentException.class, () -> service.create(new StandingInstructionRequest()));
  }
}
