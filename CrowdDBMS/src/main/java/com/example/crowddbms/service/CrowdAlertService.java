
package com.example.crowddbms.service;

import com.example.crowddbms.entity.CrowdAlert;
import com.example.crowddbms.entity.AlertStatus;
import com.example.crowddbms.repository.CrowdAlertRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CrowdAlertService {

    private final CrowdAlertRepository alertRepository;

    public CrowdAlertService(CrowdAlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public List<CrowdAlert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public CrowdAlert getAlertById(Long id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
    }

    public CrowdAlert updateAlertStatus(Long id, AlertStatus status) {
        CrowdAlert alert = getAlertById(id);
        alert.setStatus(status);
        return alertRepository.save(alert);
    }
}
