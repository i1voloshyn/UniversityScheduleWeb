package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.dto.AuditDto;
import dev.ivanvoloshyn.universityschedule.entity.AuditLog;
import dev.ivanvoloshyn.universityschedule.mapper.AuditMapper;
import dev.ivanvoloshyn.universityschedule.repository.AuditLogRepository;
import dev.ivanvoloshyn.universityschedule.security.AuthenticationFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.springframework.util.StringUtils.capitalize;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuditLogService {
    private final AuditLogRepository auditLogRepository;
    private final AuditMapper auditMapper;
    private final AuthenticationFacade authFacade;

    @Transactional
    public void log(String action, String entityName, String message) {
        AuditLog entry = new AuditLog();
        entry.setTimestamp(LocalDateTime.now());
        entry.setUserName(authFacade.getUserName());
        entry.setUserAction(action);
        entry.setEntityName(entityName);
        entry.setMessage(message);
        auditLogRepository.save(entry);
    }

    public Page<AuditDto> getHistory(Pageable pageable) {
        return auditMapper.toDtoPage(auditLogRepository.findAllByOrderByTimestampDesc(pageable));
    }

    public void logSuccess(String entity, String id, String action) {
        log(
                capitalize(action) + " " + entity,
                entity + "ID " + id,
                "Successfully " + getPastTense(action)
        );
    }

    public void logStudentCourseAction(Long studentId, Long courseId, String action, boolean success) {
        String status = success ? "Successfully":"Failed to";
        String actionPast = getPastTense(action);

        log(
                capitalize(action) + " Student",
                "Student ID " + studentId + ", Course ID " + courseId,
                status + " " + actionPast + " course");
    }

    public static String getPastTense(String action) {
        return switch (action.toLowerCase()) {
            case "delete" -> "deleted";
            case "update" -> "updated";
            case "create" -> "created";
            case "enroll" -> "enrolled";
            case "remove" -> "removed";
            default -> action + "ed";
        };
    }
}
