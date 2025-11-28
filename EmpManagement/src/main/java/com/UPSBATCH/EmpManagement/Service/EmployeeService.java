package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.DTO.EmployeeDTO;
import com.UPSBATCH.EmpManagement.Entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<EmployeeDTO> getAll();

    Employee createEmployee(Employee employee);

    EmployeeDTO getById(int id);

    void deleteById(int id);

    Employee updateById(int id, Employee employee);

    List<Employee> findByName(String name);

    List<Employee> addEmpList(List<Employee> employees);
}
