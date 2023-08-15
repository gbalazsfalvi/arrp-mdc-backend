package com.arenim.project.translator.domain.intervention;

import java.time.LocalDateTime;
import java.util.List;

public class PageInterventionsSearchDO {

	private String value;
	private List<Long> ids = null;
	private String idcard;
	private String job;
	private String policeman;
	private String type;
	private LocalDateTime fromDate;
	private LocalDateTime toDate;

	public PageInterventionsSearchDO() {
	}

	public PageInterventionsSearchDO(String value, List<Long> ids, String idcard, String job, String policeman, String type, LocalDateTime fromDate, LocalDateTime toDate) {
		this.value = value;
		this.ids = ids;
		this.idcard = idcard;
		this.job = job;
		this.policeman = policeman;
		this.type = type;
		this.fromDate = fromDate;
		this.toDate = toDate;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public List<Long> getIds() {
		return ids;
	}

	public void setIds(List<Long> ids) {
		this.ids = ids;
	}

	public String getIdcard() {
		return idcard;
	}

	public void setIdcard(String idcard) {
		this.idcard = idcard;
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

	public LocalDateTime getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDateTime fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDateTime getToDate() {
		return toDate;
	}

	public void setToDate(LocalDateTime toDate) {
		this.toDate = toDate;
	}
}
