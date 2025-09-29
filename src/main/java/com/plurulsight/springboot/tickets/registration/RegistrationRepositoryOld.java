package com.plurulsight.springboot.tickets.registration;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class RegistrationRepositoryOld {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();

    private final Map<String, Registration> registrationByTicketCode = new ConcurrentHashMap<>();

    public Registration create(Registration registration) {
        String id = ""+ID_GENERATOR.incrementAndGet();
        String ticketCode = UUID.randomUUID().toString();

        var saved = new Registration(id, registration.productId(), ticketCode, registration.attendeeName());
        registrationByTicketCode.put(ticketCode, saved);
        System.out.println("registrationByTicketCode List Size = "+registrationByTicketCode.size());
        return saved;
    }

    public List<Registration> findAllRegistration(){
        return registrationByTicketCode.values().stream().toList();
    }

    public Optional<Registration> findByTicketCode(String ticketCode) {
        System.out.println("ticketCode = "+ticketCode);
        return Optional.ofNullable(registrationByTicketCode.get(ticketCode));
    }

    public Registration update(Registration registration) {
        String ticketCode = registration.ticketCode();
        var opt = findByTicketCode(ticketCode);
        if (opt.isPresent()) {
            var existing = opt.get();
            var saved = new Registration(existing.id(), existing.productId(), existing.ticketCode(), registration.attendeeName());
            registrationByTicketCode.put(ticketCode, saved);
            return saved;
        } else {
            throw new NoSuchElementException("Registration with ticket code " + ticketCode + " not found");
        }
    }

    public boolean deleteByTicketCode(String ticketCode) {
      return null != registrationByTicketCode.remove(ticketCode);
    }
}
