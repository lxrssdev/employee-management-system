package com.elara.spring.mvc.__spring_mvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.Locale;

@SuppressWarnings("all")
@Entity
@Table(name = "employees")
public class Employee {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El nombre no puede estar vacio!")
    @Size(min = 2, max = 20)
    private String name;
    @NotEmpty(message = "El apellido no puede estar vacio!")
    private String lastname;
    @NotEmpty(message = "El correo no puede estar vacio!")
    @Email
    private String email;
    @NotEmpty(message = "El puesto no puede estar vacio!")
    private String position;
    @NotNull(message = "El salario no puede estar vacio!")
    private Double salary;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Employee() {}

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getFormattedSalary(){
        if(salary == null){
            return "$0.00";
        }
        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("es", "MX"));
        return formato.format(salary);
    }
}
