package com.jobms.service;

import com.jobms.dto.Company;
import com.jobms.model.Job;
import com.jobms.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class JobService {

    @Autowired
    private JobRepository repo;

    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    public Job addJob(Job job) {
        return repo.save(job);
    }

    @Autowired
    private RestTemplate restTemplate;
    public Object getJobWithCompany(int jobId) {

        Job job = repo.findById(jobId).orElse(null);

        Company company = restTemplate.getForObject(
                "http://localhost:8082/companies/" + job.getCompanyId(),
                Company.class
        );

        return Map.of(
                "job", job,
                "company", company
        );
    }



}
