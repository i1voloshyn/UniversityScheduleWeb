package dev.ivanvoloshyn.universityschedule.controller;

import dev.ivanvoloshyn.universityschedule.dto.RoomViewDto;
import dev.ivanvoloshyn.universityschedule.service.RoomService;
import dev.ivanvoloshyn.universityschedule.utils.RoomTestDataFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.contains;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(RoomController.class)
class RoomControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RoomService roomService;

    @Test
    @WithMockUser(username = "foo", password = "bar")
    void listRooms_shouldReturnView_withModelAttributes() throws Exception {
        RoomViewDto dto = RoomTestDataFactory.createRandomRoomViewDto();
        PageImpl<RoomViewDto> roomViewDtos = new PageImpl<>(List.of(dto));

        when(roomService.findAllRoomDtos(any(Pageable.class))).thenReturn(roomViewDtos);

        mockMvc.perform(get("/rooms"))
                .andExpect(status().isOk())
                .andExpect(view().name("rooms"))
                .andExpect(model().attributeExists("rooms", "page"))
                .andExpect(model().attribute("rooms", contains(dto)));

        verify(roomService).findAllRoomDtos(any(Pageable.class));
    }

}