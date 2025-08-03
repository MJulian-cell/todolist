package com.todo.manager;
import com.todo.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String description) {
        Task task = new Task(nextId++, description);
        tasks.add(task);
        System.out.println("Task added: " + task);
    }
    public void removeTask(int id) {
        tasks.removeIf(task -> task.getId() == id);
        System.out.println("Task " + id + "removed. ");
    }
    public void markTaskCompleted(int id) {
        for (Task task: tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                System.out.println("Task " + id + " marked as completed.");
                return;
            }
        }
        System.out.println("Task not found.");
    }
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (Task task: tasks) {
                System.out.println(task);
            }
        }
    }
}
