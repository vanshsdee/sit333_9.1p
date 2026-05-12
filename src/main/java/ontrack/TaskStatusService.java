package ontrack;

public class TaskStatusService {

    public TaskStatus checkStatus(String studentId, String taskId, Submission submission) {
        return TaskStatus.NOT_SUBMITTED;
    }
}