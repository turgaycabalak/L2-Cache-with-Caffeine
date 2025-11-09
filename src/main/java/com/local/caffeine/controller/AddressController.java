package com.local.caffeine.controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.local.caffeine.dto.AddressResponse;
import com.local.caffeine.dto.mapper.Mapper;
import com.local.caffeine.entity.AddressEntity;
import com.local.caffeine.entity.CustomerEntity;
import com.local.caffeine.service.AddressService;
import com.local.caffeine.service.CustomerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {
  private final CustomerService customerService;
  private final AddressService addressService;


  @GetMapping("/by-customer/{customerId}/query-cache")
  public List<AddressResponse> getAddressesByCustomerQuery(@PathVariable Long customerId) {
    List<AddressEntity> addressEntities = addressService.getByCustomerId(customerId);

    return Mapper.toAddressResponses(addressEntities);
  }

  @GetMapping("/by-customer/{customerId}/collection-cache")
  public List<AddressResponse> getAddressesByCustomerCollection(@PathVariable Long customerId) {
    CustomerEntity customerEntity = customerService.getById(customerId);

    Set<AddressEntity> addressEntities = Optional.ofNullable(customerEntity.getAddresses())
        .orElse(Set.of());

    return Mapper.toAddressResponses(addressEntities);
  }

  @GetMapping("/{id}")
  public AddressResponse getAddress(@PathVariable Long id) {
    AddressEntity addressEntity = addressService.getById(id);

    return Mapper.toAddressResponse(addressEntity);
  }

  @PutMapping("/{id}")
  public boolean updateAddress(@PathVariable Long id, @RequestParam("address") String address) {
    AddressEntity addressEntity = addressService.getById(id);

    addressEntity.setAddress(address);
    addressService.save(addressEntity);
    return true;
  }
}
