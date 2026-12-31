package com.globalbank.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.globalbank.controller.ExternalAccountRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ExternalAccount;
import com.globalbank.repository.ExternalAccountRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExternalAccountServiceTest {
  @Mock ExternalAccountRepository repository;
  @InjectMocks ExternalAccountServiceImpl service;

  @Test void missingResourceUsesDomainException() {
    when(repository.findById("missing")).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> service.find("missing"));
  }

  @Test void createsTechnicalIdentifier() {
    assertThrows(IllegalArgumentException.class, () -> service.create(new ExternalAccountRequest()));
  }
}
