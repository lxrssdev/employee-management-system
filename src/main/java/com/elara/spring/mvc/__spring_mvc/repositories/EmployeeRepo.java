package com.elara.spring.mvc.__spring_mvc.repositories;

import com.elara.spring.mvc.__spring_mvc.entities.Employee;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepo extends CrudRepository<Employee, Long> { }
