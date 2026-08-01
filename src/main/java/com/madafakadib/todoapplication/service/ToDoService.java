package com.madafakadib.todoapplication.service;

import com.madafakadib.todoapplication.dto.NewStatusDto;
import com.madafakadib.todoapplication.dto.NewTaskDto;
import com.madafakadib.todoapplication.dto.TaskDto;
import com.madafakadib.todoapplication.entity.Task;
import com.madafakadib.todoapplication.mapper.Mapper;
import com.madafakadib.todoapplication.repository.ToDoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {

    private final ToDoRepository toDoRepository;

    public ToDoService(ToDoRepository toDoRepository) {
        this.toDoRepository = toDoRepository;
    }

    public TaskDto postTask(NewTaskDto newTaskDto) {
        Task task = Mapper.toTask(newTaskDto);
        Task savedTask = toDoRepository.postTask(task);
        return Mapper.toTaskDto(savedTask);
    }

    public List<TaskDto> getTasks() {
        List<Task> tasks = toDoRepository.getAll();
        return tasks.stream()
                .map(Mapper::toTaskDto)
                .toList();
    }

    public TaskDto deleteTask(Long taskId) {
        Task deleteTask = toDoRepository.deleteTask(taskId);
        return Mapper.toTaskDto(deleteTask);
    }

    public TaskDto updateStatus(Long taskId, NewStatusDto newStatusDto) {
        Task task = toDoRepository.updateStatus(taskId, newStatusDto);
        return Mapper.toTaskDto(task);
    }
}
