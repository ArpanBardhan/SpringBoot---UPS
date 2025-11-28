package com.UPSBATCH.EmpManagement.Controller;

import com.UPSBATCH.EmpManagement.DTO.DepartmentDTO;
import com.UPSBATCH.EmpManagement.Entity.Department;
import com.UPSBATCH.EmpManagement.Service.DeptService;
import com.UPSBATCH.EmpManagement.Service.DeptServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    DeptService dept;

    @GetMapping("/getdepartments")
//    public List<Department> getAllDept(){
//        return dept.getAllDept();
//    }
    public List<DepartmentDTO> getALLDept(){
        return dept.getAllDept();
    }

    @PostMapping("/createdept")
    public DepartmentDTO createDept(@RequestBody Department department){
        return dept.createDept(department);
    }

    @GetMapping("/getbydid/{id}")
    public Department getById(@PathVariable int id){
        return dept.getById(id);
    }

    @DeleteMapping("deletebydId/{id}")
    public String deleteById(@PathVariable int id){
        dept.deleteById(id);
        return "Department Deleted Successfully";
    }

    @GetMapping("/updatedept/{id}")
    public Department update(@PathVariable int id, @RequestBody Department department){
        return dept.update(id, department);
    }

    @GetMapping("/findbydName/{name}")
    public Department findByName(@PathVariable String name){
        return dept.findByName(name);
    }
}
