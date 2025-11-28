package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.DTO.DepartmentDTO;
import com.UPSBATCH.EmpManagement.Entity.Department;

import java.util.List;

public interface DeptService {

    public List<DepartmentDTO> getAllDept();


    public DepartmentDTO createDept(Department department);

    public Department getById(int id);

    public void deleteById(int id);

    public Department update(int id, Department department);

    public Department findByName(String name);


}
