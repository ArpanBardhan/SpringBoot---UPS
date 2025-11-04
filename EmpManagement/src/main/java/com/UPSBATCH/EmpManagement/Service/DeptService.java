package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.Entity.Department;
import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.repository.DeptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptService {

    @Autowired
    DeptRepository repo;

    public List<Department> getAllDept() {
        return repo.findAll();
    }

    public Department createDept(Department department) {
        return repo.save(department);
    }

    public Department getById(int id) {
        return repo.findById(id).get();
    }

    public void deleteById(int id) {
        repo.deleteById(id);
    }


    public Department update(int id, Department department) {
        Department existingDept = repo.findById(id).get();
        if(existingDept == null){
            return  null;
        }
        existingDept.setDeptName(department.getDeptName());
        repo.save(existingDept);
        return existingDept;
    }

    public Department findByName(String name) {
        return repo.findBydeptName(name);
    }
}
