package com.UPSBATCH.EmpManagement.DTO;

import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {
    private String deptName;
    private int deptId;
    private int employeesCount;
//    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)  // to prevent the creation of an extra table in the db //cascade deleted a employee if a dept is deleted
//    @JsonIgnore // without this the postman request creates an infinite loop
//    List<Employee> employees;

}
