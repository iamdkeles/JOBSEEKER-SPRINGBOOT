package com.jobseekers.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobseekers.model.JobSeeker;
import com.jobseekers.service.JobSeekerService;

@RestController
@RequestMapping("/api/jobseekers")
public class JobSeekerController {

	@Autowired
	private JobSeekerService jsService;
	
	//localhost:8080/api/jobseekers
	@PostMapping("/post")
	public ResponseEntity<JobSeeker> createJobSeeker(@RequestBody JobSeeker jSeeker){
		JobSeeker savedJobSeeker = jsService.saveJobSeeker(jSeeker);
		return new ResponseEntity<>(savedJobSeeker, HttpStatus.CREATED);
	}
	
	// localhost:8080/api/jobseekers/getAll
	@GetMapping("/getAll")
	public List<JobSeeker> getAllJobSeekers(){
		return jsService.getAllJobSeekers();
	}
	
	// localhost:8080/api/jobseekers/id
	@GetMapping("/{id}")
	public ResponseEntity<JobSeeker> getJobSeekerById(@PathVariable Long id){
		Optional<JobSeeker> jsSeeker = jsService.getJobSeekerById(id);
		
		if(jsSeeker.isPresent()) {
			return ResponseEntity.ok(jsSeeker.get());
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
	}
	
	// localhost:8080/api/jobseekers/id
	@PutMapping("/{id}")
	public ResponseEntity<JobSeeker> updateJobSeeker(@PathVariable Long id, @RequestBody JobSeeker jsSeeker) {

	    // Check if the JobSeeker exists
	    Optional<JobSeeker> existingJobSeeker = jsService.getJobSeekerById(id);

	    if (existingJobSeeker.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	    }

	    // Get the existing JobSeeker and update its fields
	    JobSeeker savedJobSeeker = existingJobSeeker.get();
	    savedJobSeeker.setFirstName(jsSeeker.getFirstName());
	    savedJobSeeker.setLastName(jsSeeker.getLastName());
	    savedJobSeeker.setEmail(jsSeeker.getEmail());
	    savedJobSeeker.setPhone(jsSeeker.getPhone());
	    savedJobSeeker.setCity(jsSeeker.getCity());
	    savedJobSeeker.setState(jsSeeker.getState());
	    savedJobSeeker.setCountry(jsSeeker.getCountry());
	    savedJobSeeker.setEmploymentType(jsSeeker.getEmploymentType());

	    // Save the updated JobSeeker
	    JobSeeker updatedJobSeeker = jsService.saveJobSeeker(savedJobSeeker);
	    
	    return ResponseEntity.ok(updatedJobSeeker);
	}
	
	// localhost:8080/api/jobseekers/id
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteJobSeeker(@PathVariable Long id) {

	    boolean exists = jsService.getJobSeekerById(id).isPresent();

	    if (!exists) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("JobSeekerProfile with ID " + id + " not found.");
	    }

	    jsService.deleteById(id);

	    return ResponseEntity.ok("JobSeekerProfile with ID " + id + " deleted successfully.");
	}


}
