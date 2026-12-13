package dev.ivanvoloshyn.universityschedule.mapper;

import dev.ivanvoloshyn.universityschedule.dto.UserCreateDto;
import dev.ivanvoloshyn.universityschedule.entity.Role;
import dev.ivanvoloshyn.universityschedule.entity.User;
import org.mapstruct.Builder;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, builder = @Builder(disableBuilder = true), injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface UserMapper {

    @Mapping(target = "roles", expression = "java(mapRolesToString(user.getRoles()))")
    UserCreateDto toCreateDto(User user);

    default Set<String> mapRolesToString(Set<Role> roles) {
        return roles.stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
    }

    default Page<UserCreateDto> toDtoPage(Page<User> page) {
        return page.map(this::toCreateDto);
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", source = "roles")
    User toEntity(UserCreateDto dto, Set<Role> roles);

}
