package com.madafakadib.todoapplication.entity;

import lombok.Data;

@Data
public class Task {

    Long id;

    String name;

    String description;

    Status status;

}
