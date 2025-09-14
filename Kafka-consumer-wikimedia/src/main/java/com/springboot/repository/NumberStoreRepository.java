package com.springboot.repository;

import com.springboot.entity.NumberStore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NumberStoreRepository extends JpaRepository<NumberStore, Long> {
}