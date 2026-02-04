package com.companyms.companies.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.companyms.companies.Company;
import com.companyms.companies.CompanyRepository;
import com.companyms.companies.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService{
	private CompanyRepository companyRepository;
	
	public CompanyServiceImpl(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	@Override
	public List<Company> getAllCompanies() {
		return companyRepository.findAll();
	}

	@Override
	public Company getCompanyById(Long id) {
		return companyRepository.findById(id).orElse(null);
	}

	@Override
	public void createCompany(Company company) {
		companyRepository.save(company);
	}

	@Override
	public boolean deleteCompanyById(Long id) {
		Optional<Company> companyToBeDeleted = companyRepository.findById(id);
		if(companyToBeDeleted.isPresent()) {
			companyRepository.deleteById(id);
			return true;
		}
		return false;
	}

	@Override
	public boolean updateCompanyById(Company updatedCompany,Long id) {
		Optional<Company> company = companyRepository.findById(id);
		if(company.isPresent()) {
			Company newCompany = company.get();
			newCompany.setName(updatedCompany.getName());
			newCompany.setDescription(updatedCompany.getDescription());
			companyRepository.save(newCompany);
			return true;
		}
		return false;
	}

}
