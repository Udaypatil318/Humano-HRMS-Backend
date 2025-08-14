package com.humano.ampojo.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class PlatformParam {

	public static final String ROUTE = "ROUTE";
	public static final String SENDER_ID = "SENDER_ID";
	public static final String SENDER_ID_EC = "SENDER_ID_EC";
	public static final String FLASH = "FLASH";
	public static final String OTP_AUTHORIZATION = "OTP_AUTHORIZATION";
	public static final String LOGIN_SCREEN_IMAGE = "LOGIN_SCREEN_IMAGE";
	public static final String APP_LOGO = "APP_LOGO";
	
	
	public static final String TYPE_IMAGE= "IMAGE";
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true)
	private String paramKey;

	@Column(columnDefinition = "MEDIUMTEXT")
	private String paramValue;

	private String name;
	private String type;

	private LocalDateTime createdDate;

	@ManyToOne
	@JsonIncludeProperties({ "id", "name", "marathiName" })
	private User updatedBy;
	private LocalDateTime updatedDate;

	@OneToOne
	private Media file;

	public PlatformParam() {
		super();
	}

	public PlatformParam(String paramKey, String paramValue, String name, String type, LocalDateTime createdDate) {
		super();
		this.paramKey = paramKey;
		this.paramValue = paramValue;
		this.name = name;
		this.type = type;
		this.createdDate = createdDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getParamKey() {
		return paramKey;
	}

	public void setParamKey(String paramKey) {
		this.paramKey = paramKey;
	}

	public String getParamValue() {
		return paramValue;
	}

	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Media getFile() {
		return file;
	}

	public void setFile(Media file) {
		this.file = file;
	}

	public User getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(User updatedBy) {
		this.updatedBy = updatedBy;
	}

	@Override
	public String toString() {
		return "PlatformParam [id=" + id + ", paramKey=" + paramKey + ", paramValue=" + paramValue + ", name=" + name
				+ ", type=" + type + ", file=" + file + "]";
	}

}
