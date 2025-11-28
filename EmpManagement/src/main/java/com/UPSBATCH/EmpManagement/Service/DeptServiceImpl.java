package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.DTO.DepartmentDTO;
import com.UPSBATCH.EmpManagement.Entity.Department;
import com.UPSBATCH.EmpManagement.repository.DeptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService{

    @Autowired
    DeptRepository repo;

//    public List<Department> getAllDept() {
//        return repo.findAll();
//    }

    public List<DepartmentDTO> getAllDept(){
        List<DepartmentDTO> departmentDTOList = new ArrayList<>();
        List<Department> departmentList = repo.findAll();
        departmentList.stream()
                   .forEach(department -> {
                    DepartmentDTO departmentDTO = new DepartmentDTO();
                    departmentDTO.setDeptId(department.getDeptId());
                    departmentDTO.setDeptName(department.getDeptName());
                    departmentDTO.setEmployeesCount(department.getEmployees() != null ? department.getEmployees().size() : 0);
//                    departmentDTO.setEmployees(department.getEmployees());
                    departmentDTOList.add(departmentDTO);

                });
        return departmentDTOList;
    }

    public DepartmentDTO createDept(Department department) {

        DepartmentDTO departmentDTO = new DepartmentDTO();

        Department department1 = repo.save(department);

        departmentDTO.setDeptName(department.getDeptName());
        departmentDTO.setDeptId(department.getDeptId());
        return departmentDTO;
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
//        existingDept.setDeptName(department.getDeptName());
//        repo.save(existingDept);
//        return existingDept;

        if(department != null && department.getDeptName() == null){
            existingDept.setPassword(department.getPassword());
        }

        if(department != null && department.getPassword() == null){
            existingDept.setDeptName(department.getDeptName());
        }

        return existingDept;
    }

    public Department findByName(String name) {
        return repo.findBydeptName(name);
    }
}
