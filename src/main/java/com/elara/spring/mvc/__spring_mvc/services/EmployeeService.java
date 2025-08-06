package com.elara.spring.mvc.__spring_mvc.services;

import com.elara.spring.mvc.__spring_mvc.entities.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<Employee> listAll();
    Optional<Employee> findById(Long id);
    void save(Employee employee);
    void deleteById(Long id);

}
