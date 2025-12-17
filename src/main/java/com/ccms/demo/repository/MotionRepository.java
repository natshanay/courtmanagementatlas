package com.ccms.demo.repository;

import com.ccms.demo.model.Motion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotionRepository extends JpaRepository<Motion, Long> {
}