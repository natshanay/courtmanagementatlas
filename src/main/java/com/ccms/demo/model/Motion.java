package com.ccms.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "motions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Motion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long motionId;

    @Column(name = "case_id")
    private Long caseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "motion_type", nullable = false)
    private MotionType motionType;

    @Column(name = "filed_date")
    private LocalDate filedDate;

    @Column(name = "filed_by")
    private Long filedBy;

    @Column(name = "hearing_date")
    private LocalDate hearingDate;

    private String ruling;

    @Column(name = "ruling_date")
    private LocalDate rulingDate;

    @Column(name = "order_id")
    private Long orderId;
}