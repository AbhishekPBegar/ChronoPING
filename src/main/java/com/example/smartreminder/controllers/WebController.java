package com.example.smartreminder.controllers;

//package com.example.smartreminder.controller;

import com.example.smartreminder.entities.Reminder;
import com.example.smartreminder.repositories.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Autowired
    private ReminderRepository reminderRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("reminders", reminderRepository.findAll());
        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("reminder", new Reminder());
        return "add";
    }

    @PostMapping("/add")
    public String addReminder(@ModelAttribute Reminder reminder) {
        reminderRepository.save(reminder);
        reminderRepository.save(reminder);
        reminder.setStatus("PENDING"); 
        return "redirect:/";
    }
}
