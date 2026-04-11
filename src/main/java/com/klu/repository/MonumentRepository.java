package com.klu.repository;

import com.klu.entity.Monument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonumentRepository extends JpaRepository<Monument, Long> {
    List<Monument> findByStatus(String status);
}