package com.companyms.companies;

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

@RestController
@RequestMapping("/companies")
public class CompanyController {

	
	private CompanyService companyService;
	
	public CompanyController(CompanyService companyService) {
		this.companyService=companyService;
	}
	
	@GetMapping
	public ResponseEntity<List<Company>> getAllCompanies(){
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllCompanies());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Company> getCompanyById(@PathVariable Long id){
		Company company = companyService.getCompanyById(id);
		if(company == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(company);
	}
	
	@PostMapping
	public ResponseEntity<String> createCompany(@RequestBody Company company){
		companyService.createCompany(company);
		return ResponseEntity.status(HttpStatus.OK).body("Company Added Successfully");
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateCompanyById(@RequestBody Company company, @PathVariable Long id){
		boolean updated = companyService.updateCompanyById(company, id);
		if(updated) {
			return ResponseEntity.status(HttpStatus.OK).body("Company Details updated Successfully");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("There is no company with the Id: "+id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCompanyById(@PathVariable Long id){
		boolean updated = companyService.deleteCompanyById(id);
		if(updated) {
			return ResponseEntity.status(HttpStatus.OK).body("Successfully Deleted!!!");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("There is no Company with the ID: " +id);
	}

}
