package com.madafakadib.todoapplication.mapper;

import com.madafakadib.todoapplication.dto.NewTaskDto;
import com.madafakadib.todoapplication.dto.TaskDto;
import com.madafakadib.todoapplication.entity.Status;
import com.madafakadib.todoapplication.entity.Task;

public class Mapper {
    public static Task toTask (TaskDto taskDto) {
        Task task = new Task();
        task.setId(taskDto.getId());
        task.setName(taskDto.getName());
        task.setDescription(taskDto.getDescription());
        task.setStatus(taskDto.getStatus());
        return task;
    }

    public static Task toTask (NewTaskDto newTaskDto) {
        Task task = new Task();
        task.setName(newTaskDto.getName());
        task.setDescription(newTaskDto.getDescription());
        task.setStatus(Status.NEW);
        return task;
    }

    public static TaskDto toTaskDto(Task task) {
        TaskDto taskDto = new TaskDto();
        taskDto.setId(task.getId());
        taskDto.setName(task.getName());
        taskDto.setDescription(task.getDescription());
        taskDto.setStatus(task.getStatus());
        return taskDto;
    }

}
