package com.plurulsight.springboot.tickets.repository;

import com.plurulsight.springboot.tickets.events.Organizer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface OrganizerRepository extends JpaRepository<Organizer,Integer> {
}

//@Repository
//public class OrganizerRepository {
//
//    private final List<Organizer> organizers = List.of(
//            new Organizer(101, "Paytm", " One97 Communications"),
//            new Organizer(102, "Razorpay", "Razorpay Software Limited")
//    );
//
//    public List<Organizer> findAll() {
//        return organizers;
//    }
//}
