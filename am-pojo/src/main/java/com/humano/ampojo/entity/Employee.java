package com.humano.ampojo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.humano.ampojo.enums.BloodGroupEnum;
import com.humano.ampojo.enums.EmploymentTypeEnum;
import com.humano.ampojo.enums.GenderEnum;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String employeeCode;

	@Column(nullable = false)
	private String firstName;

	private String lastName;

	@Column(unique = true, nullable = false)
	private String email;

	@Column(unique = true, length = 15, nullable = false)
	private String mobile;

	@Enumerated(EnumType.STRING)
	private GenderEnum gender;

	@Enumerated(EnumType.STRING)
	private BloodGroupEnum bloodGroup;

	@OneToOne(cascade = CascadeType.ALL)
	private Media profile;

	private LocalDate dateOfBirth;

	private LocalDate dateOfJoining;

	private Long noticePeriodDays;

	private String designation;

	private Double salary;

	@OneToOne(cascade = CascadeType.ALL)
	private Address address;

	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<BankDetail> bankDetails = new ArrayList<>();

	@Enumerated(EnumType.STRING)
	private EmploymentTypeEnum employmentType;

	@Column(unique = true, length = 10)
	private String PanNumber;

	@Column(unique = true, length = 20)
	private String pfNumber;

	@Column(unique = true, length = 20)
	private String esicNumber;

	@Column(unique = true, length = 12)
	private String aadharCardNumber;

	@Column(unique = true, length = 20)
	private String uanNumber;

	private Boolean isActive;

	private LocalDateTime createdDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public GenderEnum getGender() {
		return gender;
	}

	public void setGender(GenderEnum gender) {
		this.gender = gender;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public LocalDate getDateOfJoining() {
		return dateOfJoining;
	}

	public void setDateOfJoining(LocalDate dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public EmploymentTypeEnum getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(EmploymentTypeEnum employmentType) {
		this.employmentType = employmentType;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public BloodGroupEnum getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(BloodGroupEnum bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public Long getNoticePeriodDays() {
		return noticePeriodDays;
	}

	public void setNoticePeriodDays(Long noticePeriodDays) {
		this.noticePeriodDays = noticePeriodDays;
	}

	public String getPanNumber() {
		return PanNumber;
	}

	public void setPanNumber(String panNumber) {
		PanNumber = panNumber;
	}

	public String getPfNumber() {
		return pfNumber;
	}

	public void setPfNumber(String pfNumber) {
		this.pfNumber = pfNumber;
	}

	public String getEsicNumber() {
		return esicNumber;
	}

	public void setEsicNumber(String esicNumber) {
		this.esicNumber = esicNumber;
	}

	public String getAadharCardNumber() {
		return aadharCardNumber;
	}

	public void setAadharCardNumber(String aadharCardNumber) {
		this.aadharCardNumber = aadharCardNumber;
	}

	public String getUanNumber() {
		return uanNumber;
	}

	public void setUanNumber(String uanNumber) {
		this.uanNumber = uanNumber;
	}

	public List<BankDetail> getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(List<BankDetail> bankDetails) {
		this.bankDetails = bankDetails;
	}

	public Media getProfile() {
		return profile;
	}

	public void setProfile(Media profile) {
		this.profile = profile;
	}

}
