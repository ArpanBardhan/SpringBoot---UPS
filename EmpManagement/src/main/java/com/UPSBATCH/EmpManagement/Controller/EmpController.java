package com.UPSBATCH.EmpManagement.Controller;

import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.Service.EmployeeService;
import com.UPSBATCH.EmpManagement.Service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmpController {

    @Autowired
    EmployeeService emp;

    @GetMapping("/saveetha")
    String message(){
        return "Welcome to Saveetha";
    }

    @GetMapping("/add")
    int addition(){
        return 10+20;
    }

    @GetMapping("/getallstudents")
    public List<Employee> getStudents(){
        return emp.getAll();
    }

    @PostMapping("/createemployee")
    public Employee createEmployee(@RequestBody Employee employee){
        return emp.createEmployee(employee);
    }

    @GetMapping("/getbyid/{id}")
    public Employee getById(@PathVariable int id){
        return emp.getById(id);
    }

    @DeleteMapping("/deletebyid/{id}")
    public String deleteById(@PathVariable int id){
        emp.deleteById(id);
        return "Student Deleted Successfully";
    }

    @PutMapping("updateemployee/{id}")
    public Employee updateById(@PathVariable int id, @RequestBody Employee employee){
        return emp.updateById(id, employee);
    }

    @GetMapping("/findbyname/{name}")
    public List<Employee> findByName(@PathVariable String name){
        return emp.findByName(name);
    }

    @PostMapping("/createemplist")
    public List<Employee> addEmpList(@RequestBody List<Employee> employees){
        return emp.addEmpList(employees);
    }

}
