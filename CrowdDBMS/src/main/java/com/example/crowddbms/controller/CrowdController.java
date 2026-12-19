
package com.example.crowddbms.controller;

import com.example.crowddbms.entity.Location;
import com.example.crowddbms.entity.CrowdAlert;
import com.example.crowddbms.service.CrowdService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CrowdController {

    private final CrowdService crowdService;

    public CrowdController(CrowdService crowdService) {
        this.crowdService = crowdService;
    }

    @GetMapping("/locations")
    public List<Location> getLocations() {
        return crowdService.getAllLocations();
    }

    @PostMapping("/locations")
    public Location addLocation(@RequestBody Location location) {
        return crowdService.addLocation(location);
    }

    @PutMapping("/locations/{id}/crowd")
    public Location updateCrowd(@PathVariable Long id,
                                @RequestParam int count) {
        return crowdService.updateCrowd(id, count);
    }

    @GetMapping("/alerts")
    public List<CrowdAlert> getAlerts() {
        return crowdService.getAllAlerts();
    }
}
