package com.carservice.reminder.dto;

import java.time.LocalDate;

public class ReminderResponse {

    private Long id;

    private Long vehicleId;

    private String reminderType;

    private LocalDate nextServiceDate;

    private Integer nextServiceKm;

    private String status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getReminderType() {
		return reminderType;
	}

	public void setReminderType(String reminderType) {
		this.reminderType = reminderType;
	}

	public LocalDate getNextServiceDate() {
		return nextServiceDate;
	}

	public void setNextServiceDate(LocalDate nextServiceDate) {
		this.nextServiceDate = nextServiceDate;
	}

	public Integer getNextServiceKm() {
		return nextServiceKm;
	}

	public void setNextServiceKm(Integer nextServiceKm) {
		this.nextServiceKm = nextServiceKm;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
}