package com.carservice.reminder.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carservice.reminder.dto.ReminderRequest;
import com.carservice.reminder.dto.ReminderResponse;
import com.carservice.reminder.entity.Reminder;
import com.carservice.reminder.repository.ReminderRepository;

@Service
public class ReminderService {

    private final ReminderRepository repository;

    public ReminderService(ReminderRepository repository) {
        this.repository = repository;
    }

    public ReminderResponse createReminder(ReminderRequest request) {

        Reminder reminder = new Reminder();

        reminder.setVehicleId(request.getVehicleId());
        reminder.setReminderType(request.getReminderType());
        reminder.setLastServiceDate(request.getLastServiceDate());
        reminder.setLastServiceKm(request.getLastServiceKm());

        // Business Logic
        reminder.setNextServiceDate(request.getLastServiceDate().plusMonths(6));
        reminder.setNextServiceKm(request.getLastServiceKm() + 10000);

        reminder.setStatus(calculateStatus(reminder.getNextServiceDate()));

        Reminder savedReminder = repository.save(reminder);

        return mapToResponse(savedReminder);
    }

    public List<ReminderResponse> getAllReminders(Long vehicleId) {

        List<Reminder> reminders = repository.findByVehicleId(vehicleId);

        List<ReminderResponse> responseList = new ArrayList<>();

        for (Reminder reminder : reminders) {

            reminder.setStatus(calculateStatus(reminder.getNextServiceDate()));

            responseList.add(mapToResponse(reminder));
        }

        return responseList;
    }

    public ReminderResponse getReminderById(Long id) {

        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        reminder.setStatus(calculateStatus(reminder.getNextServiceDate()));

        return mapToResponse(reminder);
    }

    public ReminderResponse updateReminder(Long id, ReminderRequest request) {

        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        reminder.setVehicleId(request.getVehicleId());
        reminder.setReminderType(request.getReminderType());
        reminder.setLastServiceDate(request.getLastServiceDate());
        reminder.setLastServiceKm(request.getLastServiceKm());

        reminder.setNextServiceDate(request.getLastServiceDate().plusMonths(6));
        reminder.setNextServiceKm(request.getLastServiceKm() + 10000);

        reminder.setStatus(calculateStatus(reminder.getNextServiceDate()));

        Reminder updatedReminder = repository.save(reminder);

        return mapToResponse(updatedReminder);
    }

    public String deleteReminder(Long id) {

        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        repository.delete(reminder);

        return "Reminder deleted successfully";
    }

    private ReminderResponse mapToResponse(Reminder reminder) {

        ReminderResponse response = new ReminderResponse();

        response.setId(reminder.getId());
        response.setVehicleId(reminder.getVehicleId());
        response.setReminderType(reminder.getReminderType());
        response.setNextServiceDate(reminder.getNextServiceDate());
        response.setNextServiceKm(reminder.getNextServiceKm());
        response.setStatus(reminder.getStatus());

        return response;
    }

    private String calculateStatus(LocalDate nextServiceDate) {

        LocalDate today = LocalDate.now();

        if (today.isAfter(nextServiceDate)) {
            return "OVERDUE";
        }

        if (today.plusDays(15).isAfter(nextServiceDate)) {
            return "DUE";
        }

        return "UPCOMING";
    }

}