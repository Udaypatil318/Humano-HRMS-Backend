package com.humano.ampojo.entity;

import java.util.Date;

import org.springframework.security.core.GrantedAuthority;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.humano.ampojo.enums.PermissionTypeEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Permission implements GrantedAuthority {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String code;

	private String label;

	@Enumerated(EnumType.STRING)
	private PermissionTypeEnum type;

	@JsonIgnoreProperties(value = { "createdBy", "creationDate", "lastModifiedBy", "lastModifiedDate" })
	@ManyToOne
	private PermissionCategory permissionCategory;

	private Date createdDate;

	private Date updatedDate;

	public Permission(String code, String label, PermissionCategory permissionCategory) {
		super();
		this.code = code;
		this.label = label;
		this.permissionCategory = permissionCategory;

	}

	public Permission() {
		super();
	}

	@Override
	public String getAuthority() {
		return code;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public PermissionTypeEnum getType() {
		return type;
	}

	public void setType(PermissionTypeEnum type) {
		this.type = type;
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		final Permission privilege = (Permission) obj;
		if (!privilege.equals(privilege.code)) {
			return false;
		}
		return true;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public PermissionCategory getPermissionCategory() {
		return permissionCategory;
	}

	public void setPermissionCategory(PermissionCategory permissionCategory) {
		this.permissionCategory = permissionCategory;
	}

	public Permission(Long id, String code, String label, PermissionCategory permissionCategory, Date createdDate,
			Date updatedDate) {
		super();
		this.id = id;
		this.code = code;
		this.label = label;
		this.permissionCategory = permissionCategory;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
	}

	@Override
	public String toString() {
		return "Permission [id=" + id + ", code=" + code + ", label=" + label + ", permissionCategory="
				+ permissionCategory + ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + "]";
	}
}
