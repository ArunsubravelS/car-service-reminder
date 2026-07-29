package com.carservice.reminder.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="reminders")
public class Reminder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vehicleId;

    private String reminderType;

    private LocalDate lastServiceDate;

    private LocalDate nextServiceDate;

    private Integer lastServiceKm;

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

	public LocalDate getLastServiceDate() {
		return lastServiceDate;
	}

	public void setLastServiceDate(LocalDate lastServiceDate) {
		this.lastServiceDate = lastServiceDate;
	}

	public LocalDate getNextServiceDate() {
		return nextServiceDate;
	}

	public void setNextServiceDate(LocalDate nextServiceDate) {
		this.nextServiceDate = nextServiceDate;
	}

	public Integer getLastServiceKm() {
		return lastServiceKm;
	}

	public void setLastServiceKm(Integer lastServiceKm) {
		this.lastServiceKm = lastServiceKm;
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

    // Generate Getters & Setters
    
}