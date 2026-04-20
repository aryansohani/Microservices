package com.jobms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Job {

    @Id
    private int id;
    private String title;
    private String description;
    private int salary;
    private int companyId;

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    // Constructors
    public Job() {}

    public Job(int id, String title, String description, int salary) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.salary = salary;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }
}
