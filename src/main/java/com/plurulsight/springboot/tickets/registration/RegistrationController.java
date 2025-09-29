package com.plurulsight.springboot.tickets.registration;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@RestController
@RequestMapping(path = "registrations")
public class RegistrationController {

    private final RegistrationRepository registrationRepository;

    public RegistrationController(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    @PostMapping
    public Registration create(@RequestBody @Valid Registration registration) {
        String ticketCode = UUID.randomUUID().toString();
        return registrationRepository.save(new Registration(
                null,
                registration.productId(),
                ticketCode,
                registration.attendeeName()));
    }

    @GetMapping(path = "/all")
    public List<Registration> getAllRegistration() {
        return registrationRepository.findAll();
    }

    @GetMapping(path = "/{ticketCode}")
    public Registration get(@PathVariable("ticketCode") String ticketCode) {
        System.out.println("get ticketCode = " + ticketCode);
        return registrationRepository.findByTicketCode(ticketCode)
                .orElseThrow(() ->
                        new NoSuchElementException("Registration with ticket code " + ticketCode + " not found"));
    }

    @PutMapping
    public Registration update(@RequestBody Registration registration) {
        String ticketCode = registration.ticketCode();


        Registration existing =  registrationRepository.findByTicketCode(ticketCode)
                .orElseThrow(() ->
                        new NoSuchElementException("Registration with ticket code " + ticketCode + " not found"));
        return registrationRepository.save(new Registration(
                null,
                registration.productId(),
                ticketCode,
                registration.attendeeName()));
    }

    @DeleteMapping(path = "/{ticketCode}")
    public boolean delete(@PathVariable("ticketCode") String ticketCode) {
        return registrationRepository.deleteByTicketCode(ticketCode);
    }
}
