
package com.example.crowddbms.service;

import com.example.crowddbms.entity.Location;
import com.example.crowddbms.entity.CrowdLevel;
import com.example.crowddbms.entity.CrowdAlert;
import com.example.crowddbms.entity.CrowdUpdate;
import com.example.crowddbms.entity.AlertStatus;
import com.example.crowddbms.repository.LocationRepository;
import com.example.crowddbms.repository.CrowdAlertRepository;
import com.example.crowddbms.repository.CrowdUpdateRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CrowdService {

    private final LocationRepository locationRepository;
    private final CrowdAlertRepository alertRepository;
    private final CrowdUpdateRepository historyRepository;

    public CrowdService(
            LocationRepository locationRepository,
            CrowdAlertRepository alertRepository,
            CrowdUpdateRepository historyRepository) {
        this.locationRepository = locationRepository;
        this.alertRepository = alertRepository;
        this.historyRepository = historyRepository;
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location addLocation(Location location) {
        if (location.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero");
        }

        if (location.getCurrentCrowdCount() < 0 ||
                location.getCurrentCrowdCount() > location.getCapacity()) {
            throw new IllegalArgumentException("Invalid crowd count");
        }

        location.setLastUpdated(LocalDateTime.now());
        location.setCrowdLevel(calculateLevel(
                location.getCurrentCrowdCount(), location.getCapacity()));

        Location saved = locationRepository.save(location);

        saveHistory(saved, saved.getCurrentCrowdCount());
        createAlertIfNeeded(saved);

        return saved;
    }

    public Location updateCrowd(Long id, int count) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Location not found"));

        if (count < 0 || count > location.getCapacity()) {
            throw new IllegalArgumentException(
                    "Crowd count must be between 0 and capacity");
        }

        location.setCurrentCrowdCount(count);
        location.setCrowdLevel(
                calculateLevel(count, location.getCapacity()));
        location.setLastUpdated(LocalDateTime.now());

        Location saved = locationRepository.save(location);

        saveHistory(saved, count);
        createAlertIfNeeded(saved);

        return saved;
    }

    private void saveHistory(Location location, int count) {
        CrowdUpdate update = new CrowdUpdate(
                location, count, LocalDateTime.now());
        historyRepository.save(update);
    }

    private void createAlertIfNeeded(Location location) {
        CrowdLevel level = location.getCrowdLevel();

        if (level == CrowdLevel.HIGH ||
                level == CrowdLevel.CRITICAL) {
            CrowdAlert alert = new CrowdAlert(
                    location,
                    "Crowd level is " + level + " at "
                            + location.getLocationName(),
                    LocalDateTime.now(),
                    level,
                    AlertStatus.ACTIVE);

            alertRepository.save(alert);
        }
    }

    public List<CrowdAlert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public CrowdLevel calculateLevel(int count, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero");
        }

        double percentage = (double) count / capacity * 100;

        if (percentage < 30) return CrowdLevel.LOW;
        if (percentage < 60) return CrowdLevel.MODERATE;
        if (percentage < 85) return CrowdLevel.HIGH;
        return CrowdLevel.CRITICAL;
    }
}
