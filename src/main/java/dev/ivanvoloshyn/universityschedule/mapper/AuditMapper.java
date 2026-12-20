package dev.ivanvoloshyn.universityschedule.mapper;

import dev.ivanvoloshyn.universityschedule.dto.AuditDto;
import dev.ivanvoloshyn.universityschedule.entity.AuditLog;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface AuditMapper {
    AuditDto toDto(AuditLog auditLog);

    List<AuditDto> toDtoList(List<AuditLog> auditLogs);

    default Page<AuditDto> toDtoPage(Page<AuditLog> page) {
        return page.map(this::toDto);
    }
}
