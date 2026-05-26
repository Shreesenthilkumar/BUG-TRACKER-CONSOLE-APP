package models;

import jakarta.persistence.Entity;

@Entity
public class Task extends Issue {

    private String priority;
    private String dueDate;

    public Task() {}

    public Task(String title, String description, String status, String priority, String dueDate) {
        super(title, description, status);
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
}
