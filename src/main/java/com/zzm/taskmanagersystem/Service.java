package com.zzm.taskmanagersystem;

import com.zzm.taskmanagersystem.mapper.UserMapper;
import com.zzm.taskmanagersystem.pojo.model.TaskModel;
import com.zzm.taskmanagersystem.pojo.model.UserModel;
import com.zzm.taskmanagersystem.result.ServiceResult;
import com.zzm.taskmanagersystem.util.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;

public class Service {
    private final HashMap<Long, UserModel> userMap = new HashMap<>();
    private final HashMap<String, TaskModel> currentTaskMap = new HashMap<>();
    private static Long currentId;

    public ServiceResult signUp(String userName, String password) {
        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserModel middleNewUser = new UserModel(userName, password);
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            int count = userMapper.signUpUser(middleNewUser);
            if (count == 1) {
                userMap.put(middleNewUser.getUserId(), middleNewUser);
                return ServiceResult.success("Sign up successfully!");
            }
            return ServiceResult.systemError("Sign up failed", null);
        } catch (Exception e) {
            return ServiceResult.systemError("Sign up failed", e);
        }
    }

    public ServiceResult signIn(String userName, String password) {
        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            Long userId = userMapper.selectUserByNameAndPassword(userName, password);
            if (userId == null) {
                return ServiceResult.userError("Sign in failed!");
            }
            currentId = userId;
            return ServiceResult.success("Sign in successfully!");
        } catch (Exception e) {
            return ServiceResult.systemError("Sign in failed", e);
        }
    }

    public ServiceResult createTask(String taskName) {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            int count = userMapper.createNewTask(currentId, taskName);
            if (count > 0) {
                return ServiceResult.success("Task created");
            }
            return ServiceResult.systemError("Task create failed", null);
        } catch (Exception e) {
            return ServiceResult.systemError("Task create failed", e);
        }
    }

    public ServiceResult queryAllTask() {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            List<TaskModel> tasks = userMapper.queryAllTasks(currentId);
            StringBuilder message = new StringBuilder();
            for (TaskModel task : tasks) {
                currentTaskMap.put(task.getTaskId(), task);
                message.append("task{").append(task).append("}").append(System.lineSeparator());
            }
            if (message.length() == 0) {
                return ServiceResult.success("No tasks");
            }
            return ServiceResult.success(message.toString().trim());
        } catch (Exception e) {
            return ServiceResult.systemError("Query tasks failed", e);
        }
    }

    public ServiceResult queryTaskById(String taskId) {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            TaskModel queryTask = userMapper.queryTaskByTaskId(taskId, currentId);
            if (queryTask != null) {
                return ServiceResult.success("task{" + queryTask + "}");
            }
            return ServiceResult.userError("Task not found");
        } catch (Exception e) {
            return ServiceResult.systemError("Query task failed", e);
        }
    }

    public ServiceResult startTask(String taskId) {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            TaskModel task = userMapper.queryTaskByTaskId(taskId, currentId);
            if (task == null) {
                return ServiceResult.userError("Task not found");
            }
            if (task.getStatus() != TaskModel.TaskStatus.TO_DO) {
                return ServiceResult.userError("Unallowed operation");
            }

            int count = userMapper.updateTaskStatus(taskId, currentId, TaskModel.TaskStatus.IN_PROGRESS);
            if (count > 0) {
                return ServiceResult.success("Task started");
            }
            return ServiceResult.userError("Task not found");
        } catch (Exception e) {
            return ServiceResult.systemError("Start task failed", e);
        }
    }

    public ServiceResult finishTask(String taskId) {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            TaskModel task = userMapper.queryTaskByTaskId(taskId, currentId);
            if (task == null) {
                return ServiceResult.userError("Task not found");
            }
            if (task.getStatus() != TaskModel.TaskStatus.IN_PROGRESS) {
                return ServiceResult.userError("Unallowed operation");
            }

            int count = userMapper.updateTaskStatus(taskId, currentId, TaskModel.TaskStatus.DONE);
            if (count > 0) {
                return ServiceResult.success("Task finished");
            }
            return ServiceResult.userError("Task not found");
        } catch (Exception e) {
            return ServiceResult.systemError("Finish task failed", e);
        }
    }

    public ServiceResult deleteTask(String taskId) {
        if (!isSignedIn()) {
            return ServiceResult.userError("Please sign in first");
        }

        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            TaskModel task = userMapper.queryTaskByTaskId(taskId, currentId);
            if (task == null) {
                return ServiceResult.userError("Task not found");
            }

            int count = userMapper.deleteTaskByTaskId(taskId, currentId);
            if (count > 0) {
                currentTaskMap.remove(taskId);
                return ServiceResult.success("Task deleted");
            }
            return ServiceResult.userError("Task not found");
        } catch (Exception e) {
            return ServiceResult.systemError("Delete task failed", e);
        }
    }

    public ServiceResult logOff(Long userId, String userName, String password) {
        try (SqlSession sqlSession = SqlSessionFactoryUtils.getSqlSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            UserModel user = userMapper.selectUserMostSave(userId, userName, password);
            if (user == null) {
                return ServiceResult.userError("User not found");
            }

            int count = userMapper.logOff(userId);
            if (count > 0) {
                userMap.remove(userId);
                if (userId.equals(currentId)) {
                    currentId = null;
                    currentTaskMap.clear();
                }
                return ServiceResult.success("User logged off");
            }
            return ServiceResult.userError("User not found");
        } catch (Exception e) {
            return ServiceResult.systemError("Log off failed", e);
        }
    }

    private boolean isSignedIn() {
        return currentId != null;
    }
}
