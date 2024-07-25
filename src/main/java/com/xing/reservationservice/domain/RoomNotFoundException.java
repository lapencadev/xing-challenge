package com.xing.reservationservice.domain;

public class RoomNotFoundException extends RuntimeException {
    public RoomNotFoundException(String name) {
        super("room '" + name + "' not found");
    }
}
