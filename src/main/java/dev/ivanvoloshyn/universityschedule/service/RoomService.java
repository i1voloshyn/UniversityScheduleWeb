package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.dto.RoomFormDto;
import dev.ivanvoloshyn.universityschedule.dto.RoomViewDto;
import dev.ivanvoloshyn.universityschedule.entity.Room;
import dev.ivanvoloshyn.universityschedule.exception.RoomNotFoundException;
import dev.ivanvoloshyn.universityschedule.mapper.RoomMapper;
import dev.ivanvoloshyn.universityschedule.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoomService {
    private final AuditLogService auditLogService;
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;

    public Room findById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room with ID " + id + " not found"));
    }

    public Room getReferenceById(Long id) {
        return roomRepository.getReferenceById(id);
    }

    public Page<Room> findAllRooms(Pageable pageable) {
        return roomRepository.findAll(pageable);
    }

    public Page<RoomViewDto> findAllRoomDtos(Pageable pageable) {
        return roomMapper.toDtoPage(findAllRooms(pageable));
    }

    @Transactional
    @Secured("ROLE_ADMIN")
    public void createRoom(RoomFormDto dto) {
        Room saved = roomRepository.save(roomMapper.toEntity(dto));

        auditLogService.logSuccess("Room", saved.getId().toString(), "create");
    }

    @Transactional
    @Secured("ROLE_ADMIN")
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
        auditLogService.logSuccess("Room", id.toString(), "delete");
    }
}
