package com.xing.reservationservice.data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

import org.springframework.data.annotation.Id;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Room implements Serializable {
    @Id
    private String name;

    private Map<Integer, Boolean> seats;

    public Room(String name, int numberOfSeats) {
        this.name = name;
        this.seats = IntStream.range(1, numberOfSeats+1).boxed()
                .collect(HashMap::new, (map, i) -> map.put(i, false), HashMap::putAll);
    }
}
