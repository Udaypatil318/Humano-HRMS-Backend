package com.humano.humanoservice.dayzero;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.humano.ampojo.entity.Country;
import com.humano.ampojo.entity.Department;
import com.humano.ampojo.entity.Org;
import com.humano.ampojo.entity.PasswordHistory;
import com.humano.ampojo.entity.PlatformParam;
import com.humano.ampojo.entity.State;
import com.humano.ampojo.entity.User;
import com.humano.humanoservice.repository.CountryRepository;
import com.humano.humanoservice.repository.DepartmentRepository;
import com.humano.humanoservice.repository.OrgRepository;
import com.humano.humanoservice.repository.PasswordHistoryRepository;
import com.humano.humanoservice.repository.PlatformParamRepo;
import com.humano.humanoservice.repository.StateRepository;
import com.humano.humanoservice.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DayZeroScript {

	private PasswordEncoder passwordEncoder;
	private OrgRepository orgRepository;
	private DepartmentRepository departmentRepository;
	private PlatformParamRepo platformParamRepository;
	private UserRepository userRepository;
	private PasswordHistoryRepository passwordHistoryRepository;
	private CountryRepository countryRepository;
	private StateRepository stateRepository;

	public DayZeroScript(PasswordEncoder passwordEncoder, OrgRepository orgRepository,
			DepartmentRepository departmentRepository, PlatformParamRepo platformParamRepository,
			UserRepository userRepository, PasswordHistoryRepository passwordHistoryRepository,
			CountryRepository countryRepository, StateRepository stateRepository) {
		this.passwordEncoder = passwordEncoder;
		this.orgRepository = orgRepository;
		this.departmentRepository = departmentRepository;
		this.platformParamRepository = platformParamRepository;
		this.userRepository = userRepository;
		this.passwordHistoryRepository = passwordHistoryRepository;
		this.countryRepository = countryRepository;
		this.stateRepository = stateRepository;
	}

	@PostConstruct
	public void init() throws IOException {
		intigrationSetting();
		createDepartment();
		createOrgIfNotFound();
		createAdminUserIfNotFound();
		createCountryIfNotFound();
		createStateIfNotFound();
	}

	private void createOrgIfNotFound() {
		if (orgRepository.count() == 0) {
			Org org = new Org();
			org.setName("test org");
			org.setCode("TESTORG");
			org.setEmail("udaypatil2121@gmail.com");
			org.setMobile("7447338862");
			org.setIsActive(true);
			org.setCreatedDate(LocalDateTime.now());
			org.setPocName("Uday Patil");
			org = orgRepository.save(org);
		}

	}

	private void createDepartment() {
		if (departmentRepository.count() == 0) {
			List<Department> departmentList = Arrays.asList(
					new Department("Human Resources(HR)", "HRDPT", true, LocalDateTime.now(), true, false),
					new Department("Information Technology(IT)", "ITDEPT", true, LocalDateTime.now(), true, false),
					new Department("Sales Department", "SLSDPT", true, LocalDateTime.now(), true, false),
					new Department("Finance department", "FNCDPT", true, LocalDateTime.now(), true, false));
			departmentRepository.saveAll(departmentList);
		}
	}

	private void createAdminUserIfNotFound() {
		if (userRepository.count() == 0) {
			User user = new User();
			user.setName("Uday Patil");
			user.setPassword(passwordEncoder.encode("Root@123"));
			// user.getRoles().add(role);
			user.setIsActive(true);
			user.setCreatedDate(LocalDateTime.now());
			user.setMobile("7447338862");
			user.setEmail("udaypatil2121@gmail.com");
			user.setIsPasswordChanged(false);
			user.setUuid(UUID.randomUUID().toString());
			user = userRepository.saveAndFlush(user);

			PasswordHistory history = new PasswordHistory();
			history.setPassword(user.getPassword());
			history.setCreatedDate(new Date());
			history.setUser(user);
			passwordHistoryRepository.save(history);
		}

	}

	private void intigrationSetting() {
		if (platformParamRepository.count() == 0) {

			List<PlatformParam> platformParams = Arrays.asList(

					new PlatformParam("emailId", "udaybpatil2121@gmail.com", "Official Email-id", "EMAILSEND",
							LocalDateTime.now()),
					new PlatformParam("AppPassword", "mmhawavhqioyzdkz", "App Password", "EMAILSEND",
							LocalDateTime.now()),
					// fast to sms credential
					new PlatformParam(PlatformParam.SENDER_ID, "***", "SMS-Sender-Id", "SMSSEND", LocalDateTime.now()),
					new PlatformParam(PlatformParam.SENDER_ID_EC, "***", "SMS-Sender-Id-EC", "SMSSEND",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.FLASH, "0", "App Password", "SMSSEND", LocalDateTime.now()),
					new PlatformParam(PlatformParam.OTP_AUTHORIZATION, "***", "SMS-Key", "SMSSEND",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.ROUTE, "***", "SMS-Route", "SMSSEND", LocalDateTime.now()),

					// images
					new PlatformParam(PlatformParam.LOGIN_SCREEN_IMAGE, null, "Login-Screen Image", "IMAGE",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.APP_LOGO, null, "App-Logo", "IMAGE", LocalDateTime.now())

			);
			platformParamRepository.saveAll(platformParams);
		}
	}

	private void createCountryIfNotFound() {
		if (countryRepository.count() == 0) {
			List<Country> countries = Arrays.asList(new Country("India", "IN"));
			countryRepository.saveAll(countries);
		}
	}

	private void createStateIfNotFound() {

		if (stateRepository.count() == 0) {

			Country countryDB = countryRepository.findByCode("IN");

			List<State> states = Arrays.asList(
					 new State("Maharashtra", "27", "MH", countryDB),
				        new State("Haryana", "06", "HR", countryDB),
				        new State("Andhra Pradesh", "28", "AP", countryDB),
				        new State("Arunachal Pradesh", "12", "AR", countryDB),
				        new State("Assam", "18", "AS", countryDB),
				        new State("Bihar", "10", "BR", countryDB),
				        new State("Chhattisgarh", "22", "CG", countryDB),
				        new State("Goa", "30", "GA", countryDB),
				        new State("Gujarat", "24", "GJ", countryDB),
				        new State("Himachal Pradesh", "02", "HP", countryDB),
				        new State("Jharkhand", "20", "JH", countryDB),
				        new State("Karnataka", "29", "KA", countryDB),
				        new State("Kerala", "32", "KL", countryDB),
				        new State("Madhya Pradesh", "23", "MP", countryDB),
				        new State("Manipur", "14", "MN", countryDB),
				        new State("Meghalaya", "17", "ML", countryDB),
				        new State("Mizoram", "15", "MZ", countryDB),
				        new State("Nagaland", "13", "NL", countryDB),
				        new State("Odisha", "21", "OD", countryDB),
				        new State("Punjab", "03", "PB", countryDB),
				        new State("Rajasthan", "08", "RJ", countryDB),
				        new State("Sikkim", "11", "SK", countryDB),
				        new State("Tamil Nadu", "33", "TN", countryDB),
				        new State("Telangana", "36", "TS", countryDB),
				        new State("Tripura", "16", "TR", countryDB),
				        new State("Uttar Pradesh", "09", "UP", countryDB),
				        new State("Uttarakhand", "05", "UK", countryDB),
				        new State("West Bengal", "19", "WB", countryDB),

				        // Union Territories
				        new State("Andaman and Nicobar Islands", "35", "AN", countryDB),
				        new State("Chandigarh", "04", "CH", countryDB),
				        new State("Dadra and Nagar Haveli and Daman and Diu", "26", "DN", countryDB),
				        new State("Delhi", "07", "DL", countryDB),
				        new State("Jammu and Kashmir", "01", "JK", countryDB),
				        new State("Ladakh", "37", "LA", countryDB),
				        new State("Lakshadweep", "31", "LD", countryDB),
				        new State("Puducherry", "34", "PY", countryDB)
					
					);
			stateRepository.saveAll(states);
		}
	}

}
