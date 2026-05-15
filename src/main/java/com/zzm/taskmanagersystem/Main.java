package com.zzm.taskmanagersystem;

import com.zzm.taskmanagersystem.result.ServiceResult;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Service service = new Service();
        while (true) {
            System.out.println("Welcome use Task Manager System(2.0)");
            System.out.println("1.Sign up");
            System.out.println("2.Sign in");
            System.out.println("3.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    signUpInteraction(service, sc);
                    break;
                case 2:
                    signInInteraction(service, sc);
                    break;
                case 3:
                    System.out.println("Bye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    public static void signUpInteraction(Service service, Scanner sc) {
        System.out.println("Please input your username:");
        String username = sc.next();
        System.out.println("Please input your password:");
        String password = sc.next();
        ServiceResult result = service.signUp(username, password);
        handleServiceResult(result);
    }

    public static void signInInteraction(Service service, Scanner sc) {
        System.out.println("Please input your username:");
        String username = sc.next();
        System.out.println("Please input your password:");
        String password = sc.next();
        ServiceResult result = service.signIn(username, password);
        handleServiceResult(result);
        if (result.isSuccess()) {
            secondMenu(service, sc);
        }
    }

    public static void secondMenu(Service service, Scanner sc) {
        int choice;
        System.out.println("Choose your selection");
        System.out.println("1.Create task");
        System.out.println("2.Query all tasks");
        System.out.println("3.Query task by id");
        System.out.println("4.Start task");
        System.out.println("5.Finish task");
        System.out.println("6.Delete task");
        System.out.println("7.Log off");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                createTaskInteraction(service, sc);
                break;
            case 2:
                queryAllTaskInteraction(service, sc);
                break;
            case 3:
                queryTaskByIdInteraction(service, sc);
                break;
            case 4:
                startTaskInteraction(service, sc);
                break;
            case 5:
                finishTaskInteraction(service, sc);
                break;
            case 6:
                deleteTaskInteraction(service, sc);
                break;
            case 7:
                logOffInteraction(service, sc);
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }

    public static void createTaskInteraction(Service service, Scanner sc) {
        System.out.println("Please input task name:");
        String taskName = sc.next();
        ServiceResult result = service.createTask(taskName);
        handleServiceResult(result);
    }

    public static void queryAllTaskInteraction(Service service, Scanner sc) {
        ServiceResult result = service.queryAllTask();
        handleServiceResult(result);
    }

    public static void queryTaskByIdInteraction(Service service, Scanner sc) {
        System.out.println("Please input task id:");
        String taskId = sc.next();
        ServiceResult result = service.queryTaskById(taskId);
        handleServiceResult(result);
    }

    public static void startTaskInteraction(Service service, Scanner sc) {
        System.out.println("Please input task id:");
        String taskId = sc.next();
        ServiceResult result = service.startTask(taskId);
        handleServiceResult(result);
    }

    public static void finishTaskInteraction(Service service, Scanner sc) {
        System.out.println("Please input task id:");
        String taskId = sc.next();
        ServiceResult result = service.finishTask(taskId);
        handleServiceResult(result);
    }

    public static void deleteTaskInteraction(Service service, Scanner sc) {
        System.out.println("Please input task id:");
        String taskId = sc.next();
        ServiceResult result = service.deleteTask(taskId);
        handleServiceResult(result);
    }

    public static void logOffInteraction(Service service, Scanner sc) {
        System.out.println("Please input your user id:");
        Long userId = sc.nextLong();
        System.out.println("Please input your username:");
        String userName = sc.next();
        System.out.println("Please input your password:");
        String password = sc.next();
        ServiceResult result = service.logOff(userId, userName, password);
        handleServiceResult(result);
    }

    private static void handleServiceResult(ServiceResult result) {
        if (result.isSystemError()) {
            System.out.println("System running ERROR");
            return;
        }
        System.out.println(result.getMessage());
    }
}
