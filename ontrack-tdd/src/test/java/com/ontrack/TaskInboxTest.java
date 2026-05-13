package com.ontrack;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 * TDD Test Suite for TaskInbox.
 *
 * Test order reflects TDD Red-Green-Refactor cycles:
 *  Cycle 1 – Add and retrieve tasks
 *  Cycle 2 – Filter by student
 *  Cycle 3 – Filter by status
 *  Cycle 4 – Update task status
 *  Cycle 5 – Edge-case / validation
 */
public class TaskInboxTest {

    private TaskInbox inbox;
    private Task task1;
    private Task task2;
    private Task task3;

    @Before
    public void setUp() {
        inbox = new TaskInbox();
        task1 = new Task("T001", "S001", "Pass Task 1 – TDD", Task.Status.SUBMITTED);
        task2 = new Task("T002", "S001", "Pass Task 2 – CI",  Task.Status.NEEDS_WORK);
        task3 = new Task("T003", "S002", "Pass Task 1 – TDD", Task.Status.COMPLETE);
    }

    // =========================================================
    // Cycle 1: Add and retrieve tasks
    // =========================================================

    @Test
    public void testAddTask_InboxSizeIncreases() {
        inbox.addTask(task1);
        assertEquals(1, inbox.getTotalTaskCount());
    }

    @Test
    public void testAddMultipleTasks_InboxSizeCorrect() {
        inbox.addTask(task1);
        inbox.addTask(task2);
        inbox.addTask(task3);
        assertEquals(3, inbox.getTotalTaskCount());
    }

    @Test
    public void testGetTaskById_ReturnsCorrectTask() {
        inbox.addTask(task1);
        Task result = inbox.getTaskById("T001");
        assertNotNull(result);
        assertEquals("T001", result.getTaskId());
        assertEquals("Pass Task 1 – TDD", result.getTaskName());
    }

    @Test
    public void testGetTaskById_ReturnsNullWhenNotFound() {
        Task result = inbox.getTaskById("INVALID");
        assertNull(result);
    }

    // =========================================================
    // Cycle 2: Filter by student
    // =========================================================

    @Test
    public void testGetTasksForStudent_ReturnsOnlyStudentTasks() {
        inbox.addTask(task1);
        inbox.addTask(task2);
        inbox.addTask(task3);
        List<Task> result = inbox.getTasksForStudent("S001");
        assertEquals(2, result.size());
        for (Task t : result) {
            assertEquals("S001", t.getStudentId());
        }
    }

    @Test
    public void testGetTasksForStudent_ReturnsEmptyListWhenNoTasks() {
        List<Task> result = inbox.getTasksForStudent("S999");
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetTaskCountForStudent_CorrectCount() {
        inbox.addTask(task1);
        inbox.addTask(task2);
        inbox.addTask(task3);
        assertEquals(2, inbox.getTaskCountForStudent("S001"));
        assertEquals(1, inbox.getTaskCountForStudent("S002"));
    }

    // =========================================================
    // Cycle 3: Filter by status
    // =========================================================

    @Test
    public void testGetTasksByStatus_ReturnsMatchingTasks() {
        inbox.addTask(task1);
        inbox.addTask(task2);
        inbox.addTask(task3);
        List<Task> submitted = inbox.getTasksByStatus("S001", Task.Status.SUBMITTED);
        assertEquals(1, submitted.size());
        assertEquals("T001", submitted.get(0).getTaskId());
    }

    @Test
    public void testGetTasksByStatus_ReturnsEmptyWhenNoMatch() {
        inbox.addTask(task1);
        List<Task> result = inbox.getTasksByStatus("S001", Task.Status.COMPLETE);
        assertTrue(result.isEmpty());
    }

    // =========================================================
    // Cycle 4: Update task status
    // =========================================================

    @Test
    public void testUpdateTaskStatus_StatusChanges() {
        inbox.addTask(task1);
        boolean updated = inbox.updateTaskStatus("T001", Task.Status.COMPLETE);
        assertTrue(updated);
        assertEquals(Task.Status.COMPLETE, inbox.getTaskById("T001").getStatus());
    }

    @Test
    public void testUpdateTaskStatus_ReturnsFalseForUnknownTask() {
        boolean result = inbox.updateTaskStatus("INVALID", Task.Status.COMPLETE);
        assertFalse(result);
    }

    // =========================================================
    // Cycle 5: Validation / edge cases
    // =========================================================

    @Test(expected = IllegalArgumentException.class)
    public void testAddTask_NullTaskThrowsException() {
        inbox.addTask(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddTask_DuplicateIdThrowsException() {
        inbox.addTask(task1);
        Task duplicate = new Task("T001", "S002", "Duplicate", Task.Status.SUBMITTED);
        inbox.addTask(duplicate);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetTasksForStudent_NullIdThrowsException() {
        inbox.getTasksForStudent(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetTasksForStudent_EmptyIdThrowsException() {
        inbox.getTasksForStudent("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateTask_NullIdThrowsException() {
        new Task(null, "S001", "TaskName", Task.Status.SUBMITTED);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateTask_NullStatusThrowsException() {
        new Task("T010", "S001", "TaskName", null);
    }

    @Test
    public void testTaskFeedback_DefaultIsEmpty() {
        assertEquals("", task1.getFeedback());
    }

    @Test
    public void testTaskFeedback_CanBeSet() {
        task1.setFeedback("Good work, just fix the diagram.");
        assertEquals("Good work, just fix the diagram.", task1.getFeedback());
    }

    @Test
    public void testTaskFeedback_NullSetToEmpty() {
        task1.setFeedback(null);
        assertEquals("", task1.getFeedback());
    }
}
