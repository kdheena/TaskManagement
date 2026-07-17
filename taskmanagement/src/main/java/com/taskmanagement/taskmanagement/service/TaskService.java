

package com.taskmanagement.taskmanagement.service;

import com.taskmanagement.taskmanagement.model.Task;

import java.util.List;

public interface TaskService {

    Task saveTask(Task task);

    List<Task> getAllTasks();

}