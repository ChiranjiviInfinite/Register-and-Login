package com.chiranjivi.CRUDUsingJPA.service;

import com.chiranjivi.CRUDUsingJPA.dto.RegisterUser;
import com.chiranjivi.CRUDUsingJPA.model.Employee;
import com.chiranjivi.CRUDUsingJPA.model.Role;
import com.chiranjivi.CRUDUsingJPA.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    public Employee saveEmployee(Employee employee){

        return employeeRepository.save(employee);

    }

    public List<Employee> getAllEmployeees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails){
        Employee existing = employeeRepository.findById(id).orElse(null);

        if(existing == null){
            return null;
        }
        existing.setName(employeeDetails.getName());
        existing.setSalary(employeeDetails.getSalary());
        existing.setDepartment(employeeDetails.getDepartment());

        return employeeRepository.save(existing);
    }

    public String deleteEmployee(Long id){
        employeeRepository.deleteById(id);
        return "Employee deleted with id: " +id;
    }

}
