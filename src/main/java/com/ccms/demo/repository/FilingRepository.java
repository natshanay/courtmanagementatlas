package com.ccms.demo.repository;

import com.ccms.demo.model.Filing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilingRepository extends JpaRepository<Filing, Long> {
}