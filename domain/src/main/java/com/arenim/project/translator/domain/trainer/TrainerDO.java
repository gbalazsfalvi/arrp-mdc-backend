package com.arenim.project.translator.domain.trainer;

import java.time.LocalDateTime;

public class TrainerDO {
	private Long id;
	private String policeman;
	private String job;
	private String title;
	private String description;
	private String createdBy;
	private LocalDateTime created;

	public TrainerDO() {
	}

	public TrainerDO(Long id, String policeman, String job, String title, String description, String createdBy, LocalDateTime created) {
		this.id = id;
		this.policeman = policeman;
		this.job = job;
		this.title = title;
		this.description = description;
		this.createdBy = createdBy;
		this.created = created;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
}
