package dev.ivanvoloshyn.universityschedule.mapper;

import dev.ivanvoloshyn.universityschedule.dto.RoomFormDto;
import dev.ivanvoloshyn.universityschedule.dto.RoomViewDto;
import dev.ivanvoloshyn.universityschedule.entity.Room;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface RoomMapper {

    RoomViewDto toDto(Room room);

    List<RoomViewDto> toDtoList(List<Room> rooms);

    default Page<RoomViewDto> toDtoPage(Page<Room> page) {
        return page.map(this::toDto);
    }

    Room toEntity(RoomFormDto dto);

}
