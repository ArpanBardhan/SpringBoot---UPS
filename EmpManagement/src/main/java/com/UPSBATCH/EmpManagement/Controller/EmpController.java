package com.UPSBATCH.EmpManagement.Controller;

import com.UPSBATCH.EmpManagement.Entity.Department;
import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.Service.EmployeeService;
import com.UPSBATCH.EmpManagement.Service.EmployeeServiceImpl;
import com.UPSBATCH.EmpManagement.repository.DeptRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
public class EmpController {

    @Autowired
    EmployeeService emp;

    @Autowired
    DeptRepository deptRepo;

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

    @PostMapping("/createemployee/{deptId}")
    public Employee createEmployee(@Valid @RequestBody Employee employee, @PathVariable int deptId){
        //@valid validates the error or else throws ConstraintValidation Error
        Department dept = deptRepo.findById(deptId).get();
        if(!Objects.isNull(dept)){
            employee.setDepartment(dept);
            return emp.createEmployee(employee);
        }else{
            return null;
        }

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
