package com.sofzenix.apmsofzenix.entity;

public class ProjectReportDTO {

    private Long id;
    private String name;
    private Long totalTasks;
    private Long completed;
    private Long pending;
    private Double totalHours;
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
	public Long getTotalTasks() {
		return totalTasks;
	}
	public void setTotalTasks(Long totalTasks) {
		this.totalTasks = totalTasks;
	}
	public Long getCompleted() {
		return completed;
	}
	public void setCompleted(Long completed) {
		this.completed = completed;
	}
	public Long getPending() {
		return pending;
	}
	public void setPending(Long pending) {
		this.pending = pending;
	}
	public Double getTotalHours() {
		return totalHours;
	}
	public void setTotalHours(Double totalHours) {
		this.totalHours = totalHours;
	}

    // getters setters
}
