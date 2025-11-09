package com.local.caffeine.repository;

import com.local.caffeine.entity.CustomerTypeEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerTypeRepository extends JpaRepository<CustomerTypeEntity, Long> {
}
