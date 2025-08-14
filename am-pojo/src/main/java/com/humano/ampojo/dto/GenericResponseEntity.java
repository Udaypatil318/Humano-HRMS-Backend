package com.humano.ampojo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(value = Include.NON_NULL)
public class GenericResponseEntity {
	private Integer code;
	private String message;
	private Long id;

	public GenericResponseEntity() {
		super();
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public GenericResponseEntity(Integer code, String message) {
		super();
		this.code = code;
		this.message = message;
	}

	public GenericResponseEntity(Integer code, String message, Long id) {
		super();
		this.code = code;
		this.message = message;
		this.id = id;
	}

}
