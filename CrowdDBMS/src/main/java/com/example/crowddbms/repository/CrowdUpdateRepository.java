
package com.example.crowddbms.repository;

import com.example.crowddbms.entity.CrowdUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CrowdUpdateRepository
        extends JpaRepository<CrowdUpdate, Long> {

    List<CrowdUpdate> findByLocationLocationIdOrderByUpdatedAtDesc(
            Long locationId);
}
