package com.example.speakingclock.controller;

import com.example.speakingclock.service.SpeakingClockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/time")
public class UserTimeController {

    @Autowired
    private SpeakingClockService speakingClockService;

    @GetMapping("/convert")
    public String convertTime(@RequestParam String time) {
        return speakingClockService.convertTimeToWords(time);
    }
}
