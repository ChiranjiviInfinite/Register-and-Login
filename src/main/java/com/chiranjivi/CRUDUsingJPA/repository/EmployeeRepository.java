package com.chiranjivi.CRUDUsingJPA.repository;

import com.chiranjivi.CRUDUsingJPA.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
