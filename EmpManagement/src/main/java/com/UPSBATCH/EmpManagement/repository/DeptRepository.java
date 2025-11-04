package com.UPSBATCH.EmpManagement.repository;

import com.UPSBATCH.EmpManagement.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptRepository extends JpaRepository<Department, Integer> {
    Department findBydeptName(String name);
}
