package com.jobms.job;

import java.util.List;

import com.jobms.job.dto.JobDTO;


public interface JobService {
	List<JobDTO>findAll();
	void createJob(Job job);
	JobDTO getJobById(Long id);
	boolean deleteJobById(Long id);
	boolean updateJobById(Job job ,Long id);
	
}
