package com.humano.humanoservice.dayzero;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.humano.ampojo.entity.Department;
import com.humano.ampojo.entity.Org;
import com.humano.ampojo.entity.PasswordHistory;
import com.humano.ampojo.entity.PlatformParam;
import com.humano.ampojo.entity.User;
import com.humano.humanoservice.repository.DepartmentRepository;
import com.humano.humanoservice.repository.OrgRepository;
import com.humano.humanoservice.repository.PasswordHistoryRepository;
import com.humano.humanoservice.repository.PlatformParamRepo;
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

	public DayZeroScript(PasswordEncoder passwordEncoder, OrgRepository orgRepository,
			DepartmentRepository departmentRepository, PlatformParamRepo platformParamRepository,
			UserRepository userRepository, PasswordHistoryRepository passwordHistoryRepository) {
		this.passwordEncoder = passwordEncoder;
		this.orgRepository = orgRepository;
		this.departmentRepository = departmentRepository;
		this.platformParamRepository = platformParamRepository;
		this.userRepository = userRepository;
		this.passwordHistoryRepository = passwordHistoryRepository;
	}

	@PostConstruct
	public void init() throws IOException {
		intigrationSetting();
		createDepartment();
		createOrgIfNotFound();
		createAdminUserIfNotFound();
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
					new Department("Guardian minister", "DPT001", true, LocalDateTime.now(), true, false),
					new Department("Revenue department", "DPT002", true, LocalDateTime.now(), true, false));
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

					new PlatformParam("emailId", "contact@amelioratesolutions.com", "Official Email-id", "EMAILSEND",
							LocalDateTime.now()),
					new PlatformParam("AppPassword", "kamcbxexgsrcouii", "App Password", "EMAILSEND",
							LocalDateTime.now()),
					// fast to sms credential
					new PlatformParam(PlatformParam.SENDER_ID, "ROOT32", "SMS-Sender-Id", "SMSSEND",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.SENDER_ID_EC, "ROOTEC", "SMS-Sender-Id-EC", "SMSSEND",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.FLASH, "0", "App Password", "SMSSEND", LocalDateTime.now()),
					new PlatformParam(PlatformParam.OTP_AUTHORIZATION,
							"4tRpNj1GmhfUMqS6Qu8L3YkD5TlZc9bEniXrdy7VagHxJ0szvIXZKjCd9fHEaqRpLvgoIcyeiSP54D61",
							"SMS-Key", "SMSSEND", LocalDateTime.now()),
					new PlatformParam(PlatformParam.ROUTE, "dlt", "SMS-Route", "SMSSEND", LocalDateTime.now()),

					// images
					new PlatformParam(PlatformParam.LOGIN_SCREEN_IMAGE, null, "Login-Screen Image", "IMAGE",
							LocalDateTime.now()),
					new PlatformParam(PlatformParam.APP_LOGO, null, "App-Logo", "IMAGE", LocalDateTime.now())

			);
			platformParamRepository.saveAll(platformParams);
		}
	}

}
