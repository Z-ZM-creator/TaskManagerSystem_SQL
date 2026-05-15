package com.zzm.taskmanagersystem.pojo.model;

import java.util.HashMap;

public class UserModel {
    private static long nextId = 0L;
    private String userName;
    private Long userId;
    private String password;
    private HashMap<String, TaskModel> taskMap;

    public UserModel() {
        this.taskMap = new HashMap<>();
    }

    public UserModel(String userName, String password) {
        this.userName = userName;
        this.password = password;
        this.taskMap = new HashMap<>();
    }

    public UserModel(Long userId, String userName, String password) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.taskMap = new HashMap<>();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public HashMap<String, TaskModel> getTaskMap() {
        return taskMap;
    }

    public void setTaskMap(HashMap<String, TaskModel> taskMap) {
        this.taskMap = taskMap;
    }

    public static long getNextId() {
        return nextId;
    }

    public static void setNextId(long nextId) {
        UserModel.nextId = nextId;
    }

    @Override
    public String toString() {
        return "UserName:" + userName + " UserID:" + userId;
    }
}
