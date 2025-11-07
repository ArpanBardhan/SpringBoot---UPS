package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.Entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAll();

    Employee createEmployee(Employee employee);

    Employee getById(int id);

    void deleteById(int id);

    Employee updateById(int id, Employee employee);

    List<Employee> findByName(String name);

    List<Employee> addEmpList(List<Employee> employees);
}
