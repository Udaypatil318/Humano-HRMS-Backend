package com.humano.humanoservice.serviceImpl;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.dto.LoginRequestDTO;
import com.humano.ampojo.dto.LoginResponseDTO;
import com.humano.ampojo.entity.Otp;
import com.humano.ampojo.entity.PasswordHistory;
import com.humano.ampojo.entity.User;
import com.humano.configservice.security.JwtService;
import com.humano.humanoservice.exceptions.DataValidationException;
import com.humano.humanoservice.repository.OtpRepository;
import com.humano.humanoservice.repository.PasswordHistoryRepository;
import com.humano.humanoservice.repository.UserRepository;
import com.humano.humanoservice.service.AuthService;
import com.humano.humanoservice.util.UtilService;
import com.mashape.unirest.http.exceptions.UnirestException;

import jakarta.mail.MessagingException;

@Service
public class AuthServiceImpl implements AuthService {

	private UserRepository userRepo;

	AuthenticationManager authManager;

	private OtpRepository otpRepository;

	private UtilService utilService;

	private PasswordEncoder passwordEncoder;

	private PasswordHistoryRepository passwordHistoryRepository;

	private JwtService jwtService;

	public AuthServiceImpl(UserRepository userRepo, AuthenticationManager authManager, OtpRepository otpRepository,
			UtilService utilService, JwtService jwtService, PasswordEncoder passwordEncoder,
			PasswordHistoryRepository passwordHistoryRepository) {
		this.userRepo = userRepo;
		this.authManager = authManager;
		this.otpRepository = otpRepository;
		this.utilService = utilService;
		this.jwtService = jwtService;
		this.passwordEncoder = passwordEncoder;
		this.passwordHistoryRepository = passwordHistoryRepository;
	}

