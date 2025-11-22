package com.jobseekers.service;

import java.util.List;
import java.util.Optional;

import com.jobseekers.model.JobSeeker;


public interface JobSeekerService {
	
	JobSeeker saveJobSeeker(JobSeeker jSeeker);
	List<JobSeeker> getAllJobSeekers();
	Optional<JobSeeker> getJobSeekerById(Long id);
	void deleteById(Long id);

}
