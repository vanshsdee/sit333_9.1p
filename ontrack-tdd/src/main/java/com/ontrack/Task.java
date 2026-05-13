package com.ontrack;

/**
 * Represents a student task submission in OnTrack.
 */
public class Task {

    public enum Status {
        SUBMITTED,
        NEEDS_WORK,
        DISCUSS,
        COMPLETE
    }

    private String taskId;
    private String studentId;
    private String taskName;
    private Status status;
    private String feedback;

    public Task(String taskId, String studentId, String taskName, Status status) {
        if (taskId == null || taskId.trim().isEmpty()) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        }
        if (taskName == null || taskName.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be null or empty");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.taskId = taskId;
        this.studentId = studentId;
        this.taskName = taskName;
        this.status = status;
        this.feedback = "";
    }

    public String getTaskId()     { return taskId; }
    public String getStudentId()  { return studentId; }
    public String getTaskName()   { return taskName; }
    public Status getStatus()     { return status; }
    public String getFeedback()   { return feedback; }

    public void setStatus(Status status) {
        if (status == null) throw new IllegalArgumentException("Status cannot be null");
        this.status = status;
    }

    public void setFeedback(String feedback) {
        this.feedback = (feedback == null) ? "" : feedback;
    }

    @Override
    public String toString() {
        return "Task{taskId='" + taskId + "', studentId='" + studentId +
               "', taskName='" + taskName + "', status=" + status + "}";
    }
}
