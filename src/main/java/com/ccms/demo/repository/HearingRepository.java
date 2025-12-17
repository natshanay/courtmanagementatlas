package com.ccms.demo.repository;

import com.ccms.demo.model.Hearing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HearingRepository extends JpaRepository<Hearing, Long> {
}