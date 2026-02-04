package com.jobms.job;

import java.util.List;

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

import com.jobms.job.dto.JobDTO;

@RestController
@RequestMapping("/jobs")
public class JobController {


	private JobService jobService;
	
	public JobController(JobService jobService) {
		this.jobService = jobService;
	}
	
	@GetMapping
	public ResponseEntity<List<JobDTO>> findAll(){
		return ResponseEntity.ok(jobService.findAll());
	}
	
	@PostMapping
	public ResponseEntity<String> createJob(@RequestBody Job job) {
		jobService.createJob(job);
		return ResponseEntity.status(HttpStatus.CREATED).body("Job Added Successfully");
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<JobDTO> getJobById(@PathVariable Long id) {
		JobDTO jobDTO = jobService.getJobById(id);
		if(jobDTO == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(jobDTO);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteJobById(@PathVariable Long id){
		boolean deleted = jobService.deleteJobById(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.OK).body("Job Deleted Successfully");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job Does not Exist");
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateJobById(@RequestBody Job job,@PathVariable Long id){
		boolean updated = jobService.updateJobById(job, id);
		if(updated) {
			return ResponseEntity.status(HttpStatus.OK).body("Job has Been Updated");
		} 
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job doesn't exist with the Id: " +id);
	}
	
}
