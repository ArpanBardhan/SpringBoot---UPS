package com.UPSBATCH.EmpManagement.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor // takes care of getter and setter
@NoArgsConstructor // takes care of getter and setter
public class Employee {

    private String name;
    private String branch;
    private String email;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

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
