
package com.example.crowddbms.repository;

import com.example.crowddbms.entity.CrowdAlert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrowdAlertRepository extends JpaRepository<CrowdAlert, Long> {
}
