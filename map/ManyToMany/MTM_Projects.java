package com.map.ManyToMany;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;
@Entity
public class MTM_Projects {
    @Id
    @Column(name = "Project_id")
    private int projectId;
    @Column(name = "Project_Name")
    private String ProjectName;

    @ManyToMany(mappedBy = "projects")
    private List<MTM_Employee> emps;

    public MTM_Projects() {
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return ProjectName;
    }

    public void setProjectName(String projectName) {
        ProjectName = projectName;
    }

    public List<MTM_Employee> getEmps() {
        return emps;
    }

    public void setEmps(List<MTM_Employee> emps) {
        this.emps = emps;
    }

    @Override
    public String toString() {
        return "MTM_Projects{" +
                "projectId=" + projectId +
                ", ProjectName='" + ProjectName + '\'' +
                ", emps=" + emps +
                '}';
    }
}
