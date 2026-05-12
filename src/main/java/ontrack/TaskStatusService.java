package ontrack;

public class TaskStatusService {

    public TaskStatus checkStatus(String studentId, String taskId, Submission submission) {

        validateInput(studentId, "Student ID");
        validateInput(taskId, "Task ID");

        if (submission == null) {
            return TaskStatus.NOT_SUBMITTED;
        }

        if (!studentId.equals(submission.getStudentId())) {
            throw new IllegalArgumentException("Submission does not belong to the given student.");
        }

        if (!taskId.equals(submission.getTaskId())) {
            throw new IllegalArgumentException("Submission does not match the given task.");
        }

        if (!submission.isSubmitted()) {
            return TaskStatus.NOT_SUBMITTED;
        }

        if (submission.isCompleted()) {
            return TaskStatus.COMPLETED;
        }

        if (submission.isReviewed() && submission.isChangesRequired()) {
            return TaskStatus.NEEDS_RESUBMISSION;
        }

        return TaskStatus.SUBMITTED;
    }

    private void validateInput(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }
}