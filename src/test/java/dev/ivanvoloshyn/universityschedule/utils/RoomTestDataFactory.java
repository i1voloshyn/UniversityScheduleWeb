package dev.ivanvoloshyn.universityschedule.utils;

import com.github.javafaker.Faker;
import dev.ivanvoloshyn.universityschedule.dto.RoomFormDto;
import dev.ivanvoloshyn.universityschedule.dto.RoomViewDto;
import dev.ivanvoloshyn.universityschedule.entity.Room;

public class RoomTestDataFactory {

    public static final Faker faker = new Faker();

    public static Room createDefaultRoom() {
        return Room.builder()
                .roomName("Computer Science Room")
                .roomNumber(1234L)
                .roomDescription("Computer Science description")
                .build();
    }

    public static RoomFormDto createRandomRomeFormDto() {
        return RoomFormDto.builder()
                .setRoomNumber(faker.number().numberBetween(2L, 45L))
                .setName(faker.lorem().sentence(10))
                .setDescription(faker.educator().course() + " Room")
                .build();
    }

    public static RoomViewDto createRandomRoomViewDto() {
        return RoomViewDto.builder()
                .setRoomNumber(faker.number().numberBetween(2L, 45L))
                .setRoomName(faker.lorem().sentence(10))
                .setRoomDescription(faker.educator().course() + " Room")
                .build();
    }
}
