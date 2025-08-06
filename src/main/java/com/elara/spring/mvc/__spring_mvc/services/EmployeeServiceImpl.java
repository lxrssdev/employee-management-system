package com.elara.spring.mvc.__spring_mvc.services;

import com.elara.spring.mvc.__spring_mvc.entities.Employee;
import com.elara.spring.mvc.__spring_mvc.repositories.EmployeeRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo repo;

    public EmployeeServiceImpl(EmployeeRepo repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Employee> listAll() {
        return (List<Employee>) repo.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Employee> findById(Long id) {
        return repo.findById(id);
    }

    @Transactional
    @Override
    public void save(Employee employee) {
        repo.save(employee);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
