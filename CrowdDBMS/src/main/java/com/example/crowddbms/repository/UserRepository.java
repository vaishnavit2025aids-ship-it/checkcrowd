
package com.example.crowddbms.repository;

import com.example.crowddbms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
