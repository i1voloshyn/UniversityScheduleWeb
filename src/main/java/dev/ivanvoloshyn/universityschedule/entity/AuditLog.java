package dev.ivanvoloshyn.universityschedule.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audit_log_seq")
    @SequenceGenerator(name = "audit_log_seq", sequenceName = "audit_log_sequence", allocationSize = 1)
    @EqualsAndHashCode.Include
    @Column(name = "id")
    private Long id;
    @Column(name = "time_stamp", nullable = false)
    private LocalDateTime timestamp;
    @Column(name = "user_name", nullable = false)
    private String userName;
    @Column(name = "user_action", nullable = false)
    private String userAction;
    @Column(name = "entity_name", nullable = false)
    private String entityName;
    @Column(name = "message", nullable = false)
    private String message;

}
