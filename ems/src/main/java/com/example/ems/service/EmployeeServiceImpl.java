package com.example.ems.service;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Employee> getAllEmployees() { return repository.findAll(); }

    @Override
    public Employee getEmployeeById(Long id) { return repository.findById(id).orElse(null); }

    @Override
    public Employee saveEmployee(Employee employee) { return repository.save(employee); }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = repository.findById(id).orElse(null);
        if(existing != null){
            existing.setName(employee.getName());
            existing.setDepartment(employee.getDepartment());
            existing.setSalary(employee.getSalary());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteEmployee(Long id) { repository.deleteById(id); }
}
