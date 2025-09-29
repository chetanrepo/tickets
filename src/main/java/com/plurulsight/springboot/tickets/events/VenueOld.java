package com.plurulsight.springboot.tickets.events;

public record VenueOld(
        int id,
        String name,
        String street,
        String city,
        String state,
        String country
) {
}
