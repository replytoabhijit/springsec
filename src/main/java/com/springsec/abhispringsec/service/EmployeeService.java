package com.springsec.abhispringsec.service;

import com.springsec.abhispringsec.dto.EmployeeDTO;
import com.springsec.abhispringsec.entity.Employee;
import com.springsec.abhispringsec.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;
    public EmployeeDTO getEmployee(Integer id){
        Employee emp = employeeRepository.getEmployee(id);
        EmployeeDTO empDTO = new EmployeeDTO();
        return empDTO.EmployeeMapper(emp);

    }
}
