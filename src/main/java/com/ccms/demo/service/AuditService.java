package com.ccms.demo.service;

import com.ccms.demo.model.AuditLog;
import com.ccms.demo.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    @Autowired
    private AuditLogRepository auditLogRepository;

    public void logAction(Long userId, String action, Long caseId, String details) {
        AuditLog log = AuditLog.builder()
                .userId(userId)
                .action(action)
                .caseId(caseId)
                .details(details)
                .ipAddress("get from request")  // Add IP from HttpServletRequest
                .build();
        auditLogRepository.save(log);
    }
}