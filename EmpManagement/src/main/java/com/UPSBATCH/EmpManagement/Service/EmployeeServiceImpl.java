package com.UPSBATCH.EmpManagement.Service;


import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.Exception.ResourceNotFoundException;
import com.UPSBATCH.EmpManagement.repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    EmpRepository repo;

    public List<Employee> getAll(){
        return repo.findAll();
    }

    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }

    public Employee getById(int id) {
        return repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee is not Found with id : " + id));
    }

    public void deleteById(int id) {
        repo.deleteById(id);
    }

    public Employee updateById(int id, Employee employee) {
//        Employee existingEmployee = repo.findById(id).get();
//        if(existingEmployee == null){
//            return null;
//        }else{
//            repo.save(existingEmployee);
//        }
////        existingEmployee.setBranch(employee.getBranch());
////        existingEmployee.setEmail(employee.getEmail());
////        existingEmployee.setName(employee.getName());
//
//        return existingEmployee;

        return repo.findById(id)
                .map(existingEmployee -> {
                    existingEmployee.setName(employee.getName());
                    existingEmployee.setBranch(employee.getBranch());
                    existingEmployee.setEmail(employee.getEmail());
                    return repo.save(existingEmployee);
                })
                .orElse(null);
    }

    public List<Employee> findByName(String name) {
        return repo.findByName(name);
    }

    public List<Employee> addEmpList(List<Employee> employees) {
        return repo.saveAll(employees);
    }
}
