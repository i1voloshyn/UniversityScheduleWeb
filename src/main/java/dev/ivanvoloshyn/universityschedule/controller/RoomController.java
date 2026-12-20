package dev.ivanvoloshyn.universityschedule.controller;

import dev.ivanvoloshyn.universityschedule.dto.RoomViewDto;
import dev.ivanvoloshyn.universityschedule.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @GetMapping("/rooms")
    public String listRooms(
            @PageableDefault(sort = "roomNumber") Pageable pageable,
            Model model) {
        Page<RoomViewDto> page = roomService.findAllRoomDtos(pageable);

        model.addAttribute("rooms", page.getContent());
        model.addAttribute("page", page);

        return "rooms";
    }
}
