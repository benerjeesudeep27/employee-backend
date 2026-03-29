package com.springboot.project.employee.db.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "project")
@Data
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "project_name")
    private String projectName;
    @Column(name = "project_start_date")
    private LocalDateTime projectStartDate;
    @Column(name = "project_end_date")
    private LocalDateTime projectEndDate;
    @Column(name = "client")
    private Client client;
}
