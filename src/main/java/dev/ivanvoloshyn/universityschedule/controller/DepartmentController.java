package dev.ivanvoloshyn.universityschedule.controller;

import dev.ivanvoloshyn.universityschedule.dto.DepartmentViewDto;
import dev.ivanvoloshyn.universityschedule.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping("/departments")
    public String listDepartments(
            @PageableDefault(sort = "departmentName") Pageable pageable,
            Model model
    ) {
        Page<DepartmentViewDto> page = departmentService.findAllDepartmentDtos(pageable);

        model.addAttribute("departments", page.getContent());
        model.addAttribute("page", page);
        return "departments";

    }
}
