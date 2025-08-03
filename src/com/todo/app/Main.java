package com.todo.app;
import com.todo.manager.TaskManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int choice;
        do {
            System.out.println("\n----------TO-DO LIST ----");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. List Tasks");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    String describe = scanner.nextLine();
                    manager.addTask(describe);
                    break;
                case 2:
                    System.out.print("Enter task ID to remove: ");
                    int removeId = scanner.nextInt();
                    manager.removeTask(removeId);
                    break;
                case 3:
                    System.out.print("Enter task ID to mark completed: ");
                    int completeId = scanner.nextInt();
                    manager.markTaskCompleted(completeId);
                case 4:
                    manager.listTasks();
                    break;
                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 5);

        scanner.close();
        }

    }
