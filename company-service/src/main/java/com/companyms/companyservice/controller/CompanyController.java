package com.companyms.companyservice.controller;

import com.companyms.companyservice.model.Company;
import com.companyms.companyservice.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CompanyController {

    @Autowired
    private CompanyService service;

    @GetMapping("/companies")
    public List<Company> getCompanies() {
        return service.getAllCompanies();
    }

    @PostMapping("/companies")
    public Company addCompany(@RequestBody Company company) {
        return service.addCompany(company);
    }

    @GetMapping("/companies/{id}")
    public Company getCompanyById(@PathVariable int id) {
        return service.getCompanyById(id);
    }
}