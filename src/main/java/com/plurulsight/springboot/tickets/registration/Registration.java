package com.plurulsight.springboot.tickets.registration;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("registration")
public record Registration(
        @Id String id,
        @NotNull(message = "productId  is required") Integer productId,
        String ticketCode,
        @NotBlank(message = "attendee name must be supplied") String attendeeName
) {
}