	public LoginResponseDTO verify(LoginRequestDTO loginRequestDTO, Boolean markOtpAsVerified) {

		LoginResponseDTO lr = new LoginResponseDTO();
		String username = loginRequestDTO.getUsername();
		User dbUser;
		Boolean isAuthenticated = false;
		String jwt = null;

		if (loginRequestDTO.getUsername() == null || loginRequestDTO.getUsername().isBlank()) {
			throw new DataValidationException("Email or mobile required.");
		}
		if (utilService.isValidEmail(username)) {
			dbUser = userRepo.findByEmail(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else if (utilService.isValidMobile(username)) {
			dbUser = userRepo.findByMobile(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else {
			throw new DataValidationException("Invalid credentials.");
		}

		jwt = jwtService.generateToken(dbUser.getUuid());

		// password or otp
		Boolean isPassword = null;
		if (loginRequestDTO.getPassword() != null && !loginRequestDTO.getPassword().isBlank()) {
			isPassword = true;
		} else if (loginRequestDTO.getOtp() != null && !loginRequestDTO.getOtp().isBlank()) {
			isPassword = false;
		} else {
			throw new DataValidationException("Please provide password or otp.");
		}

		Authentication authentication = null;

		if (isPassword) {

			try {
				authentication = authManager
						.authenticate(new UsernamePasswordAuthenticationToken(dbUser, loginRequestDTO.getPassword()));
			} catch (BadCredentialsException e) {
				throw new DataValidationException("Bad credentials.");
			}

			isAuthenticated = authentication.isAuthenticated();

		} else if (!isPassword) {
			verifyEmailOrMobileOtp(username, markOtpAsVerified, loginRequestDTO, isAuthenticated);
		} else {
			throw new DataValidationException("Something went wrong.");
		}

		if (dbUser.getIsActive() == false) {
			throw new DataValidationException("Unable to login.Please contact to your organization admin");
		}

		lr.setToken(jwt);
		lr.setName(dbUser.getName());
		lr.setEmail(dbUser.getEmail());
		lr.setMobile(dbUser.getMobile());
		lr.setIsPasswordChanged(dbUser.getIsPasswordChanged());

		return lr;
	}

	private void verifyEmailOrMobileOtp(String username, Boolean markOtpAsVerified, LoginRequestDTO loginRequestDTO,
			Boolean isAuthenticated) {

		markOtpAsVerified = true;
		Optional<Otp> otpOptional = otpRepository.findByUsername(username);
		if (otpOptional.isEmpty()) {
			throw new DataValidationException("Please verify OTP.");
		}
		Otp otpDb = otpOptional.get();
		if (!loginRequestDTO.getOtp().equals(otpDb.getOtp())) {
			throw new DataValidationException("Invalid OTP.");
		}

		Date otpSentDate = otpDb.getCreatedDate();
		Boolean isValid = isOtpValid(otpSentDate);

		if (!isValid) {
			throw new DataValidationException("OTP Expired.");
		}

		if (otpDb.getIsVerfied() == true) {
			throw new DataValidationException("OTP already used.");
		}

		isAuthenticated = true;

		if (markOtpAsVerified.equals(true)) {
			otpDb.setIsVerfied(true);
			otpRepository.save(otpDb);
		}

	}

	@Override
	public GenericResponseEntity sendLoginOtp(LoginRequestDTO loginRequestDTO)
			throws MessagingException, IOException, UnirestException {

		String username = loginRequestDTO.getUsername();
		User dbUser;

		Boolean isMobile = null;
		if (utilService.isValidEmail(username)) {
			isMobile = false;
			dbUser = userRepo.findByEmail(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else if (utilService.isValidMobile(username)) {
			isMobile = true;
			dbUser = userRepo.findByMobile(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else {
			throw new DataValidationException("Invalid credentials.");
		}

		Optional<Otp> otpOptional = otpRepository.findByUsername(username);
		String OTP = utilService.generateOtp();
		if (otpOptional.isPresent()) {
			Otp dbUserOtp = otpOptional.get();
			dbUserOtp.setOtp(OTP);
			dbUserOtp.setIsVerfied(false);
			dbUserOtp.setCreatedDate(new Date());
			otpRepository.save(dbUserOtp);
		} else {
			Otp userOtp = new Otp();
			userOtp.setUsername(username);
			userOtp.setOtp(OTP);
			userOtp.setIsVerfied(false);
			userOtp.setCreatedDate(new Date());
			otpRepository.save(userOtp);
		}

		String message = "Otp sent successfully.";
		if (isMobile) {

			// send SMS
//			 String to = dbUser.getMobile();
//			 String sendSms = commonFunction.sMs(to, OTP);
//			if (sendSms == null) {
//				throw new DataValidationException("Failed To Send SMS!");
//			}

			message = message + OTP;
		} else {

			// send mail
			String to = dbUser.getEmail();
			String subject = "Login-OTP";
			String msg = "\n Username :" + dbUser.getEmail() + "\n Login OTP :" + OTP;

			try {
				utilService.emailSend(to, subject, msg);
			} catch (MessagingException e) {
				e.printStackTrace();
			}
		}

		return new GenericResponseEntity(200, message);
	}

	@Override
	public GenericResponseEntity forgetPassword(LoginRequestDTO loginRequestDTO) {
		if (loginRequestDTO.getUsername() == null || loginRequestDTO.getUsername().isBlank()) {
			throw new DataValidationException("Username required.");
		}
		if (loginRequestDTO.getPassword() == null || loginRequestDTO.getPassword().isBlank()) {
			throw new DataValidationException("Password required.");
		}
		if (loginRequestDTO.getOtp() == null || loginRequestDTO.getOtp().isBlank()) {
			throw new DataValidationException("OTP required");
		}
		if (utilService.isValidPassword(loginRequestDTO.getPassword()) == false) {
			throw new DataValidationException("Week password.");
		}

		String username = loginRequestDTO.getUsername();
		User dbUser;

		if (utilService.isValidEmail(username)) {
			dbUser = userRepo.findByEmail(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else if (utilService.isValidMobile(username)) {
			dbUser = userRepo.findByMobile(username)
					.orElseThrow(() -> new DataValidationException("Invalid credentials."));
		} else {
			throw new DataValidationException("Invalid credentials.");
		}

		Optional<Otp> otpOptional = otpRepository.findByUsername(username);
		if (otpOptional.isEmpty()) {
			throw new DataValidationException("Otp verification failed.");
		}

		// verify otp
		Otp otpDb = otpOptional.get();
		if (!loginRequestDTO.getOtp().equals(otpDb.getOtp())) {
			throw new DataValidationException("Invalid OTP.");
		}

		Date otpSentDate = otpDb.getCreatedDate();
		Boolean isValid = isOtpValid(otpSentDate);

		if (!isValid) {
			throw new DataValidationException("OTP Expired.");
		}

		if (otpDb.getIsVerfied() == true) {
			throw new DataValidationException("OTP already used.");
		}

		// Fetch the last 3 passwords for the user
		List<PasswordHistory> passwordHistories = passwordHistoryRepository
				.findTop3ByUserOrderByCreatedDateDesc(dbUser);

		// Check if the new password matches any of the last 3
		for (PasswordHistory passwordHistory : passwordHistories) {
			if (passwordEncoder.matches(loginRequestDTO.getPassword(), passwordHistory.getPassword())) {
				throw new DataValidationException("You cannot reuse any of your last 3 passwords.");
			}
		}

		otpDb.setIsVerfied(true);
		otpRepository.save(otpDb);

		// Update the user's password
		String newPassword = loginRequestDTO.getPassword();
		dbUser.setPassword(passwordEncoder.encode(newPassword));
		dbUser.setIsPasswordChanged(true);
		userRepo.save(dbUser);

		// Add the new password to the password history
		PasswordHistory newPasswordHistory = new PasswordHistory();
		newPasswordHistory.setUser(dbUser);
		newPasswordHistory.setPassword(dbUser.getPassword());
		newPasswordHistory.setCreatedDate(new Date());
		passwordHistoryRepository.save(newPasswordHistory);

		// Ensure that only 3 passwords are stored
		if (passwordHistories.size() >= 3) {
			PasswordHistory oldestPassword = passwordHistories.get(passwordHistories.size() - 1); // Oldest is the last
																									// in the list
			passwordHistoryRepository.delete(oldestPassword); // Remove the oldest one
		}

		// send mail for change password
		String to = dbUser.getEmail();
		String subject = "Password Changed Successfully";
		String msg = " \n Username :" + dbUser.getEmail() + " \n New Password :" + newPassword;

		try {
			utilService.emailSend(to, subject, msg);
		} catch (MessagingException e) {
			e.printStackTrace();
		}
		return new GenericResponseEntity(200, "Password Changed successfully");

	}

	public boolean isOtpValid(Date otpSentDate) {
		// Convert java.util.Date to LocalDateTime
		LocalDateTime otpSentTime = otpSentDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

		LocalDateTime now = LocalDateTime.now();
		Duration duration = Duration.between(otpSentTime, now);

		// Check if the difference is within 5 minutes (300 seconds)
		return duration.toMinutes() <= 5;
	}

}
