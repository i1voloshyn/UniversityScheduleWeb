package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.dto.UserCreateDto;
import dev.ivanvoloshyn.universityschedule.entity.Role;
import dev.ivanvoloshyn.universityschedule.entity.User;
import dev.ivanvoloshyn.universityschedule.mapper.UserMapper;
import dev.ivanvoloshyn.universityschedule.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final AuditLogService auditLogService;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;
    private final UserRepository userRepository;
    private final UserRepository repository;
    private final UserMapper userMapper;

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with ID " + id + " not found"));
    }

    @Secured("ROLE_ADMIN")
    public void createUser(UserCreateDto dto) {
        User user = prepareUser(dto);
        User sevedUser = userRepository.save(user);
        auditLogService.logSuccess("User", sevedUser.getId().toString(), "create");
    }

    @Transactional
    @Secured("ROLE_ADMIN")
    public void deleteById(Long id) {
        userRepository.deleteById(id);
        auditLogService.logSuccess("User", id.toString(), "delete");

    }

    @Transactional
    @Secured("ROLE_ADMIN")
    public void updateUser(Long id, UserCreateDto dto) {
        User existingUser = findById(id);
        Set<Role> roles = getRoles(dto);

        existingUser.setUserName(dto.userName());
        existingUser.setRoles(roles);

        auditLogService.logSuccess("User", id.toString(), "update");
    }

    @Transactional
    public void changePassword(Long userId, String newPassword) {
        User user = findById(userId);

        user.setPassword(passwordEncoder.encode(newPassword));
    }

    private User prepareUser(UserCreateDto dto) {
        Set<Role> roles = getRoles(dto);
        User user = userMapper.toEntity(dto, roles);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return user;
    }

    private Set<Role> getRoles(UserCreateDto dto) {
        return dto.roles().stream()
                .map(roleService::getByName)
                .collect(Collectors.toSet());
    }
}
