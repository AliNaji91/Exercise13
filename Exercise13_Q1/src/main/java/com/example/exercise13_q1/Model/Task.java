package com.example.exercise13_q1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Task {
    private int id;
    private String title;
    private String description;
    private boolean status;
}
