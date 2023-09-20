package com.arenim.project.translator.domain.files;

import java.time.LocalDateTime;

public class FilesDO {
	private Long id;
	private String policeman;
	private String job;
	private Boolean secret;
	private String title;
	private String description;
	private LocalDateTime created;
	private LocalDateTime lastModified;
	private String modifiedBy;
	private String secretCode;
	private Boolean hasSecretCode;

	public FilesDO() {
	}

	public FilesDO(Long id, String policeman, String job, Boolean secret, String title, String description, LocalDateTime created, LocalDateTime lastModified, String modifiedBy, String secretCode, Boolean hasSecretCode) {
		this.id = id;
		this.policeman = policeman;
		this.job = job;
		this.secret = secret;
		this.title = title;
		this.description = description;
		this.created = created;
		this.lastModified = lastModified;
		this.modifiedBy = modifiedBy;
		this.secretCode = secretCode;
		this.hasSecretCode = hasSecretCode;
	}

	public String getSecretCode() {
		return secretCode;
	}

	public void setSecretCode(String secretCode) {
		this.secretCode = secretCode;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPoliceman() {
		return policeman;
	}

	public void setPoliceman(String policeman) {
		this.policeman = policeman;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public Boolean getSecret() {
		return secret;
	}

	public void setSecret(Boolean secret) {
		this.secret = secret;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getCreated() {
		return created;
	}

	public void setCreated(LocalDateTime created) {
		this.created = created;
	}

	public LocalDateTime getLastModified() {
		return lastModified;
	}

	public void setLastModified(LocalDateTime lastModified) {
		this.lastModified = lastModified;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Boolean getHasSecretCode() {
		return hasSecretCode;
	}

	public void setHasSecretCode(Boolean hasSecretCode) {
		this.hasSecretCode = hasSecretCode;
	}

	@Override
	public String toString() {
		return "FilesDO{" +
			"id=" + id +
			", policeman='" + policeman + '\'' +
			", job='" + job + '\'' +
			", secret=" + secret +
			", title='" + title + '\'' +
			", description='" + description + '\'' +
			", created=" + created +
			", lastModified=" + lastModified +
			", modifiedBy='" + modifiedBy + '\'' +
			", secretCode='" + secretCode + '\'' +
			", hasSecretCode=" + hasSecretCode +
			'}';
	}
}
