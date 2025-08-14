package com.humano.humanoservice.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.dto.LoginRequestDTO;
import com.humano.ampojo.dto.LoginResponseDTO;
import com.humano.humanoservice.service.AuthService;
import com.mashape.unirest.http.exceptions.UnirestException;

import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	@Transactional
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
		LoginResponseDTO lr = authService.verify(loginRequest, false);
		return new ResponseEntity<>(lr, HttpStatus.OK);

	}

	@PostMapping("/login-office-branch")
	@Transactional
	public ResponseEntity<LoginResponseDTO> loginByOfficeOrBranch(@RequestBody LoginRequestDTO loginRequest) {
		LoginResponseDTO lr = authService.verify(loginRequest, true);
		return new ResponseEntity<>(lr, HttpStatus.OK);

	}

	@PostMapping("/sendLoginOtp")
	public ResponseEntity<GenericResponseEntity> sendLoginOtp(@RequestBody LoginRequestDTO loginRequestDTO)
			throws MessagingException, IOException, UnirestException {
		GenericResponseEntity gre = authService.sendLoginOtp(loginRequestDTO);
		return new ResponseEntity<>(gre, HttpStatus.OK);
	}

	@PostMapping("/forgetPassword")
	public ResponseEntity<GenericResponseEntity> forgetPassword(@RequestBody LoginRequestDTO loginRequestDTO) {
		GenericResponseEntity gre = authService.forgetPassword(loginRequestDTO);
		return new ResponseEntity<>(gre, HttpStatus.OK);
	}
}
