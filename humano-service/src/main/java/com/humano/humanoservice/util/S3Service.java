//\package com.humano.humanoservice.util;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.nio.file.Paths;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.Base64;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import com.humano.humanoservice.config.MimeTypeUtil;
//
//import software.amazon.awssdk.core.ResponseBytes;
//import software.amazon.awssdk.core.sync.RequestBody;
//import software.amazon.awssdk.services.s3.S3Client;
//import software.amazon.awssdk.services.s3.model.GetObjectRequest;
//import software.amazon.awssdk.services.s3.model.GetObjectResponse;
//import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
//import software.amazon.awssdk.services.s3.model.PutObjectRequest;
//
//@Service
//public class S3Service {
//
//	@Value("${aws.s3.bucket-name}")
//	private String bucketName;
//
//	@Value("${aws.s3.region}")
//	private String region;
//
//	@Value("${app.env}")
//	private String environment;
//
//	private final S3Client s3Client;
//
//	public S3Service(S3Client s3Client) {
//		this.s3Client = s3Client;
//	}
//
//	// upload
//	public String uploadBase64File(String base64Data, String fileName, String customFolder) {
//		if (base64Data.contains(",")) {
//			base64Data = base64Data.split(",")[1];
//		}
//
//		byte[] fileBytes = Base64.getDecoder().decode(base64Data);
//
//		String contentType = MimeTypeUtil.getMimeTypeFromFileName(fileName);
//
//		// Base path: public/{env}
//		String basePath = "public/" + environment;
//
//		// Final path: basePath + customFolder (if provided)
//		String fullPath = basePath;
//		if (customFolder != null && !customFolder.isBlank()) {
//			// Ensure no leading slash
//			if (customFolder.startsWith("/")) {
//				customFolder = customFolder.substring(1);
//			}
//			fullPath = fullPath + "/" + customFolder;
//		}
//
//		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmssSSS")); // e.g.,
//																											// 20250627_131523123
//
//		String key = basePath + "/" + timestamp + "_" + fileName;
//
//		PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(bucketName).key(key)
//				.contentType(contentType).acl(ObjectCannedACL.PUBLIC_READ).build();
//
//		s3Client.putObject(putObjectRequest, RequestBody.fromBytes(fileBytes));
//
//		return getPublicUrl(key);
//	}
//
//	public String getPublicUrl(String key) {
//		return "https://" + bucketName + ".s3." + region + ".amazonaws.com/" + key;
//	}
//
//	public String uploadBase64File(String base64Data, String fileName) {
//		return uploadBase64File(base64Data, fileName, null);
//	}
//
//	// download
//	public byte[] downloadAsByteArray(String fileUrl) {
//		// Extract key from full URL
//		String key = extractKeyFromUrl(fileUrl);
//
//		GetObjectRequest getObjectRequest = GetObjectRequest.builder().bucket(bucketName).key(key).build();
//
//		ResponseBytes<GetObjectResponse> objectBytes = s3Client.getObjectAsBytes(getObjectRequest);
//
//		return objectBytes.asByteArray();
//	}
//
//	private String extractKeyFromUrl(String fileUrl) {
//		String baseUrl = "https://" + bucketName + ".s3." + region + ".amazonaws.com/";
//		if (fileUrl.startsWith(baseUrl)) {
//			return fileUrl.substring(baseUrl.length());
//		} else {
//			throw new IllegalArgumentException("Invalid S3 URL: " + fileUrl);
//		}
//	}
//
//	public File downloadAsFile(String fileUrl) {
//		String key = extractKeyFromUrl(fileUrl);
//
//		GetObjectRequest getObjectRequest = GetObjectRequest.builder().bucket(bucketName).key(key).build();
//
//		ResponseBytes<GetObjectResponse> objectBytes = s3Client.getObjectAsBytes(getObjectRequest);
//
//		// Create a temp file (with same name as in S3 key)
//		String fileName = Paths.get(key).getFileName().toString();
//		File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);
//
//		try (FileOutputStream fos = new FileOutputStream(tempFile)) {
//			fos.write(objectBytes.asByteArray());
//		} catch (IOException e) {
//			throw new RuntimeException("Failed to write downloaded file to temp location", e);
//		}
//
//		return tempFile;
//	}
//
//}
