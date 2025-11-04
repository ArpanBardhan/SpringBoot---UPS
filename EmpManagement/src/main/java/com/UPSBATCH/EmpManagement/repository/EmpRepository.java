package com.UPSBATCH.EmpManagement.repository;

import com.UPSBATCH.EmpManagement.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByName(String name);
}
