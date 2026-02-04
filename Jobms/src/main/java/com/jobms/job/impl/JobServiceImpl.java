package com.jobms.job.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.jobms.clients.CompanyClient;
import com.jobms.clients.ReviewClient;
import com.jobms.job.Job;
import com.jobms.job.JobRepository;
import com.jobms.job.JobService;
import com.jobms.job.dto.JobDTO;
import com.jobms.job.external.Company;
import com.jobms.job.external.Review;
import com.jobms.mapper.JobMapper;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class JobServiceImpl implements JobService {

	// private List<Job> jobs = new ArrayList<>();
	JobRepository jobRepository;
	RestTemplate restTemplate;
	CompanyClient companyClient;
	ReviewClient reviewClient;

	public JobServiceImpl(JobRepository jobRepository, RestTemplate restTemplate, CompanyClient companyClient,ReviewClient reviewClient) {
		this.jobRepository = jobRepository;
		this.restTemplate = restTemplate;
		this.companyClient = companyClient;
		this.reviewClient=reviewClient;
	}

	@Override
	@CircuitBreaker(name="companyBreaker", fallbackMethod = "companyBreakerFallback")
	public List<JobDTO> findAll() {
		List<Job> jobs = jobRepository.findAll();

		return jobs.stream().map(this::convertToDto).collect(Collectors.toList());
	}
	
	public List<String> companyBreakerFallback(Exception e){
		List<String> list = new ArrayList<>();
		list.add("Dummy");
		return list;
	}

	@Override
	public void createJob(Job job) {
		jobRepository.save(job);
	}

	@Override
	public JobDTO getJobById(Long id) {
		Job job = jobRepository.findById(id).orElse(null);
		if (job != null) {
			return convertToDto(job);
		} else {
			return null;
		}

	}

	@Override
	public boolean deleteJobById(Long id) {
		if (jobRepository.existsById(id)) {
			jobRepository.deleteById(id);
			return true;
		}
		return false;
	}

	@Override
	public boolean updateJobById(Job updatedJob, Long id) {
		Optional<Job> jobs = jobRepository.findById(id);
		if (jobs.isPresent()) {
			Job job = jobs.get();
			job.setTitle(updatedJob.getTitle());
			job.setDescription(updatedJob.getDescription());
			job.setLocation(updatedJob.getLocation());
			jobRepository.save(job);
			return true;
		}
		return false;

	}

	private JobDTO convertToDto(Job job) {
		
		Company company = companyClient.getCompany(job.getCompanyId());
//		ResponseEntity<List<Review>> reviewResponse = 
//				restTemplate.exchange
//				("http://REVIEW-SERVICE:8083/reviews?companyId="+job.getCompanyId(),
//						HttpMethod.GET, 
//						null, 
//						new ParameterizedTypeReference<List<Review>>() {
//					
//				});
		List<Review> reviews = reviewClient.getReviews(job.getCompanyId());
		JobDTO jobDTO = JobMapper.mapToJobWithCompanyDTO(job, company,reviews);
		return jobDTO;
	}

}
