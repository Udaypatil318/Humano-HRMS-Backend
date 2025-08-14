package com.humano.humanoservice.service;

import java.io.IOException;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.dto.LoginRequestDTO;
import com.humano.ampojo.dto.LoginResponseDTO;
import com.mashape.unirest.http.exceptions.UnirestException;

import jakarta.mail.MessagingException;

public interface AuthService {

	LoginResponseDTO verify(LoginRequestDTO loginRequest, Boolean markOtpAsVerified);

	GenericResponseEntity sendLoginOtp(LoginRequestDTO loginRequestDTO)
			throws MessagingException, IOException, UnirestException;

	GenericResponseEntity forgetPassword(LoginRequestDTO loginRequestDTO);

}
