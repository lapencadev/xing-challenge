package com.xing.reservationservice.api;

import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.domain.RoomNotFoundException;
import com.xing.reservationservice.domain.RoomService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RoomController.class)
class RoomControllerTest {

    private static final String ROOM_NAME = "name";

    @MockBean
    private RoomService roomService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getRoom_success() throws Exception {
        // arrange
        when(roomService.getRoom(ROOM_NAME)).thenReturn(new Room(ROOM_NAME, 1));

        // act & assert
        mockMvc.perform(get("/rooms/" + ROOM_NAME))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                    {
                        "name": "name",
                        "seats": {
                          "1": false
                        }
                    }
                """));
    }

    @Test
    void getRoom_not_found() throws Exception {
        // arrange
        when(roomService.getRoom(ROOM_NAME)).thenThrow(new RoomNotFoundException(ROOM_NAME));

        // act & assert
        mockMvc.perform(get("/rooms/" + ROOM_NAME))
                .andExpect(status().isNotFound());
    }
}