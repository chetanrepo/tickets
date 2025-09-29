package com.plurulsight.springboot.tickets.repository;

import com.plurulsight.springboot.tickets.events.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface VenueRepository extends JpaRepository<Venue, Integer> {
}
//@Repository
//public class VenueRepository {
//
//    private List<Venue> venues = List.of(
//            new Venue(201, "Umaid Bhawan Palace", "Circuit House Rd,Cantt Area", "Jodhpur", "Rajasthan", "Bharat"),
//            new Venue(202, "Mehrangarh Fort", "Sodagaran Mohalla", "Jodhpur", "Rajasthan", "Bharat")
//    );
//
//    public Optional<Venue> findById(int id) {
//        return venues.stream().filter(v -> v.id() == id).findAny();
//    }
//
//}
