package com.local.caffeine.service;

import java.util.List;

import com.local.caffeine.entity.AddressEntity;
import com.local.caffeine.repository.AddressRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressService {
  private final AddressRepository addressRepository;


  @Transactional(readOnly = true)
  public AddressEntity getById(Long id) {
    return addressRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Address not found with id " + id));
  }

  @Transactional(readOnly = true)
  public List<AddressEntity> getByCustomerId(Long customerId) {
    return addressRepository.findByCustomer_Id(customerId);
  }

  @Transactional
  public AddressEntity save(AddressEntity entity) {
    return addressRepository.save(entity);
  }
}
