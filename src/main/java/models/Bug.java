package models;

import jakarta.persistence.Entity;

@Entity
public class Bug extends Issue {

    private String severity;
    private String stepsToReproduce;

    public Bug() {}

    public Bug(String title, String description, String status, String severity, String stepsToReproduce) {
        super(title, description, status);
        this.severity = severity;
        this.stepsToReproduce = stepsToReproduce;
    }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public String getStepsToReproduce() { return stepsToReproduce; }
    public void setStepsToReproduce(String stepsToReproduce) { this.stepsToReproduce = stepsToReproduce; }
}
