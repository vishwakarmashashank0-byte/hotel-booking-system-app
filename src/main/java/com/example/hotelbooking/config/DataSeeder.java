package com.example.hotelbooking.config;

import com.example.hotelbooking.model.Room;
import com.example.hotelbooking.model.RoomType;
import com.example.hotelbooking.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedRooms(RoomRepository roomRepository) {
        return args -> {
            if (roomRepository.count() > 0) {
                return;
            }
            roomRepository.saveAll(List.of(
                    room("101", RoomType.SINGLE, "1499", 1),
                    room("102", RoomType.SINGLE, "1499", 1),
                    room("201", RoomType.DOUBLE, "2499", 2),
                    room("202", RoomType.DOUBLE, "2499", 2),
                    room("301", RoomType.DELUXE, "3999", 3),
                    room("401", RoomType.SUITE, "6999", 4)
            ));
        };
    }

    private Room room(String number, RoomType type, String price, int capacity) {
        Room room = new Room();
        room.setRoomNumber(number);
        room.setRoomType(type);
        room.setPricePerNight(new BigDecimal(price));
        room.setCapacity(capacity);
        room.setAvailable(true);
        return room;
    }
}
