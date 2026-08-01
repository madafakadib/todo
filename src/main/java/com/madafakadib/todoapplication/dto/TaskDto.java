package com.madafakadib.todoapplication.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.madafakadib.todoapplication.entity.Status;
import lombok.Data;

@Data
@JsonPropertyOrder({ "id", "name", "description", "status" })
public class TaskDto {
    Long id;
    String name;
    String description;
    Status status;
}
