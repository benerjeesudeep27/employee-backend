package com.springboot.project.employee.db.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employee")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "emp_code")
    private String empCode;
    @Column(name = "department")
    private String department;
    @Column(name = "project_name")
    private Project projectName;
    @Column(name = "project_manager")
    private ProjectManager projectManagerName;
    @Column(name = "project_owner")
    private ProjectOwner projectOwner;
}
