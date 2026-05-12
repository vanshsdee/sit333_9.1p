package ontrack;

import org.junit.Assert;
import org.junit.Test;

public class TaskStatusServiceTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225142492";
        Assert.assertNotNull("Student ID should not be null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Aruj Punia";
        Assert.assertNotNull("Student name should not be null", studentName);
    }

    @Test
    public void testNoSubmissionReturnsNotSubmitted() {
        TaskStatusService service = new TaskStatusService();

        TaskStatus status = service.checkStatus("225142492", "8.1P", null);

        Assert.assertEquals(TaskStatus.NOT_SUBMITTED, status);
    }

    @Test
    public void testSubmittedButNotReviewedReturnsSubmitted() {
        TaskStatusService service = new TaskStatusService();

        Submission submission = new Submission("225142492", "8.1P", true, false, false, false);

        TaskStatus status = service.checkStatus("225142492", "8.1P", submission);

        Assert.assertEquals(TaskStatus.SUBMITTED, status);
    }

    @Test
    public void testReviewedAndNeedsChangesReturnsNeedsResubmission() {
        TaskStatusService service = new TaskStatusService();

        Submission submission = new Submission("225142492", "8.1P", true, true, true, false);

        TaskStatus status = service.checkStatus("225142492", "8.1P", submission);

        Assert.assertEquals(TaskStatus.NEEDS_RESUBMISSION, status);
    }

    @Test
    public void testReviewedAndCompletedReturnsCompleted() {
        TaskStatusService service = new TaskStatusService();

        Submission submission = new Submission("225142492", "8.1P", true, true, false, true);

        TaskStatus status = service.checkStatus("225142492", "8.1P", submission);

        Assert.assertEquals(TaskStatus.COMPLETED, status);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyStudentIdThrowsException() {
        TaskStatusService service = new TaskStatusService();

        service.checkStatus("", "8.1P", null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyTaskIdThrowsException() {
        TaskStatusService service = new TaskStatusService();

        service.checkStatus("225142492", "", null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWrongStudentSubmissionThrowsException() {
        TaskStatusService service = new TaskStatusService();

        Submission submission = new Submission("999999999", "8.1P", true, false, false, false);

        service.checkStatus("225142492", "8.1P", submission);
    }
}