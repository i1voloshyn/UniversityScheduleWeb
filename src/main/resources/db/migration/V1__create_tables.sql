CREATE SEQUENCE group_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE course_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE department_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE room_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE schedule_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE user_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE role_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE audit_log_sequence START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE lesson_slot_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS departments
(
    id          BIGINT PRIMARY KEY DEFAULT nextval('department_sequence'),
    name        VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS roles
(
    id   BIGINT PRIMARY KEY DEFAULT nextval('role_sequence'),
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS users
(
    id        BIGINT PRIMARY KEY DEFAULT nextval('user_sequence'),
    user_name VARCHAR(255) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS admins
(
    id BIGINT PRIMARY KEY,
    CONSTRAINT fk_admin_user FOREIGN KEY (id) REFERENCES users (id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS teachers
(
    id            BIGINT PRIMARY KEY,
    first_name    VARCHAR(255) NOT NULL,
    last_name     VARCHAR(255) NOT NULL,
    department_id BIGINT,

    CONSTRAINT fk_teachers_departments FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL,
    CONSTRAINT fk_teacher_user FOREIGN KEY (id) references users (id)
);

CREATE TABLE IF NOT EXISTS rooms
(
    id               BIGINT PRIMARY KEY DEFAULT nextval('room_sequence'),
    room_number      BIGINT       NOT NULL UNIQUE,
    room_name        VARCHAR(255) NOT NULL,
    room_description VARCHAR(255) NOT NULL,
    department_id    BIGINT,
    CONSTRAINT fk_room_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS groups
(
    id            BIGINT PRIMARY KEY DEFAULT nextval('group_sequence'),
    group_name    VARCHAR(255) NOT NULL,
    teacher_id    BIGINT,
    department_id BIGINT,
    CONSTRAINT fk_teacher FOREIGN KEY (teacher_id) REFERENCES teachers (id) ON DELETE SET NULL,
    CONSTRAINT fk_group_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL,
    CONSTRAINT uk_group_teacher UNIQUE (teacher_id)
);

CREATE TABLE IF NOT EXISTS students
(
    id         BIGINT PRIMARY KEY,
    group_id   BIGINT,
    first_name VARCHAR(255) NOT NULL,
    last_name  VARCHAR(255) NOT NULL,
    CONSTRAINT fk_group FOREIGN KEY (group_id) REFERENCES groups (id) ON DELETE SET NULL,
    CONSTRAINT fk_student_user FOREIGN KEY (id) REFERENCES users (id)
);

CREATE TABLE IF NOT EXISTS courses
(
    id                 BIGINT PRIMARY KEY DEFAULT nextval('course_sequence'),
    course_name        VARCHAR(255) UNIQUE NOT NULL,
    course_description TEXT                NOT NULL,
    department_id      BIGINT,
    CONSTRAINT fk_course_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS audit_logs
(
    id          BIGINT PRIMARY KEY DEFAULT nextval('audit_log_sequence'),
    time_stamp  TIMESTAMP    NOT NULL,
    user_name   VARCHAR(255) NOT NULL,
    user_action VARCHAR(255) NOT NULL,
    entity_name VARCHAR(255) NOT NULL,
    message     VARCHAR(255) NOT NULL
);


CREATE TABLE IF NOT EXISTS students_courses
(
    student_id BIGINT NOT NULL,
    course_id  BIGINT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT fk_students_courses_student FOREIGN KEY (student_id) REFERENCES students (id) ON DELETE CASCADE,
    CONSTRAINT fk_students_courses_course FOREIGN KEY (course_id) REFERENCES courses (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS teachers_courses
(
    course_id  BIGINT NOT NULL,
    teacher_id BIGINT NOT NULL,
    CONSTRAINT fk_teachers_courses_course FOREIGN KEY (course_id) REFERENCES courses (id) ON DELETE CASCADE,
    CONSTRAINT fk_teachers_courses_teacher FOREIGN KEY (teacher_id) REFERENCES teachers (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS user_roles
(
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS lesson_slots
(
    id          BIGINT PRIMARY KEY DEFAULT nextval('lesson_slot_sequence'),
    slot_number BIGINT NOT NULL UNIQUE,
    start_time  TIME   NOT NULL,
    end_time    TIME   NOT NULL
);

CREATE TABLE IF NOT EXISTS schedule
(
    id             BIGINT PRIMARY KEY DEFAULT nextval('schedule_sequence'),
    lesson_date    DATE        NOT NULL,
    day_of_week    VARCHAR(20) NOT NULL,
    lesson_slot_id BIGINT      NOT NULL,
    course_id      BIGINT      NOT NULL,
    group_id       BIGINT,
    room_id        BIGINT      NOT NULL,
    teacher_id     BIGINT      NOT NULL,
    CONSTRAINT fk_course_schedule FOREIGN KEY (course_id) REFERENCES courses (id) ON DELETE CASCADE,
    CONSTRAINT fk_group_schedule FOREIGN KEY (group_id) REFERENCES groups (id) ON DELETE CASCADE,
    CONSTRAINT fk_room_schedule FOREIGN KEY (room_id) REFERENCES rooms (id) ON DELETE CASCADE,
    CONSTRAINT fk_teacher_schedule FOREIGN KEY (teacher_id) REFERENCES teachers (id) ON DELETE CASCADE,
    CONSTRAINT fk_lesson_slot_schedule FOREIGN KEY (lesson_slot_id) REFERENCES lesson_slots (id) ON DELETE CASCADE
);

CREATE INDEX idx_schedule_lesson_date ON schedule (lesson_date);
CREATE INDEX idx_schedule_course_id ON schedule (course_id);
CREATE INDEX idx_schedule_group_id ON schedule (group_id);
CREATE INDEX idx_schedule_room_id ON schedule (room_id);
CREATE INDEX idx_schedule_teacher_id ON schedule (teacher_id);
CREATE INDEX idx_student_group ON students (group_id);
CREATE INDEX idx_student_full_name ON students (first_name, last_name);
CREATE INDEX idx_teacher_full_name ON teachers (first_name, last_name);
