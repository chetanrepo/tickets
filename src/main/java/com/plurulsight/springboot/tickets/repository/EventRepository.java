package com.plurulsight.springboot.tickets.repository;

import com.plurulsight.springboot.tickets.events.Event;
import com.plurulsight.springboot.tickets.events.Organizer;
import com.plurulsight.springboot.tickets.events.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Integer> {
    List<Event> findByOrganizerId(int organizerId);
}

//@Repository
//public class EventRepository {
//
//    private final List<Event> events = List.of(
//            new Event(501,
//                    "Paytm Tech Conference",
//                    new Organizer(101, "Paytm", " One97 Communications"),
//                    new Venue(201, "Umaid Bhawan Palace", "Circuit House Rd,Cantt Area", "Jodhpur", "Rajasthan", "Bharat"),
//                    LocalDate.of(2025, 10, 2),
//                    LocalDate.of(2025, 10, 4)),
//            new Event(502,
//                    "Razorpay Tech Conference",
//                    new Organizer(102, "Razorpay", "Razorpay Software Limited"),
//                    new Venue(202, "Mehrangarh Fort", "Sodagaran Mohalla", "Jodhpur", "Rajasthan", "Bharat"),
//                    LocalDate.of(2025, 10, 2),
//                    LocalDate.of(2025, 10, 4))
//    );
//
//    public List<Event> findByOrganizerId(int organizerId) {
//        return events.stream().filter(event -> event.organizer().id() == organizerId).toList();
//    }
//
//    public Optional<Event> findById(int eventId) {
//        return events.stream().filter(event -> event.id() == eventId).findAny();
//    }
//
//    public List<Event> findAllEvents(){
//        return events;
//    }
//
//}
