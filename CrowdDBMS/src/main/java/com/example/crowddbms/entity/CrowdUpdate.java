
package com.example.crowddbms.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CrowdUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long updateId;

    @ManyToOne
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    private int crowdCount;
    private LocalDateTime updatedAt;

    public CrowdUpdate() {}

    public CrowdUpdate(Location location, int crowdCount,
                       LocalDateTime updatedAt) {
        this.location = location;
        this.crowdCount = crowdCount;
        this.updatedAt = updatedAt;
    }

    public Long getUpdateId() {
        return updateId;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getCrowdCount() {
        return crowdCount;
    }

    public void setCrowdCount(int crowdCount) {
        this.crowdCount = crowdCount;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
