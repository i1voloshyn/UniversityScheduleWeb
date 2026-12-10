package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.entity.Role;
import dev.ivanvoloshyn.universityschedule.repository.RoleRepository;
import dev.ivanvoloshyn.universityschedule.utils.RoleTestDataFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatException;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoleServiceTest {
    @Mock
    private RoleRepository roleRepository;
    @InjectMocks
    private RoleService service;

    private Role teacherRole;

    @BeforeEach
    void setUp() {
        teacherRole = RoleTestDataFactory.createTeacherRole();
    }

    @Test
    void getByName_shouldGetTeacherRole() {
        String teacherRoleName = "TEACHER";
        Role existing = teacherRole;

        when(roleRepository.findByName(teacherRoleName)).thenReturn(Optional.of(existing));

        Role actual = service.getByName(teacherRoleName);
        assertEquals(teacherRoleName, actual.getName());

        assertSame(teacherRole, actual);
        verify(roleRepository).findByName(teacherRoleName);
    }

    @Test
    void getByName_whenNameNotFound_shouldThrownException() {
        String studentRoleName = "STUDENT";
        String expectedMessage = "Role with name STUDENT not found";
        when(roleRepository.findByName(studentRoleName)).thenReturn(Optional.empty());

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> service.getByName(studentRoleName))
                .withMessage(expectedMessage);

        verify(roleRepository).findByName(studentRoleName);
    }

}