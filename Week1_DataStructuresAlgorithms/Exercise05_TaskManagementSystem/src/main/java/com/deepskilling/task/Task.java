package com.deepskilling.task;

public class Task {
    private final int taskId;
    private final String taskName;
    private String status;
    Task next; // package-private for the list
    public Task(int taskId, String taskName, String status) {
        this.taskId = taskId; this.taskName = taskName; this.status = status;
    }
    public int getTaskId() { return taskId; }
    public String getTaskName() { return taskName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    @Override public String toString() { return String.format("Task{%d, %s, %s}", taskId, taskName, status); }
}
