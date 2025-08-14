package com.humano.humanoservice.service;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.humano.ampojo.entity.Media;
import com.humano.ampojo.entity.PlatformParam;
import com.humano.configservice.repository.PlatformParamRepository;
import com.humano.humanoservice.exceptions.DataValidationException;
import com.humano.humanoservice.util.S3Service;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;

@Service
public class CommonFunction {

	Logger log = LoggerFactory.getLogger(CommonFunction.class);

	private final PlatformParamRepository platformParamRepository;
	private final S3Service s3Service;

	public CommonFunction(PlatformParamRepository platformParamRepository, S3Service s3Service) {
		this.platformParamRepository = platformParamRepository;
		this.s3Service = s3Service;
	}

	public Boolean checkValidMobile(String credential) {
		String mobileNumberRegex = "^[0-9]{10}$";
		Pattern pattern = Pattern.compile(mobileNumberRegex);
		Matcher matcher = pattern.matcher(credential);
		if (matcher.matches()) {
			return true;
		} else {
			return false;
		}
	}

	public Pageable buildPagable(Direction direction, int page, int size) {
		if (page < 0) {
			page = 0;
		}
		if (size < 0) {
			size = 25;
		}

		Pageable pageable = PageRequest.of(page, size, direction, "id");
		return pageable;
	}

	public String sMs(String phoneNumber, String otp) {
		PlatformParam routes = platformParamRepository.findByParamKey(PlatformParam.ROUTE);
		PlatformParam senderId = platformParamRepository.findByParamKey(PlatformParam.SENDER_ID);
		PlatformParam flash = platformParamRepository.findByParamKey(PlatformParam.FLASH);
		PlatformParam otpAuthorization = platformParamRepository.findByParamKey(PlatformParam.OTP_AUTHORIZATION);
		String flashValue = flash.getParamValue();
		String apiKey = otpAuthorization.getParamValue();
		String sId = senderId.getParamValue();
		String message = "164949"; // otp send templete id
		String variablesValues = otp;
		String route = routes.getParamValue();
		try {
			String encodedVariablesValues = URLEncoder.encode(variablesValues, "UTF-8");
			StringBuilder urlBuilder = new StringBuilder("https://www.fast2sms.com/dev/bulkV2")
					.append("?authorization=").append(apiKey).append("&route=").append(route).append("&sender_id=")
					.append(sId).append("&message=").append(message).append("&variables_values=")
					.append(encodedVariablesValues).append("&flash=").append(flashValue).append("&numbers=")
					.append(phoneNumber);

			@SuppressWarnings("rawtypes")
			HttpResponse response = Unirest.get(urlBuilder.toString())
					// "https://www.fast2sms.com/dev/bulkV2?authorization=4tRpNj1GmhfUMqS6Qu8L3YkD5TlZc9bEniXrdy7VagHxJ0szvIXZKjCd9fHEaqRpLvgoIcyeiSP54D61&route=dlt&sender_id=ROOT32&message=164949&variables_values=123456%7C&flash=0&numbers=9763035639";
					.header("cache-control", "no-cache").asString();

			System.out.println(response.getBody().toString());
			return response.getBody().toString();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// upload multiple files
	public List<Media> uploadMultipleFiles(List<Media> files) {
		List<Media> documentsToSave = new ArrayList<>();
		if (files != null && !files.isEmpty()) {

			for (Media media : files) {

				if (media.getLabel() != null && !media.getLabel().isBlank()) {
					media.setLabel(media.getLabel().trim());
				}

				if (media.getFileName() != null && !media.getFileName().isBlank() && media.getBase64() != null
						&& !media.getBase64().isBlank()) {
					media.setFileName(media.getFileName().trim());

					try {
						String url = s3Service.uploadBase64File(media.getBase64(), media.getFileName());
						Media mediaSave = new Media();
						mediaSave.setUrl(url);
						mediaSave.setFileName(media.getFileName());
						mediaSave.setLabel(media.getLabel());

						documentsToSave.add(mediaSave);

					} catch (Exception e) {
						log.error("Error uploading file ", e);
						throw new DataValidationException("Failed to upload file. : " + media.getFileName());
					}
				}
			}
		}
		return documentsToSave;
	}

	// File to base 64
	public String convertFileToBase64(String imagePath) throws IOException {
		File imageFile = new File(imagePath);
		if (!imageFile.exists() || !imageFile.isFile()) {
			throw new IOException("File not found or is not a valid file: " + imagePath);
		}

		byte[] imageBytes = Files.readAllBytes(imageFile.toPath());
		return Base64.getEncoder().encodeToString(imageBytes);
	}

	public String convertActualFileToBase64(File file) throws IOException {
		byte[] fileContent = Files.readAllBytes(file.toPath());
		return Base64.getEncoder().encodeToString(fileContent);
	}

	public String convertFileFromClasspathResourceToBase64(String classpathPath) throws IOException {
		ClassPathResource resource = new ClassPathResource(classpathPath);

		if (!resource.exists()) {
			throw new IOException("File not found in classpath: " + classpathPath);
		}

		byte[] bytes = resource.getInputStream().readAllBytes();
		return Base64.getEncoder().encodeToString(bytes);
	}

	public static Boolean isValidPincode(String pincode) {
		if (pincode == null) {
			return false;
		}
		// Regex: 6 digits, first digit should be 1-9 (not 0)
		return pincode.matches("^[1-9][0-9]{5}$");
	}
}
