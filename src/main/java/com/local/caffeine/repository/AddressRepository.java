package com.local.caffeine.repository;

import java.util.List;

import jakarta.persistence.QueryHint;

import com.local.caffeine.entity.AddressEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.QueryHints;

public interface AddressRepository extends JpaRepository<AddressEntity, Long> {
  @QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
  List<AddressEntity> findByCustomer_Id(Long customerId);
}
