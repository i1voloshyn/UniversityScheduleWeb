package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.dto.RoomFormDto;
import dev.ivanvoloshyn.universityschedule.entity.Room;
import dev.ivanvoloshyn.universityschedule.exception.RoomNotFoundException;
import dev.ivanvoloshyn.universityschedule.mapper.RoomMapper;
import dev.ivanvoloshyn.universityschedule.repository.RoomRepository;
import dev.ivanvoloshyn.universityschedule.utils.RoomTestDataFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {
    @Mock
    private RoomRepository roomRepository;
    @Mock
    private AuditLogService auditLogService;
    @Mock
    private RoomMapper roomMapper;
    @InjectMocks
    private RoomService roomService;

    private Room inputRoom;

    @BeforeEach
    void setUp() {
        inputRoom = RoomTestDataFactory.createDefaultRoom();
        inputRoom.setId(null);
    }

    @Test
    void findById_shouldReturnRoom() {
        Long id = 5L;
        Room existing = Room.builder().
                id(id)
                .roomNumber(inputRoom.getRoomNumber())
                .roomName(inputRoom.getRoomName())
                .roomDescription(inputRoom.getRoomDescription())
                .build();

        when(roomRepository.findById(id)).thenReturn(Optional.of(existing));
        Room actual = roomService.findById(id);

        assertNotNull(actual);
        assertEquals(id, actual.getId());
        assertEquals(1234L, actual.getRoomNumber());
        assertEquals("Computer Science Room", actual.getRoomName());
        assertEquals("Computer Science description", actual.getRoomDescription());
        verify(roomRepository).findById(id);
        verifyNoMoreInteractions(roomRepository);
    }

    @Test
    void findById_shouldThrowException_whenNotFound() {
        Long id = 7L;
        when(roomRepository.findById(id)).thenReturn(Optional.empty());

        assertThatExceptionOfType(RoomNotFoundException.class)
                .isThrownBy(() -> roomService.findById(id))
                .withMessage("Room with ID " + id + " not found");

        verify(roomRepository).findById(id);
        verifyNoMoreInteractions(roomRepository);
    }

    @Test
    void createRoom_ShouldSavedRoom() {
        RoomFormDto dto = RoomTestDataFactory.createRandomRomeFormDto();
        Room room = Room.builder()
                .roomName(dto.name())
                .roomDescription(dto.description())
                .roomNumber(dto.roomNumber())
                .build();

        when(roomMapper.toEntity(dto)).thenReturn(room);
        when(roomRepository.save(room)).thenAnswer(invocation -> {
            room.setId(56L);
            return room;
        });

        roomService.createRoom(dto);

        verify(roomMapper).toEntity(dto);
        verify(roomRepository).save(room);
    }

    @Test
    void createRoom_WhenRepositoryThrowsDataException_ShouldPropagateException() {
        RoomFormDto dto = RoomTestDataFactory.createRandomRomeFormDto();
        Room room = Room.builder()
                .roomName(dto.name())
                .roomDescription(dto.description())
                .roomNumber(dto.roomNumber())
                .build();

        when(roomMapper.toEntity(dto)).thenReturn(room);
        when(roomRepository.save(any(Room.class)))
                .thenThrow(new DataIntegrityViolationException("Unique constraint violation"));

        DataIntegrityViolationException ex = assertThrows(
                DataIntegrityViolationException.class,
                () -> roomService.createRoom(dto)
        );
        assertTrue(ex.getMessage().contains("Unique constraint violation"));
        verify(roomRepository, times(1)).save(any(Room.class));
        verifyNoMoreInteractions(roomRepository);
    }


    @Test
    void deleteRoom_ShouldDeleteRoom() {
        Long id = 25L;
        roomService.deleteRoom(id);
        verify(roomRepository, times(1)).deleteById(id);
        verifyNoMoreInteractions(roomRepository);
    }


}