package com.UPSBATCH.EmpManagement.Service;


import com.UPSBATCH.EmpManagement.DTO.DepartmentDTO;
import com.UPSBATCH.EmpManagement.DTO.EmployeeDTO;
import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.Exception.ResourceNotFoundException;
import com.UPSBATCH.EmpManagement.repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    EmpRepository repo;

    public List<EmployeeDTO> getAll(){
//        return repo.findAll();
        List<Employee> employeeList = repo.findAll();
        List<EmployeeDTO> employeeDTOList = new ArrayList<>();
        employeeList.stream()
                .forEach(employee -> {
                    EmployeeDTO employeeDTO = new EmployeeDTO();
                    employeeDTO.setId(employee.getId());
                    employeeDTO.setBranch(employee.getBranch());
                    employeeDTO.setName(employee.getName());
                    employeeDTO.setEmail(employee.getEmail());
//                    employeeDTO.setDepartment(employee.getDepartment());
                    if(employee.getDepartment() != null){
                        DepartmentDTO departmentDTO = new DepartmentDTO();
                        departmentDTO.setDeptId(employee.getDepartment().getDeptId());
                        departmentDTO.setDeptName(employee.getDepartment().getDeptName());
                        departmentDTO.setEmployeesCount(
                                employee.getDepartment().getEmployees() != null ? employee.getDepartment().getEmployees().size() : 0
                        );
                        employeeDTO.setDepartment(departmentDTO);
                    }else{
                        employeeDTO.setDepartment(null);
                    }
                    employeeDTOList.add(employeeDTO);
                });
        return employeeDTOList;
    }

    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }

    public EmployeeDTO getById(int id) {
//        return repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee is not Found with id : " + id));
        Employee existingEmployee = repo.findById(id).get();
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(existingEmployee.getId());
        employeeDTO.setName(existingEmployee.getName());
        employeeDTO.setEmail(employeeDTO.getEmail());
//        employeeDTO.setDepartment(existingEmployee.getDepartment());

        if(existingEmployee.getDepartment() != null){
            DepartmentDTO departmentDTO = new DepartmentDTO();
            departmentDTO.setDeptId(existingEmployee.getDepartment().getDeptId());
            departmentDTO.setDeptName(existingEmployee.getDepartment().getDeptName());
            departmentDTO.setEmployeesCount(
                    existingEmployee.getDepartment().getEmployees() != null ? existingEmployee.getDepartment().getEmployees().size() : 0
            );
            employeeDTO.setDepartment(departmentDTO);
        }
        return employeeDTO;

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
