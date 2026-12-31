package com.globalbank.service;

import com.globalbank.controller.RepaymentScheduleRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.RepaymentSchedule;
import com.globalbank.repository.RepaymentScheduleRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RepaymentScheduleServiceImpl implements RepaymentScheduleService {
  private final RepaymentScheduleRepository repository;

  public RepaymentScheduleServiceImpl(RepaymentScheduleRepository repository) {
    this.repository = repository;
  }

  @Override
  public RepaymentSchedule create(RepaymentScheduleRequest request) {
    request.validate(true);
    RepaymentSchedule value = new RepaymentSchedule();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public RepaymentSchedule find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<RepaymentSchedule> findAll() {
    return repository.findAll();
  }

  @Override
  public RepaymentSchedule update(String id, RepaymentScheduleRequest request) {
    request.validate(false);
    RepaymentSchedule value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(RepaymentSchedule value, RepaymentScheduleRequest request) {
    if (request.has("installmentNumber"))
      value.setInstallmentNumber(request.getInstallmentNumber());
    if (request.has("dueDate")) value.setDueDate(request.getDueDate());
    if (request.has("principalDue")) value.setPrincipalDue(request.getPrincipalDue());
    if (request.has("interestDue")) value.setInterestDue(request.getInterestDue());
    if (request.has("totalDue")) value.setTotalDue(request.getTotalDue());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
