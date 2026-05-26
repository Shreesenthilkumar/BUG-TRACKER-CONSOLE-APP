package dao;

import models.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BugDAO extends JpaRepository<Bug, Long> {
    List<Bug> findBySeverity(String severity);
    List<Bug> findByStatus(String status);
}
