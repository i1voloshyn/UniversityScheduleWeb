package dev.ivanvoloshyn.universityschedule.mapper;

import dev.ivanvoloshyn.universityschedule.dto.DepartmentFormDto;
import dev.ivanvoloshyn.universityschedule.dto.DepartmentViewDto;
import dev.ivanvoloshyn.universityschedule.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;


import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    DepartmentViewDto toDto(Department department);

    List<DepartmentViewDto> toDtoList(List<Department> departments);

    default Page<DepartmentViewDto> toDtoPage(Page<Department> page) {
        return page.map(this::toDto);
    }
    @Mapping(target = "id", ignore = true)
    Department toEntity(DepartmentFormDto dto);
}
