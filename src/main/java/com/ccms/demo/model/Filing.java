package com.ccms.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "filings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Filing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long filingId;

    @Column(name = "case_id")
    private Long caseId;

    @Column(name = "filing_date")
    private LocalDateTime filingDate = LocalDateTime.now();

    @Column(name = "filing_type")
    private String filingType;

    @Column(name = "filed_by_user_id")
    private Long filedByUserId;

    private String status;

    @Column(name = "fee_amount")
    private Double feeAmount;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "receipt_number")
    private String receiptNumber;

    @Column(name = "documents")
    private String documents;  // JSON or array of doc IDs
}