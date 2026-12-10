package com.example.petpal.dto;

import com.example.petpal.entity.Timeslot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record TimeslotResponse(Long id, LocalDateTime startTime, LocalDateTime endTime) {

    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEE, MMM d, yyyy");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("h:mm a");
    private static final DateTimeFormatter FULL = DateTimeFormatter.ofPattern("EEE, MMM d, yyyy h:mm a");

    public static TimeslotResponse from(Timeslot timeslot) {
        return new TimeslotResponse(timeslot.getId(), timeslot.getStartTime(), timeslot.getEndTime());
    }

    public String label() {
        if (startTime.toLocalDate().equals(endTime.toLocalDate())) {
            return startTime.format(DAY) + " " + startTime.format(TIME) + " - " + endTime.format(TIME);
        }
        return startTime.format(FULL) + " - " + endTime.format(FULL);
    }
}
