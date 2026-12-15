INSERT INTO departments (id, name, description)
VALUES
    (1, 'Computer science', 'Study computer science'),
    (2, 'Mechanical engineering', 'Study Mechanical engineering'),
    (3, 'Electrical engineering', 'Study Electrical engineering');

INSERT INTO roles (id, name)
VALUES
    (1, 'TEACHER'),
    (2, 'STUDENT'),
    (3, 'ADMIN'),
    (4, 'STAFF');


INSERT INTO rooms (room_number, room_name, room_description, department_id)
VALUES
    (1 , 'Math', 'Math room', 1),
    (2 , 'Computer science', 'Computer science room', 2),
    (3 , 'Electrical lab', 'Electrical lab room', 3);

INSERT INTO courses (course_name, course_description, department_id)
VALUES
    ('Java', 'Java description', 1),
    ('Math', 'Math description', 2),
    ('Electrical', 'Electrical description', 3);

INSERT INTO users (id, user_name, password)
VALUES
  (1, 'teacherOne',   'pwd1'),
  (2, 'teacherTwo',   'pwd2'),
  (3, 'teacherThree', 'pwd3'),
  (4, 'studentOne',   'pwd4'),
  (5, 'studentTwo',   'pwd5'),
  (6, 'studentThree', 'pwd6');

INSERT INTO teachers (id, first_name, last_name, department_id)
VALUES
  (1, 'Ivan',  'Ivanivskiy', 1),
  (2, 'Yrii',  'Hrusch', 2),
  (3, 'Olha',  'Darchuk', 3);

INSERT INTO groups (group_Name, teacher_id, department_id)
  VALUES
      ('AA-11', 1, 1),
      ('BB-22', 2, 2),
      ('CC-33', 3, 3);

INSERT INTO students (id, first_name, last_name, group_id)
VALUES
  (4, 'Taras', 'Bilhii', 1),
  (5, 'Diana', 'Rutar',  2),
  (6, 'Vasyl', 'Vynar', 3);


INSERT INTO teachers_courses (teacher_id, course_id)
VALUES
  (1, 1),
  (2, 2),
  (3, 3);

INSERT INTO students_courses (student_id, course_id)
VALUES
    (4, 1),
    (5, 2),
    (6, 3);


INSERT INTO user_roles (user_id, role_id)
VALUES
    (1, 1),
    (2, 1),
    (3, 1),
    (4, 2),
    (5, 2),
    (6, 2);

INSERT INTO lesson_slots (slot_number, start_time, end_time)
VALUES
  (1, '08:30', '09:50'),
  (2, '10:00', '11:20'),
  (3, '11:30', '12:50'),
  (4, '13:30', '14:50'),
  (5, '15:00', '16:20');


SELECT setval('user_sequence', (SELECT MAX(id) FROM users));
SELECT setval('role_sequence', (SELECT MAX(id) FROM roles));
SELECT setval('department_sequence', (SELECT MAX(id) FROM departments));
SELECT setval('group_sequence', (SELECT MAX(id) FROM groups));
SELECT setval('course_sequence', (SELECT MAX(id) FROM courses));
SELECT setval('room_sequence', (SELECT MAX(id) FROM rooms));
SELECT setval('lesson_slot_sequence', (SELECT MAX(id) FROM lesson_slots));

