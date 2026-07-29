package com.carservice.reminder.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carservice.reminder.dto.ReminderRequest;
import com.carservice.reminder.dto.ReminderResponse;
import com.carservice.reminder.service.ReminderService;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping
    public ReminderResponse createReminder(
            @RequestBody ReminderRequest request) {

        return reminderService.createReminder(request);
    }

    @GetMapping
    public List<ReminderResponse> getAllReminders(
            @RequestParam Long vehicleId) {

        return reminderService.getAllReminders(vehicleId);
    }

    @GetMapping("/{id}")
    public ReminderResponse getReminderById(
            @PathVariable Long id) {

        return reminderService.getReminderById(id);
    }

    @PutMapping("/{id}")
    public ReminderResponse updateReminder(
            @PathVariable Long id,
            @RequestBody ReminderRequest request) {

        return reminderService.updateReminder(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteReminder(
            @PathVariable Long id) {

        return reminderService.deleteReminder(id);
    }

}