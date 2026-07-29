package com.carservice.reminder.dto;

import java.time.LocalDate;

public class ReminderRequest {

    private Long vehicleId;

    private String reminderType;

    private LocalDate lastServiceDate;

    private Integer lastServiceKm;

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

	public LocalDate getLastServiceDate() {
		return lastServiceDate;
	}

	public void setLastServiceDate(LocalDate lastServiceDate) {
		this.lastServiceDate = lastServiceDate;
	}

	public Integer getLastServiceKm() {
		return lastServiceKm;
	}

	public void setLastServiceKm(Integer lastServiceKm) {
		this.lastServiceKm = lastServiceKm;
	}

    
}