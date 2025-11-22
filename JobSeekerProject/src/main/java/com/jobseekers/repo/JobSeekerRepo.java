package com.jobseekers.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobseekers.model.JobSeeker;

public interface JobSeekerRepo extends JpaRepository<JobSeeker, Long> {

}
