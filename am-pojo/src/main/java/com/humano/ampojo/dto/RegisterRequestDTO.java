package com.humano.ampojo.dto;

import java.util.HashSet;
import java.util.Set;

import com.humano.ampojo.entity.Role;

public class RegisterRequestDTO {

	private Long id;
	private String name;
	private String email;
	private String mobile;
	private String password;

	private Set<Role> roles = new HashSet<>();

	public RegisterRequestDTO() {
		super();
	}

	public RegisterRequestDTO(Long id, String name, String email, String mobile, String password, Set<Role> roles) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.password = password;
		this.roles = roles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

}
