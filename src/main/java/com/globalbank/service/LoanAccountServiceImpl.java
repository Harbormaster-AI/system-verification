package com.globalbank.service;

import com.globalbank.controller.LoanAccountRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.LoanAccount;
import com.globalbank.repository.LoanAccountRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class LoanAccountServiceImpl implements LoanAccountService {
  private final LoanAccountRepository repository;

  public LoanAccountServiceImpl(LoanAccountRepository repository) {
    this.repository = repository;
  }

  @Override
  public LoanAccount create(LoanAccountRequest request) {
    request.validate(true);
    LoanAccount value = new LoanAccount();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public LoanAccount find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<LoanAccount> findAll() {
    return repository.findAll();
  }

  @Override
  public LoanAccount update(String id, LoanAccountRequest request) {
    request.validate(false);
    LoanAccount value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(LoanAccount value, LoanAccountRequest request) {
    if (request.has("loanNumber")) value.setLoanNumber(request.getLoanNumber());
    if (request.has("loanType")) value.setLoanType(request.getLoanType());
    if (request.has("principalAmount")) value.setPrincipalAmount(request.getPrincipalAmount());
    if (request.has("outstandingPrincipal"))
      value.setOutstandingPrincipal(request.getOutstandingPrincipal());
    if (request.has("interestRate")) value.setInterestRate(request.getInterestRate());
    if (request.has("rateType")) value.setRateType(request.getRateType());
    if (request.has("compounding")) value.setCompounding(request.getCompounding());
    if (request.has("status")) value.setStatus(request.getStatus());
    if (request.has("originationDate")) value.setOriginationDate(request.getOriginationDate());
    if (request.has("maturityDate")) value.setMaturityDate(request.getMaturityDate());
    if (request.has("paymentDayOfMonth"))
      value.setPaymentDayOfMonth(request.getPaymentDayOfMonth());
    if (request.has("currency")) value.setCurrency(request.getCurrency());
  }
}
