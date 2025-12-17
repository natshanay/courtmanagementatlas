package com.ccms.demo.controller;

import com.ccms.demo.model.CourtCase;
import com.ccms.demo.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cases")
public class CaseController {
    @Autowired
    private CaseService caseService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ATTORNEY', 'PRO_SE_LITIGANT')")
    public CourtCase createCase(@RequestBody CourtCase courtCase) {
        return caseService.createCase(courtCase);
    }

    // Add GET /, GET /{caseNumber}, PUT /{caseNumber}, etc. as per spec
}