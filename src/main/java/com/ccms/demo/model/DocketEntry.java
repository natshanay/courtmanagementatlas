package com.ccms.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "docket_entries")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocketEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entryId;

    @Column(name = "case_id")
    private Long caseId;

    @Column(name = "entry_number")
    private Integer entryNumber;

    @Column(name = "entry_date")
    private LocalDateTime entryDate = LocalDateTime.now();

    @Column(name = "entry_text", nullable = false)
    private String entryText;

    @Column(name = "filed_by")
    private String filedBy;

    @Column(name = "document_ids")
    private Long[] documentIds;

    private Boolean publicEntry = true;
}