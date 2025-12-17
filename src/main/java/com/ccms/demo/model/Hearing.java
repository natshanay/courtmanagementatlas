package com.ccms.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "hearings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hearing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hearingId;

    @Column(name = "case_id")
    private Long caseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "hearing_type", nullable = false)
    private HearingType hearingType;

    @Column(name = "hearing_date", nullable = false)
    private LocalDate hearingDate;

    @Column(name = "hearing_time", nullable = false)
    private LocalTime hearingTime;

    private String courtroom;

    @Column(name = "judge_id")
    private Long judgeId;

    private String status;

    private String minutes;

    @Column(name = "transcript_id")
    private Long transcriptId;

    @Column(name = "zoom_link")
    private String zoomLink;
}