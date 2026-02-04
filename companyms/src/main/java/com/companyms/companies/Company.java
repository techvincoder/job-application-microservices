package com.companyms.companies;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Company {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String Description;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}



	@Override
	public String toString() {
		return "Company [id=" + id + ", name=" + name + ", Description=" + Description + "]";
	}

	public Company(Long id, String name, String description) {
		super();
		this.id = id;
		this.name = name;
		Description = description;
	}

	public Company() {
		super();
		// TODO Auto-generated constructor stub
	}

	
}
