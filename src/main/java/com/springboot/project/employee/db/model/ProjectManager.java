package com.springboot.project.employee.db.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "project-manager")
@Data
public class ProjectManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "project")
    private Project project;
    @Column(name = "employee")
    private Employee employee;
}
