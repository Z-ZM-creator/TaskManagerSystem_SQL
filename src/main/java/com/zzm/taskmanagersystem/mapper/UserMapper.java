package com.zzm.taskmanagersystem.mapper;

import com.zzm.taskmanagersystem.pojo.model.TaskModel;
import com.zzm.taskmanagersystem.pojo.model.UserModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    List<UserModel> selectAllUsers();

    int signUpUser(UserModel middleUser);

    Long selectUserByNameAndPassword(@Param("userName") String userName, @Param("password") String password);

    List<TaskModel> selectTaskMapByUserId(@Param("userId") Long userId);

    UserModel selectUserMostSave(@Param("userId") Long userId,
                                 @Param("userName") String userName,
                                 @Param("password") String password);

    int createNewTask(@Param("userId") Long userId, @Param("taskName") String taskName);

    List<TaskModel> queryAllTasks(@Param("userId") Long userId);

    TaskModel queryTaskByTaskId(@Param("taskId") String taskId, @Param("userId") Long userId);

    int updateTaskStatus(@Param("taskId") String taskId,
                         @Param("userId") Long userId,
                         @Param("status") TaskModel.TaskStatus status);

    int deleteTaskByTaskId(@Param("taskId") String taskId, @Param("userId") Long userId);

    int logOff(@Param("userId") Long userId);
}
