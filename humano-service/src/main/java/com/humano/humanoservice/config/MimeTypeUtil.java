package com.humano.humanoservice.config;

public class MimeTypeUtil {
	public static String getMimeTypeFromFileName(String fileName) {
		String extension = "";

		int dotIndex = fileName.lastIndexOf('.');
		if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
			extension = fileName.substring(dotIndex + 1).toLowerCase();
		}

		return switch (extension) {
		case "jpg", "jpeg" -> "image/jpeg";
		case "png" -> "image/png";
		case "gif" -> "image/gif";
		case "bmp" -> "image/bmp";
		case "webp" -> "image/webp";
		case "pdf" -> "application/pdf";
		case "doc" -> "application/msword";
		case "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
		case "xls" -> "application/vnd.ms-excel";
		case "xlsx" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
		case "txt" -> "text/plain";
		case "csv" -> "text/csv";
		case "zip" -> "application/zip";
		case "rar" -> "application/vnd.rar";
		case "mp3" -> "audio/mpeg";
		case "wav" -> "audio/wav";
		case "mp4" -> "video/mp4";
		case "mov" -> "video/quicktime";
		default -> "application/octet-stream"; // fallback for unknown
		};
	}
}
