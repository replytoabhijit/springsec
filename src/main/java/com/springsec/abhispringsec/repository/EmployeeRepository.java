package com.springsec.abhispringsec.repository;

import com.springsec.abhispringsec.entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {
    public Employee getEmployee(Integer id){
        return new Employee(1, "Abhi", "IT", 35);
    }
}
