package com.example.smartreminder.repositories;
import java.util.List; 
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartreminder.entities.Reminder;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByStatus(String status);
}
