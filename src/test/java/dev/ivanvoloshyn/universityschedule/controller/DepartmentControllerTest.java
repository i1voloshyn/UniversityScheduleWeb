package dev.ivanvoloshyn.universityschedule.controller;

import dev.ivanvoloshyn.universityschedule.dto.DepartmentViewDto;
import dev.ivanvoloshyn.universityschedule.service.DepartmentService;
import dev.ivanvoloshyn.universityschedule.utils.DepartmentTestDataFactory;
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
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private DepartmentService departmentService;

    @Test
    @WithMockUser(username = "foo", password = "bar")
    void listDepartments_shouldReturnView_withModelAttributes() throws Exception {
        DepartmentViewDto dto = DepartmentTestDataFactory.createRandomDepartmentViewDto();
        PageImpl<DepartmentViewDto> page = new PageImpl<>(List.of(dto));
        when(departmentService.findAllDepartmentDtos(any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/departments"))
                .andExpect(status().isOk())
                .andExpect(view().name("departments"))
                .andExpect(model().attributeExists("departments", "page"))
                .andExpect(model().attribute("departments", contains(dto)));

        verify(departmentService).findAllDepartmentDtos(any(Pageable.class));

    }

}