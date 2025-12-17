package com.ccms.demo.repository;

import com.ccms.demo.model.CourtCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaseRepository extends JpaRepository<CourtCase, Long> {
    // Custom queries from spec
    CourtCase findByCaseNumber(String caseNumber);
}