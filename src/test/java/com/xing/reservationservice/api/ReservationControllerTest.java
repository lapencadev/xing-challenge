package com.xing.reservationservice.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import com.xing.reservationservice.TestcontainersConfiguration;
import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.data.RoomRepository;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
class ReservationControllerTest {

    private static final String ROOM_NAME = "name";

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void reserveSeats() throws Exception {
        // arrange
        roomRepository.insert(new Room(ROOM_NAME, 3));

        // act
        mockMvc.perform(post("/rooms/" + ROOM_NAME + "/reserve?numberOfSeats=2"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                    {
                      "name": "name",
                      "seats": {
                        "1": true,
                        "2": true,
                        "3": false
                      }
                    }
                """));

        // assert
        Room room = roomRepository.findById(ROOM_NAME).orElseThrow();
        Assertions.assertThat(room.getSeats()).isEqualTo(Map.of(
                1, true,
                2, true,
                3, false));
    }
}