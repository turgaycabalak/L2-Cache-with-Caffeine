package com.local.caffeine.repository;

import com.local.caffeine.entity.EmailEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<EmailEntity, Long> {
}
