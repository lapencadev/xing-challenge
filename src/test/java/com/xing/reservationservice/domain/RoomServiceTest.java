package com.xing.reservationservice.domain;

import com.xing.reservationservice.data.Room;
import com.xing.reservationservice.data.RoomRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.context.annotation.Import;
import com.xing.reservationservice.TestcontainersConfiguration;

@DataMongoTest
@Import({
    TestcontainersConfiguration.class,
    RoomService.class
})
class RoomServiceTest {

    private static final String ROOM_NAME = "name";
    private static final Room ROOM = new Room(ROOM_NAME, 1);

    @Autowired
    private RoomService roomService;

    @Autowired
    private RoomRepository roomRepository;

    @BeforeEach
    void clearData() {
        roomRepository.deleteAll();
    }

    @Test
    void getRoom_success() {
        // arrange
        roomRepository.insert(ROOM);

        // act
        Room room = roomService.getRoom(ROOM_NAME);

        // assert
        Assertions.assertThat(room).isEqualTo(ROOM);
    }

    @Test
    void getRoom_not_found() {
        // act & assert
        Assertions.assertThatThrownBy(() -> roomService.getRoom(ROOM_NAME))
            .isInstanceOf(RoomNotFoundException.class)
            .hasMessageContaining(ROOM_NAME);
    }

}
