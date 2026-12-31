package com.globalbank.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.globalbank.controller.ThirdPartyProviderRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ThirdPartyProvider;
import com.globalbank.repository.ThirdPartyProviderRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ThirdPartyProviderServiceTest {
  @Mock ThirdPartyProviderRepository repository;
  @InjectMocks ThirdPartyProviderServiceImpl service;

  @Test void missingResourceUsesDomainException() {
    when(repository.findById("missing")).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> service.find("missing"));
  }

  @Test void createsTechnicalIdentifier() {
    assertThrows(IllegalArgumentException.class, () -> service.create(new ThirdPartyProviderRequest()));
  }
}
