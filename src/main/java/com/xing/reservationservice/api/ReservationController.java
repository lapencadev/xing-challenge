package com.xing.reservationservice.api;

import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.domain.RoomNotFoundException;

@RestController
public class ReservationController {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Value("${external.notification-service-url}")
    private String notificationServiceUrl;

    @Value("${external.observability-service-url}")
    private String observabilityService;

    private RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/rooms/{roomName}/reserve")
    public Room reserveSeats(@PathVariable String roomName, @RequestParam int numberOfSeats) {
        Room room = mongoTemplate.findById(roomName, Room.class);
        if (room == null) {
            throw new RoomNotFoundException(roomName);
        }

        List<Integer> availableSeatNumbers = room.availableSeatNumbers();
        if (numberOfSeats > availableSeatNumbers.size()) {
            throw new IllegalArgumentException("Not enough seats available");
        }

        List<Integer> seatsToReserve = availableSeatNumbers.subList(0, numberOfSeats);
        room.reserveSeats(seatsToReserve);

        mongoTemplate.updateFirst(query(where("name").is(roomName)),
                new Update().set("seats", room.getSeats()),
                Room.class);

        restTemplate.getForEntity(String.format("%s/roomUpdated?name=%s", notificationServiceUrl, roomName), Void.class);
        for (int seat: seatsToReserve) {
            restTemplate.getForEntity(String.format("%s/seatReserved?roomName=%s&seat=%d", observabilityService, roomName, numberOfSeats), Void.class);
        }

        return room;
    }

}
