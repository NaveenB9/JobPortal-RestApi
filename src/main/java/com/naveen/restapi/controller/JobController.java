package com.naveen.restapi.controller;

import com.naveen.restapi.model.JobPost;
import com.naveen.restapi.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

/**
 * Spring MVC controller that handles requests for the job application portal.
 * Provides endpoints for the home page, job creation form, handling form
 * submissions, and viewing available job posts.
 */
@RestController
@CrossOrigin("http://localhost:3000")
public class JobController {

    /**
     * Service layer used to perform job-related operations.
     * Injected by Spring.
     */
    @Autowired
    private JobService jobService;


    @GetMapping("jobposts")
    public List<JobPost> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("jobpost/{postId}")
    public JobPost getByJob(@PathVariable int postId){
        return jobService.getByJob(postId);
    }

    @PostMapping("jobpost")
    public void addJob(@RequestBody JobPost jobPost){
        jobService.addJob(jobPost);
    }

    @PutMapping("jobpost")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        jobService.updateJob(jobPost);
        return jobService.getByJob(jobPost.getPostId());
    }

    @DeleteMapping("jobpost/{postId}")
    public String deleteJob(@PathVariable int postId){
        jobService.deleteJob(postId);
        return "Deleted";
    }
}
