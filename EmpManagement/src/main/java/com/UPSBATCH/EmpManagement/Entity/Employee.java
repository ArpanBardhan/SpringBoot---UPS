package com.UPSBATCH.EmpManagement.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.spi.ManagedEntity;

@Entity
@Data
@AllArgsConstructor // takes care of getter and setter
@NoArgsConstructor // takes care of getter and setter
public class Employee {

    @NotBlank(message = "Name should not be EMPTY")
    private String name;
    @NotBlank(message = "Branch Name should not be EMPTY")
    private String branch;
    @NotBlank(message = "Email field cannor be Empty")@Email(message = "Enter a valid email")
    private String email;
    @NotBlank(message = "password should not be BLANK")
    private String password;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
            @JsonIgnore
    Department department;

//    public int getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getBranch() {
//        return branch;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setBranch(String branch) {
//        this.branch = branch;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
}
