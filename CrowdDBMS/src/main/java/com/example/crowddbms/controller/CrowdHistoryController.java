
package com.example.crowddbms.controller;

import com.example.crowddbms.entity.CrowdUpdate;
import com.example.crowddbms.service.CrowdHistoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/history")
public class CrowdHistoryController {

    private final CrowdHistoryService historyService;

    public CrowdHistoryController(CrowdHistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping("/{locationId}")
    public List<CrowdUpdate> getHistory(
            @PathVariable Long locationId) {
        return historyService.getHistory(locationId);
    }
}
