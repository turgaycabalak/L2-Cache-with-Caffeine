package com.local.caffeine.repository;


import com.local.caffeine.entity.CustomerEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

  //@EntityGraph(attributePaths = {"email", "addresses", "interests"})
  //@Query("SELECT c FROM CustomerEntity c WHERE c.id = :id")
  //Optional<CustomerEntity> findByIdWithDetails(@Param("id") Long id);

  //@QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
  //@Override
  //Optional<CustomerEntity> findById(Long id);
}
