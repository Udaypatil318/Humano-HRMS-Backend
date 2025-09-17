package com.humano.humanoservice.serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.entity.Address;
import com.humano.ampojo.entity.BankDetail;
import com.humano.ampojo.entity.Employee;
import com.humano.humanoservice.exceptions.DataValidationException;
import com.humano.humanoservice.repository.EmployeeRepository;
import com.humano.humanoservice.service.CommonFunction;
import com.humano.humanoservice.service.EmployeeService;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final CommonFunction commonFunction;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository, CommonFunction commonFunction) {
		this.employeeRepository = employeeRepository;
		this.commonFunction = commonFunction;
	}

	@Override
	@Transactional
	public GenericResponseEntity addEmployee(Employee employee) {
		Employee saveEmployee = new Employee();

		saveEmployee.setEmployeeCode(generateEmployeeCode());
		saveEmployee.setFirstName(employee.getFirstName());
		saveEmployee.setLastName(employee.getLastName());
		saveEmployee.setEmail(employee.getEmail());
		saveEmployee.setMobile(employee.getMobile());
		saveEmployee.setGender(employee.getGender());
		saveEmployee.setBloodGroup(employee.getBloodGroup());
		saveEmployee.setProfile(employee.getProfile());
		saveEmployee.setDateOfBirth(employee.getDateOfBirth());
		saveEmployee.setDateOfJoining(employee.getDateOfJoining());
		saveEmployee.setNoticePeriodDays(employee.getNoticePeriodDays());
		saveEmployee.setDesignation(employee.getDesignation());
		saveEmployee.setSalary(employee.getSalary());
		saveEmployee.setEmploymentType(employee.getEmploymentType());
		saveEmployee.setPanNumber(employee.getPanNumber());
		saveEmployee.setPfNumber(employee.getPfNumber());
		saveEmployee.setEsicNumber(employee.getEsicNumber());
		saveEmployee.setAadharCardNumber(employee.getAadharCardNumber());
		saveEmployee.setUanNumber(employee.getUanNumber());
		saveEmployee.setIsActive(employee.getIsActive());
		saveEmployee.setCreatedDate(LocalDateTime.now());

		// Address
		if (employee.getAddress() != null) {
			Address address = new Address();
			address.setAddressLine1(employee.getAddress().getAddressLine1());
			address.setAddressLine2(employee.getAddress().getAddressLine2());
			address.setCity(employee.getAddress().getCity());
			address.setPincode(employee.getAddress().getPincode());
			address.setCountry(employee.getAddress().getCountry());
			address.setState(employee.getAddress().getState());
			saveEmployee.setAddress(address);
		}

		// Bank Details
		if (employee.getBankDetails() != null) {
			List<BankDetail> bankDetails = new ArrayList<>();
			for (BankDetail bdRequest : employee.getBankDetails()) {
				BankDetail bankDetail = new BankDetail();
				bankDetail.setPaymentType(bdRequest.getPaymentType());
				bankDetail.setBankName(bdRequest.getBankName());
				bankDetail.setAccountNumber(bdRequest.getAccountNumber());
				bankDetail.setIfscCode(bdRequest.getIfscCode());
				bankDetail.setAccountHolderName(bdRequest.getAccountHolderName());
				bankDetail.setIsPrimary(bdRequest.getIsPrimary());
				bankDetail.setEmployee(saveEmployee);
				bankDetails.add(bankDetail);
			}
			saveEmployee.setBankDetails(bankDetails);
		}

		// save employee profile photo

		employeeRepository.save(saveEmployee);
		return new GenericResponseEntity(201, "Employee Added Successfully.");
	}

	public String generateEmployeeCode() {
		Long count = employeeRepository.count() + 1; // Get next sequence
		return String.format("EMP%05d", count); // Pads with 0s (EMP00001)
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return fetchApplicationById(id);
	}

	private Employee fetchApplicationById(Long id) {
		Optional<Employee> employeeOptional = employeeRepository.findById(id);
		if (employeeOptional.isEmpty()) {
			throw new DataValidationException("Employee not available.");
		}
		return employeeOptional.get();
	}

	@Override
	public Page<Employee> getAllEmployeesPage(Direction direction, int page, int size, String search) {
		Pageable pageable = commonFunction.buildPagable(direction, page, size);
		Specification<Employee> spec = Specification.where(null);

		// Search by number or applicantName
		if (search != null && !search.isBlank()) {
			String searchPattern = "%" + search.trim().toLowerCase() + "%";
			spec = spec.and((root, query, cb) -> cb.or(cb.like(cb.lower(root.get("firstName")), searchPattern),
					cb.like(cb.lower(root.get("lastName")), searchPattern),
					cb.like(cb.lower(root.get("mobile")), searchPattern)));
		}
		return employeeRepository.findAll(spec, pageable);
	}

}
