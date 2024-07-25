package com.xing.reservationservice.domain;

import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.data.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public Room getRoom(String name) {
        return roomRepository.findById(name).orElseThrow(() -> new RoomNotFoundException(name));
    }
}
