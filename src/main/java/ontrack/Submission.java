package ontrack;

public class Submission {

    private String studentId;
    private String taskId;
    private boolean submitted;
    private boolean reviewed;
    private boolean changesRequired;
    private boolean completed;

    public Submission(String studentId, String taskId, boolean submitted,
                      boolean reviewed, boolean changesRequired, boolean completed) {
        this.studentId = studentId;
        this.taskId = taskId;
        this.submitted = submitted;
        this.reviewed = reviewed;
        this.changesRequired = changesRequired;
        this.completed = completed;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getTaskId() {
        return taskId;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public boolean isReviewed() {
        return reviewed;
    }

    public boolean isChangesRequired() {
        return changesRequired;
    }

    public boolean isCompleted() {
        return completed;
    }
}