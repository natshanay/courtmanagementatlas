package com.ccms.demo.repository;

import com.ccms.demo.model.DocketEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocketEntryRepository extends JpaRepository<DocketEntry, Long> {
}