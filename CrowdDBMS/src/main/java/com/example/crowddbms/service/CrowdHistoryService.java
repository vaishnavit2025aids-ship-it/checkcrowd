
package com.example.crowddbms.service;

import com.example.crowddbms.entity.CrowdUpdate;
import com.example.crowddbms.repository.CrowdUpdateRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CrowdHistoryService {

    private final CrowdUpdateRepository repository;

    public CrowdHistoryService(CrowdUpdateRepository repository) {
        this.repository = repository;
    }

    public List<CrowdUpdate> getHistory(Long locationId) {
        return repository
                .findByLocationLocationIdOrderByUpdatedAtDesc(locationId);
    }
}
