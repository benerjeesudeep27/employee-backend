package com.springboot.project.employee.db.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "project-owner")
@Data
public class ProjectOwner {

    private Long id;
    private String name;
    private String email;
    private Project project;
    private ProjectManager projectManager;
}
