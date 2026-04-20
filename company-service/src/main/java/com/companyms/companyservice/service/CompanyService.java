package com.companyms.companyservice.service;

import com.companyms.companyservice.model.Company;
import com.companyms.companyservice.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository repo;

    public List<Company> getAllCompanies() {
        return repo.findAll();
    }

    public Company addCompany(Company company) {
        return repo.save(company);
    }

    public Company getCompanyById(int id) {
        return repo.findById(id).orElse(null);
    }
}
