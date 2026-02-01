package com.naveen.restapi.repo;

import com.naveen.restapi.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * In-memory repository for storing and retrieving {@link JobPost} objects.
 * <p>
 * This repository uses a mutable {@link ArrayList} initialized with sample
 * data and is annotated as a Spring {@code @Repository} for component scanning.
 * Note: This implementation is not thread-safe and is intended for demo or
 * development purposes.
 */
@Repository
public class JobRepo {

    /**
     * Mutable list holding job posts. Initialized with sample entries.
     * Modifications (add/remove) affect the in-memory store directly.
     */
    List<JobPost> jobs = new ArrayList<>(Arrays.asList(

            new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                    List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),


            new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
                    List.of("HTML", "CSS", "JavaScript", "React")),


            new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                    List.of("Python", "Machine Learning", "Data Analysis")),


            new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
                    List.of("Networking", "Cisco", "Routing", "Switching")),


            new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
                    List.of("iOS Development", "Android Development", "Mobile App"))
    ));

    /**
     * Return all job posts currently stored in the repository.
     *
     * @return a {@link List} of {@link JobPost} objects; the returned list is the
     * internal store and may reflect subsequent modifications.
     */
    public List<JobPost> getAllJobs() {
        return jobs;
    }

    /**
     * Add a new job post to the in-memory store.
     *
     * @param jobPost the {@link JobPost} instance to add; must not be {@code null}
     */
    public void addJob(JobPost jobPost) {
        jobs.add(jobPost);
        System.out.println(jobs);
    }

    public JobPost getByJob(int postId) {
        for (JobPost job : jobs) {
            if (job.getPostId() == postId) {
                return job;
            }
        }
        return null;
    }

    public void updateJob(JobPost jobPost) {
        for(JobPost jobPost1 : jobs){
            if(jobPost1.getPostId() == jobPost.getPostId()){
                jobPost1.setPostDesc(jobPost.getPostDesc());
                jobPost1.setPostProfile(jobPost.getPostProfile());
                jobPost1.setReqExperience(jobPost.getReqExperience());
                jobPost1.setPostTechStack(jobPost.getPostTechStack());
            }
        }
    }

    public void deleteJob(int postId) {
        for(JobPost jobPost: jobs){
            if(jobPost.getPostId() == postId ){
                jobs.remove(jobPost);

            }
        }
    }
}
