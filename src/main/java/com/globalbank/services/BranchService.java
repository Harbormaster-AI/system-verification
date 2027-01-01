package com.globalbank.services;

import com.globalbank.entities.Branch;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.BranchRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class BranchService {
  private final BranchRepository repository;

  public BranchService(BranchRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Branch> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Branch findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Branch", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Branch create(@Valid Branch value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Branch replace(Long id, @Valid Branch value) {
    Branch existing = findById(id);
    existing.setName(value.getName());
    existing.setBranchCode(value.getBranchCode());
    existing.setAddress(value.getAddress());
    existing.setPhone(value.getPhone());
    existing.setOpeningHours(value.getOpeningHours());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Branch", id);
    repository.deleteById(id);
  }
}
