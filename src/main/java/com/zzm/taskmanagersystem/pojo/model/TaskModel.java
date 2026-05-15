package com.zzm.taskmanagersystem.pojo.model;

public class TaskModel {
    public enum TaskStatus {
        TO_DO,
        IN_PROGRESS,
        DONE
    }

    public enum TaskResult {
        SUCCESS,
        TASK_NOT_FOUND,
        INVALID_STATUS_TRANSITION,
        DUPLICATE_ID,
        ILLEGAL_ARGUMENT
    }

    private static long nextId = 0L;
    private String taskId;
    private String taskName;
    private TaskStatus status;

    public TaskModel() {
    }

    public TaskModel(String taskName) {
        this.taskId = String.format("%010d", nextId++);
        this.taskName = taskName;
        this.status = TaskStatus.TO_DO;
    }

    public TaskModel(String taskId, String taskName, TaskStatus status) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.status = status;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public static void setNextId(long id) {
        nextId = id;
    }

    @Override
    public String toString() {
        return "TaskID:" + taskId + " TaskName:" + taskName + " Status:" + status;
    }
}
