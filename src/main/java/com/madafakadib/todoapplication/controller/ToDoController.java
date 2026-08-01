package com.madafakadib.todoapplication.controller;

import com.madafakadib.todoapplication.dto.NewStatusDto;
import com.madafakadib.todoapplication.dto.NewTaskDto;
import com.madafakadib.todoapplication.dto.TaskDto;
import com.madafakadib.todoapplication.entity.Task;
import com.madafakadib.todoapplication.service.ToDoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("todo")
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    @PostMapping()
    public TaskDto postTask(@RequestBody NewTaskDto newTaskDto) {
        return toDoService.postTask(newTaskDto);
    }

    @GetMapping
    public List<TaskDto> getTasks() {
        return toDoService.getTasks();
    }

    @DeleteMapping("/{taskId}")
    public TaskDto deleteTask(@PathVariable Long taskId) {
        return toDoService.deleteTask(taskId);
    }

    @PatchMapping("/{taskId}")
    public TaskDto updateStatus(@PathVariable Long taskId,
                                @RequestBody NewStatusDto newStatusDto) {
        return toDoService.updateStatus(taskId, newStatusDto);
    }

}
