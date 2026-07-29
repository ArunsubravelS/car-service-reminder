package com.carservice.reminder.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.carservice.reminder.entity.Reminder;

public interface ReminderRepository extends JpaRepository<Reminder,Long>{

    List<Reminder> findByVehicleId(Long vehicleId);

}