package com.arenim.project.translator.domain.intervention;

import java.time.LocalDateTime;

public class CreateInterventionDO {

	private Long id;
	private String idcard;
	private String name;
	private String job;
	private String policeman;
	private String type;
	private LocalDateTime interventionDate;
	private String location;
	private String title;
	private String description;
	private String result;
	private String imageLink;
	private String modifiedBy;

	public CreateInterventionDO() {
	}

	public CreateInterventionDO(Long id, String idcard, String name, String job, String policeman, String type, LocalDateTime interventionDate, String location, String title, String description, String result, String imageLink, String modifiedBy) {
		this.id = id;
		this.idcard = idcard;
		this.name = name;
		this.job = job;
		this.policeman = policeman;
		this.type = type;
		this.interventionDate = interventionDate;
		this.location = location;
		this.title = title;
		this.description = description;
		this.result = result;
		this.imageLink = imageLink;
		this.modifiedBy = modifiedBy;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getIdcard() {
		return idcard;
	}

	public void setIdcard(String idcard) {
		this.idcard = idcard;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public String getPoliceman() {
		return policeman;
	}

	public void setPoliceman(String policeman) {
		this.policeman = policeman;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDateTime getInterventionDate() {
		return interventionDate;
	}

	public void setInterventionDate(LocalDateTime interventionDate) {
		this.interventionDate = interventionDate;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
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

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getImageLink() {
		return imageLink;
	}

	public void setImageLink(String imageLink) {
		this.imageLink = imageLink;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	@Override
	public String toString() {
		return "CreateInterventionDO{" +
			"id=" + id +
			", idcard='" + idcard + '\'' +
			", name='" + name + '\'' +
			", job='" + job + '\'' +
			", policeman='" + policeman + '\'' +
			", type='" + type + '\'' +
			", interventionDate=" + interventionDate +
			", location='" + location + '\'' +
			", title='" + title + '\'' +
			", description='" + description + '\'' +
			", result='" + result + '\'' +
			", imageLink='" + imageLink + '\'' +
			", modifiedBy='" + modifiedBy + '\'' +
			'}';
	}
}
