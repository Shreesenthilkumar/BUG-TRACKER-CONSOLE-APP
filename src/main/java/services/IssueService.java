package services;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import dao.BugDAO;
import exceptions.EmptyTitleException;
import exceptions.InvalidSeverityException;
import models.Bug; 

@Service
public class IssueService {

    private static final List<String> VALID_SEVERITIES = Arrays.asList("LOW", "MEDIUM", "HIGH", "CRITICAL");

    private final BugDAO bugDAO;

    public IssueService(BugDAO bugDAO) {
        this.bugDAO = bugDAO;
    }

    public Bug createBug(Bug bug) {
        if (bug.getTitle() == null || bug.getTitle().isBlank()) {
            throw new EmptyTitleException();
        }
        if (!VALID_SEVERITIES.contains(bug.getSeverity().toUpperCase())) {
            throw new InvalidSeverityException(bug.getSeverity());
        }
        return bugDAO.save(bug);
    }

    public List<Bug> getAllBugs() {
        return bugDAO.findAll();
    }

    public Optional<Bug> getBugById(Long id) {
        return bugDAO.findById(id);
    }

    public void deleteBug(Long id) {
        bugDAO.deleteById(id);
    }
}
