package com.local.caffeine.service;

import com.local.caffeine.entity.CustomerEntity;
import com.local.caffeine.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerService {
  private final CustomerRepository customerRepository;


  @Transactional(readOnly = true)
  public CustomerEntity getById(Long id) {
    return customerRepository.findById(id)
        .orElseThrow(() -> new IllegalStateException("Customer with id " + id + " not found"));
  }

  @Transactional
  public CustomerEntity save(CustomerEntity entity) {
    return customerRepository.save(entity);
  }
}
