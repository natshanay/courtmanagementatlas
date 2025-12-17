package com.ccms.demo.service;

import com.ccms.demo.model.CourtCase;
import com.ccms.demo.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CaseService {
    @Autowired
    private CaseRepository caseRepository;

    public CourtCase createCase(CourtCase courtCase) {
        // Validation logic from spec
        return caseRepository.save(courtCase);
    }

    // Add methods for assign judge, seal, etc.
}