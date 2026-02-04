package com.companyms.companies;

import java.util.List;

public interface CompanyService {

	List<Company> getAllCompanies();
	Company getCompanyById(Long id);
	void createCompany(Company company);
	boolean deleteCompanyById(Long id);
	boolean updateCompanyById(Company company, Long id);
}
