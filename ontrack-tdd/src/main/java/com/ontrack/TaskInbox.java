package com.ontrack;
import java.util.*;

public class TaskInbox {
    private List<Task> tasks = new ArrayList<>();
    public void addTask(Task task) { throw new UnsupportedOperationException(); }
    public List<Task> getTasksForStudent(String id) { throw new UnsupportedOperationException(); }
    public List<Task> getTasksByStatus(String id, Task.Status s) { throw new UnsupportedOperationException(); }
    public Task getTaskById(String id) { throw new UnsupportedOperationException(); }
    public boolean updateTaskStatus(String id, Task.Status s) { throw new UnsupportedOperationException(); }
    public int getTotalTaskCount() { throw new UnsupportedOperationException(); }
    public int getTaskCountForStudent(String id) { throw new UnsupportedOperationException(); }
}

//package com.ontrack;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
///**
// * TaskInbox manages submitted tasks for students on OnTrack.
// * It allows retrieving, filtering, and updating tasks by student.
// */
//public class TaskInbox {
//
//    private List<Task> tasks;
//
//    public TaskInbox() {
//        this.tasks = new ArrayList<>();
//    }
//
//    /**
//     * Adds a task to the inbox.
//     * @throws IllegalArgumentException if task is null or taskId already exists
//     */
//    public void addTask(Task task) {
//        if (task == null) {
//            throw new IllegalArgumentException("Task cannot be null");
//        }
//        for (Task t : tasks) {
//            if (t.getTaskId().equals(task.getTaskId())) {
//                throw new IllegalArgumentException("Task with ID " + task.getTaskId() + " already exists");
//            }
//        }
//        tasks.add(task);
//    }
//
//    /**
//     * Returns all tasks submitted by a given student.
//     * @throws IllegalArgumentException if studentId is null or empty
//     */
//    public List<Task> getTasksForStudent(String studentId) {
//        if (studentId == null || studentId.trim().isEmpty()) {
//            throw new IllegalArgumentException("Student ID cannot be null or empty");
//        }
//        return tasks.stream()
//                .filter(t -> t.getStudentId().equals(studentId))
//                .collect(Collectors.toList());
//    }
//
//    /**
//     * Returns tasks for a student filtered by status.
//     */
//    public List<Task> getTasksByStatus(String studentId, Task.Status status) {
//        if (studentId == null || studentId.trim().isEmpty()) {
//            throw new IllegalArgumentException("Student ID cannot be null or empty");
//        }
//        if (status == null) {
//            throw new IllegalArgumentException("Status cannot be null");
//        }
//        return tasks.stream()
//                .filter(t -> t.getStudentId().equals(studentId) && t.getStatus() == status)
//                .collect(Collectors.toList());
//    }
//
//    /**
//     * Retrieves a task by its ID.
//     * @return the Task or null if not found
//     */
//    public Task getTaskById(String taskId) {
//        if (taskId == null || taskId.trim().isEmpty()) {
//            throw new IllegalArgumentException("Task ID cannot be null or empty");
//        }
//        return tasks.stream()
//                .filter(t -> t.getTaskId().equals(taskId))
//                .findFirst()
//                .orElse(null);
//    }
//
//    /**
//     * Updates the status of a task.
//     * @return true if updated, false if task not found
//     */
//    public boolean updateTaskStatus(String taskId, Task.Status newStatus) {
//        if (taskId == null || taskId.trim().isEmpty()) {
//            throw new IllegalArgumentException("Task ID cannot be null or empty");
//        }
//        if (newStatus == null) {
//            throw new IllegalArgumentException("Status cannot be null");
//        }
//        Task task = getTaskById(taskId);
//        if (task == null) return false;
//        task.setStatus(newStatus);
//        return true;
//    }
//
//    /**
//     * Returns the total number of tasks in the inbox.
//     */
//    public int getTotalTaskCount() {
//        return tasks.size();
//    }
//
//    /**
//     * Returns the number of tasks for a given student.
//     */
//    public int getTaskCountForStudent(String studentId) {
//        return getTasksForStudent(studentId).size();
//    }
//}
