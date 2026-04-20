package com.jobms.controller;

import com.jobms.model.Job;
import com.jobms.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping("/jobs")
    public List<Job> getJobs() {
        return service.getAllJobs();
    }
    @PostMapping("/jobs")
    public Job createJob(@RequestBody Job job) {
        return service.addJob(job);
    }
    @GetMapping("/jobs/{id}")
    public Object getJobWithCompany(@PathVariable int id) {
        return service.getJobWithCompany(id);
    }
}
