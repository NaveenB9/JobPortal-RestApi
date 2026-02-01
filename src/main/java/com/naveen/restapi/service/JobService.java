package com.naveen.restapi.service;

import com.naveen.restapi.model.JobPost;
import com.naveen.restapi.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service that provides operations related to job posts.
 * Delegates persistence operations to a {@link JobRepo} instance.
 */
@Service
public class JobService {

    /**
     * Repository used to store and retrieve job posts.
     */
    @Autowired
    private JobRepo jobRepo;

    /**
     * Add a new job post.
     *
     * @param jobPost the job post to add; must not be null
     */
    public void addJob(JobPost jobPost) {
        jobRepo.addJob(jobPost);
    }

    /**
     * Retrieve all job posts.
     *
     * @return list of all {@link JobPost} entries, never null
     */
    public List<JobPost> getAllJobs() {
        return jobRepo.getAllJobs();
    }

    public JobPost getByJob(int postId) {
        return jobRepo.getByJob(postId);
    }

    public void updateJob(JobPost jobPost) {
        jobRepo.updateJob(jobPost);
    }

    public void deleteJob(int postId) {
         jobRepo.deleteJob(postId);
    }
}
