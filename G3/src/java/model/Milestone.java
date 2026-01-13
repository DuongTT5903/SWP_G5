package model;

import java.sql.Timestamp;

public class Milestone {
    private int milestoneId;
    private int classId;
    private int assignmentId;
    private String description;
    private String status;
    private Timestamp startIn;
    private Timestamp deadline;
    private String milestoneName; // Populated from subject_setting.name

    public Milestone() {
    }

    public Milestone(int milestoneId, String milestoneName) {
        this.milestoneId = milestoneId;
        this.milestoneName = milestoneName;
    }

    public Milestone(int milestoneId, int classId, int assignmentId, String description, String status, Timestamp startIn, Timestamp deadline, String milestoneName) {
        this.milestoneId = milestoneId;
        this.classId = classId;
        this.assignmentId = assignmentId;
        this.description = description;
        this.status = status;
        this.startIn = startIn;
        this.deadline = deadline;
        this.milestoneName = milestoneName;
    }

    public int getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(int milestoneId) {
        this.milestoneId = milestoneId;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getStartIn() {
        return startIn;
    }

    public void setStartIn(Timestamp startIn) {
        this.startIn = startIn;
    }

    public Timestamp getDeadline() {
        return deadline;
    }

    public void setDeadline(Timestamp deadline) {
        this.deadline = deadline;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }
}