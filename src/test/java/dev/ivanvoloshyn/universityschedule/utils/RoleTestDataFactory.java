package dev.ivanvoloshyn.universityschedule.utils;

import dev.ivanvoloshyn.universityschedule.entity.Role;

public class RoleTestDataFactory {
    public static Role createTeacherRole() {
        return Role.builder()
                .id(1L)
                .name("TEACHER")
                .build();
    }

    public static Role createStudentRole() {
        return Role.builder()
                .id(1L)
                .name("STUDENT")
                .build();
    }
}
