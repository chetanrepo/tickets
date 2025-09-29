package com.plurulsight.springboot.tickets.events;

import java.time.LocalDate;

public record EventOld(
        int id,
        String name,
        Organizer organizer,
        Venue venue,
        LocalDate startDate,
        LocalDate endDate
) {
}
