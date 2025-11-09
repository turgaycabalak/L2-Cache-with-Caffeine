package com.local.caffeine.controller;

import java.util.List;
import java.util.Set;

import com.local.caffeine.dto.AddressResponse;
import com.local.caffeine.dto.CustomerResponse;
import com.local.caffeine.dto.EmailResponse;
import com.local.caffeine.dto.LookupResponse;
import com.local.caffeine.dto.mapper.Mapper;
import com.local.caffeine.entity.AddressEntity;
import com.local.caffeine.entity.CustomerEntity;
import com.local.caffeine.entity.EmailEntity;
import com.local.caffeine.service.CustomerService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {
  private final CustomerService customerService;


  @GetMapping("/{id}")
  public CustomerResponse getCustomer(@PathVariable Long id,
                                      @RequestParam("addr") boolean addr,
                                      @RequestParam("email") boolean email,
                                      @RequestParam("intrst") boolean intrst) {
    CustomerEntity customerEntity = customerService.getById(id);

    CustomerResponse.CustomerResponseBuilder customerBuilder = Mapper.toCustomerBuilder(customerEntity);

    if (addr) {
      Set<AddressEntity> addressEntities = customerEntity.getAddresses();
      List<AddressResponse> addressResponses = Mapper.toAddressResponses(addressEntities);
      customerBuilder.addresses(addressResponses);
    }

    if (email) {
      EmailEntity entityEmail = customerEntity.getEmail();
      EmailResponse emailResponse = Mapper.toEmailResponse(entityEmail);
      customerBuilder.email(emailResponse);
    }

    if (intrst) {
      List<LookupResponse> interestResponses = customerEntity.getInterests().stream()
          .map(at -> new LookupResponse(at.getId(), at.getName(), at.getCode()))
          .toList();
      customerBuilder.interests(interestResponses);
    }

    return customerBuilder.build();
  }

  @PutMapping("/{id}")
  public boolean updateCustomerFirstName(@PathVariable Long id,
                                         @RequestParam("firstName") String firstName) {
    CustomerEntity customerEntity = customerService.getById(id);

    customerEntity.setFirstName(firstName);
    customerService.save(customerEntity);
    return true;
  }
}
