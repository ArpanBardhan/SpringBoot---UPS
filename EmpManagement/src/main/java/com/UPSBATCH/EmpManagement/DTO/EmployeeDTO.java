package com.UPSBATCH.EmpManagement.DTO;

import com.UPSBATCH.EmpManagement.Entity.Department;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDTO {

    private String name;
    private String branch;
    private String email;
    private int id;
    DepartmentDTO department;
}
