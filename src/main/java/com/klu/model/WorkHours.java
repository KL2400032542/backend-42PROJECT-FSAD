package com.klu.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class WorkHours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User student;

    @ManyToOne
    private Job job;

    private int hoursWorked;
}