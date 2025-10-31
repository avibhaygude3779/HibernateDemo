package com.map.ManyToMany;

import jakarta.persistence.*;

import java.util.List;
@Entity
public class MTM_Employee {
    @Id
    @Column(name = "Emp_id")
    private int empId;
    @Column(name = "Emp_name")
    private String empName;

    @ManyToMany
    private List<MTM_Projects> projects;

    public MTM_Employee() {
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public List<MTM_Projects> getProjects() {
        return projects;
    }

    public void setProjects(List<MTM_Projects> projects) {
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "MTM_Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", projects=" + projects +
                '}';
    }
}
