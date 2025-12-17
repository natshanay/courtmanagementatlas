package com.ccms.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourtCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long caseId;

    @Column(name = "case_number", unique = true, nullable = false)
    private String caseNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "case_type", nullable = false)
    private CaseType caseType;

    @Enumerated(EnumType.STRING)
    @Column(name = "case_status")
    private CaseStatus caseStatus = CaseStatus.FILED;

    @Column(name = "filing_date", nullable = false)
    private LocalDate filingDate;

    private String jurisdiction;

    @Column(name = "court_id")
    private Long courtId;

    @Column(name = "assigned_judge_id")
    private Long assignedJudgeId;

    @Column(name = "plaintiff_attorney_id")
    private Long plaintiffAttorneyId;

    @Column(name = "defendant_attorney_id")
    private Long defendantAttorneyId;

    @Column(name = "case_title", nullable = false)
    private String caseTitle;

    @Column(name = "nature_of_suit")
    private String natureOfSuit;

    @Column(name = "cause_of_action")
    private String causeOfAction;

    @Column(name = "jury_demand")
    private Boolean juryDemand = false;

    private Boolean sealed = false;

    @Column(name = "closed_date")
    private LocalDate closedDate;

    @Column(name = "appeal_from")
    private String appealFrom;

    @Column(name = "related_case_numbers")
    private String[] relatedCaseNumbers;

    @Column(columnDefinition = "jsonb")
    private String metadata;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
}