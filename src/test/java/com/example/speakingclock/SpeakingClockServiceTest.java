package com.example.speakingclock;

import com.example.speakingclock.exception.InvalidTimeFormatException;
import com.example.speakingclock.service.SpeakingClockService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SpeakingClockServiceTest {

    private SpeakingClockService service;

    @Before
    public void setUp() {
        service = new SpeakingClockService();
    }

    @Test
    public void testMidnight() {
        assertEquals("It's Midnight", service.convertTimeToWords("00:00"));
    }

    @Test
    public void testMidday() {
        assertEquals("It's Midday", service.convertTimeToWords("12:00"));
    }

    @Test
    public void testRegularTime() {
        assertEquals("It's eight thirty four", service.convertTimeToWords("08:34"));
    }

    @Test(expected = InvalidTimeFormatException.class)
    public void testInvalidFormat() {
        service.convertTimeToWords("25:61");
    }
}
