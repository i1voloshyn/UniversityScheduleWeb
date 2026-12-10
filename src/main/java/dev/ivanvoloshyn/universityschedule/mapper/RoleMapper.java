package dev.ivanvoloshyn.universityschedule.mapper;

import dev.ivanvoloshyn.universityschedule.dto.RoleFormDto;
import dev.ivanvoloshyn.universityschedule.entity.Role;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface RoleMapper {

    RoleFormDto toRoleFormDto(Role role);

    default Page<RoleFormDto> toRoleFormDtoPage(Page<Role> page) {
        return page.map(this::toRoleFormDto);
    }
}
