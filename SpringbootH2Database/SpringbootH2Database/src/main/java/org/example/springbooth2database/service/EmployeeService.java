package org.example.springbooth2database.service;

import org.example.springbooth2database.model.Employee;
import org.example.springbooth2database.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo repo;
    public void save(Employee emp) {
        repo.save(emp);



    }

    public List<Employee> findAll() {
        return  repo.findAll();
    }
    public Employee getById(int id){

                return repo.getById(id);
    }

}
