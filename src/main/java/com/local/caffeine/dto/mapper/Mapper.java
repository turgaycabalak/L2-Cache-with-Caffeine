package com.local.caffeine.dto.mapper;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

import com.local.caffeine.dto.AddressResponse;
import com.local.caffeine.dto.CustomerResponse;
import com.local.caffeine.dto.EmailResponse;
import com.local.caffeine.dto.LookupResponse;
import com.local.caffeine.entity.AddressEntity;
import com.local.caffeine.entity.AddressTypeEntity;
import com.local.caffeine.entity.CustomerEntity;
import com.local.caffeine.entity.CustomerTypeEntity;
import com.local.caffeine.entity.EmailEntity;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Mapper {

  public List<CustomerResponse.CustomerResponseBuilder> toCustomerBuilders(Collection<CustomerEntity> entities) {
    return entities.stream()
        .map(Mapper::toCustomerBuilder)
        .toList();
  }

  public CustomerResponse.CustomerResponseBuilder toCustomerBuilder(CustomerEntity customerEntity) {
    CustomerTypeEntity ct = customerEntity.getCustomerType();
    return CustomerResponse.builder()
        .id(customerEntity.getId())
        .createdAt(customerEntity.getCreatedAt())
        .updatedAt(customerEntity.getUpdatedAt())
        .firstName(customerEntity.getFirstName())
        .lastName(customerEntity.getLastName())
        .customerType(new LookupResponse(ct.getId(), ct.getName(), ct.getCode()));
  }

  public EmailResponse toEmailResponse(EmailEntity emailEntity) {
    return EmailResponse.builder()
        .id(emailEntity.getId())
        .createdAt(emailEntity.getCreatedAt())
        .updatedAt(emailEntity.getUpdatedAt())
        .emailAddress(emailEntity.getEmailAddress())
        .description(emailEntity.getDescription())
        .build();
  }


  public List<AddressResponse> toAddressResponses(Collection<AddressEntity> entities) {
    return entities.stream()
        .map(Mapper::toAddressResponse)
        .sorted(Comparator.comparingLong(AddressResponse::id))
        .toList();
  }

  public AddressResponse toAddressResponse(AddressEntity entity) {
    AddressTypeEntity at = entity.getAddressType();
    return AddressResponse.builder()
        .id(entity.getId())
        .createdAt(entity.getCreatedAt())
        .updatedAt(entity.getUpdatedAt())
        .addressType(new LookupResponse(at.getId(), at.getName(), at.getCode()))
        .address(entity.getAddress())
        .build();
  }
}
