package com.springboot.project.employee.db.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "client")
@Data
public class Client {

    private Long id;
    private String clientName;
    private String clientEmail;
    private String clientRepresentative;
    private Project project;
}
