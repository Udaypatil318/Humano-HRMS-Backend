package com.humano.humanoservice.util;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.humano.humanoservice.service.EmailService;

import jakarta.mail.MessagingException;

@Service
public class UtilService {

	private EmailService emailService;

	public UtilService(EmailService emailService) {
		this.emailService = emailService;
	}

	public Boolean isValidMobile(String credential) {
		String mobileNumberRegex = "^[0-9]{10}$";
		return Pattern.matches(mobileNumberRegex, credential);
	}

	public Boolean isValidEmail(String credential) {
		String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
		return credential != null && Pattern.matches(emailRegex, credential);
	}

	public Boolean isValidPassword(String password) {
		// At least 8 characters, one uppercase, one lowercase, one number, and one
		// special character
		String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
		return password.matches(passwordPattern);
	}

	public String generateRandomPassword() {
		final String upperCaseChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		final String lowerCaseChars = "abcdefghijklmnopqrstuvwxyz";
		final String digitChars = "0123456789";
		final String specialChars = "!@#$%^&*()-_=+";
		final String allChars = upperCaseChars + lowerCaseChars + digitChars + specialChars;

		SecureRandom random = new SecureRandom();
		StringBuilder password = new StringBuilder();

		// Ensure at least one character from each category
		password.append(upperCaseChars.charAt(random.nextInt(upperCaseChars.length())));
		password.append(lowerCaseChars.charAt(random.nextInt(lowerCaseChars.length())));
		password.append(digitChars.charAt(random.nextInt(digitChars.length())));
		password.append(specialChars.charAt(random.nextInt(specialChars.length())));

		// Fill the remaining characters randomly from all character sets
		for (int i = 4; i < 8; i++) { // Password length is 8 in this case
			password.append(allChars.charAt(random.nextInt(allChars.length())));
		}

		// Shuffle the characters to avoid predictable placement of characters from
		// categories
		return shuffleString(password.toString());
	}

	private String shuffleString(String input) {
		List<Character> characters = new ArrayList<>();
		for (char c : input.toCharArray()) {
			characters.add(c);
		}
		Collections.shuffle(characters);
		StringBuilder output = new StringBuilder();
		for (char c : characters) {
			output.append(c);
		}
		return output.toString();
	}

	public void emailSend(String to, String subject, String msg) throws MessagingException {
		emailService.sendEmail(to, subject, msg);
	}

	public String generateOtp() {
		int randomPin = (int) (Math.random() * 900000) + 100000;
		String otp = String.valueOf(randomPin);
		return otp;
	}

}
