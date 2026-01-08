package com.example.smartreminder.scheduler;

import com.example.smartreminder.entities.Reminder;
import com.example.smartreminder.repositories.ReminderRepository;
import com.example.smartreminder.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ReminderScheduler {
	
	private static final Logger logger = LoggerFactory.getLogger(ReminderScheduler.class);

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private EmailService emailService;

    @Scheduled(fixedRate = 60000) 
    public void checkAndSendReminders() {

        logger.info("Scheduler check running at {}", LocalDateTime.now());

        LocalDateTime now = LocalDateTime.now();

        List<Reminder> pendingReminders = reminderRepository.findByStatus("PENDING");

        for (Reminder reminder : pendingReminders) {

            if (!reminder.getReminderTime().isAfter(now)) {
                try {
                    emailService.sendSimpleMessage(
                            reminder.getEmail(),
                            "Reminder: " + reminder.getTitle(),
                            reminder.getMessage()
                    );

                    reminder.setStatus("SENT"); 

                } catch (Exception e) {
                    reminder.setStatus("FAILED"); 
                    logger.error("Failed to send email for reminder id {}", reminder.getId(), e);
                }

                reminderRepository.save(reminder);
            }
        }
    }

    }

