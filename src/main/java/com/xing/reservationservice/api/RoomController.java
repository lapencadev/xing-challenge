package com.xing.reservationservice.api;

import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.domain.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    @GetMapping("/{name}")
    public Room getRoom(@PathVariable String name) {
        return roomService.getRoom(name);
    }

}
