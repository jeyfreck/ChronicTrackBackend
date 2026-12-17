package com.chronicktrack.chronictrack.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chronicktrack.chronictrack.entity.Reminder;
import com.chronicktrack.chronictrack.entity.Treatment;
import com.chronicktrack.chronictrack.entity.User;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByTreatment(Treatment treatment);
    List<Reminder> findByUserAndDateTimeBetween(User user, LocalDateTime startDate, LocalDateTime endDate);
    List<Reminder> findByUserAndDateTimeAfter(User user, LocalDateTime date);
}
