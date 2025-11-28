package com.UPSBATCH.EmpManagement.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.processing.Generated;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @NotBlank(message = "Departmnet Name Cannot be BLANK")
    private String deptName;

    @NotBlank(message = "Department password cannot be NULL")
    private String password;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int deptId;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)  // to prevent the creation of an extra table in the db //cascade deleted a employee if a dept is deleted
    @JsonIgnore // without this the postman request creates an infinite loop
    List<Employee> employees;

//    public int getDeptId() {
//        return deptId;
//    }
//
//    public String getDeptName() {
//        return deptName;
//    }
//
//    public void setDeptId(int deptId) {
//        this.deptId = deptId;
//    }
//
//    public void setDeptName(String deptName) {
//        this.deptName = deptName;
//    }
}
