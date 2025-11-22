package com.jobseekers.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobseekers.model.JobSeeker;
import com.jobseekers.repo.JobSeekerRepo;

@Service
public class JobSeekerServiceImpl implements JobSeekerService {
	
	@Autowired
	private JobSeekerRepo jsRepo;

	@Override
	public JobSeeker saveJobSeeker(JobSeeker jSeeker) {
		return jsRepo.save(jSeeker);
	}

	@Override
	public List<JobSeeker> getAllJobSeekers() {
		return jsRepo.findAll();
	}

	@Override
	public Optional<JobSeeker> getJobSeekerById(Long id) {
		return jsRepo.findById(id);
	}

	@Override
	public void deleteById(Long id) {
		jsRepo.deleteById(id);
	}

}
