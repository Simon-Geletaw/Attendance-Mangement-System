-- =====================================
-- test data forthe user
-- =====================================

-- 1. Insert Departments
INSERT INTO attendance_schema."Department"(department_id, department_name)
VALUES
('D001', 'Computer Science'),
('D002', 'Information Technology'),
('D003', 'Electrical Engineering');

-- 2. Insert Users for Teachers
INSERT INTO attendance_schema."Users"(user_id, email, password, role, is_active)
VALUES
('11111111-1111-1111-1111-111111111111', 'alice@school.com', '22222222-2222-2222-2222-222222222222', 'teacher', TRUE),
('11111111-1111-1111-1111-111111111112', 'bob@school.com', '33333333-3333-3333-3333-333333333333', 'teacher', TRUE),
('11111111-1111-1111-1111-111111111113', 'carol@school.com', '44444444-4444-4444-4444-444444444444', 'teacher', TRUE),
('11111111-1111-1111-1111-111111111114', 'david@school.com', '55555555-5555-5555-5555-555555555555', 'teacher', TRUE),
('11111111-1111-1111-1111-111111111115', 'eva@school.com', '66666666-6666-6666-6666-666666666666', 'teacher', TRUE);

-- 3. Insert Teachers
INSERT INTO attendance_schema."Teacher"(teacher_id, first_name, last_name, email, phone_number, user_id)
VALUES
('T001', 'Alice', 'Johnson', 'alice@school.com', '1234567890', '11111111-1111-1111-1111-111111111111'),
('T002', 'Bob', 'Smith', 'bob@school.com', '0987654321', '11111111-1111-1111-1111-111111111112'),
('T003', 'Carol', 'Abebe', 'carol@school.com', '1112223333', '11111111-1111-1111-1111-111111111113'),
('T004', 'David', 'Tekle', 'david@school.com', '2223334444', '11111111-1111-1111-1111-111111111114'),
('T005', 'Eva', 'Bekele', 'eva@school.com', '3334445555', '11111111-1111-1111-1111-111111111115');

-- 4. Insert Students
INSERT INTO attendance_schema."Student"(student_id, first_name, last_name, email, department_id, section_id, year)
VALUES
('S001', 'Hana', 'Adamu', 'hana@student.com', 'D001', 1, 1),
('S002', 'Caleb', 'Tadesse', 'caleb@student.com', 'D001', 1, 1),
('S003', 'Mariam', 'Bekele', 'mariam@student.com', 'D002', 2, 2),
('S004', 'Samuel', 'Kassa', 'samuel@student.com', 'D003', 1, 3),
('S005', 'Daniel', 'Hailu', 'daniel@student.com', 'D001', 2, 2),
('S006', 'Sophia', 'Girma', 'sophia@student.com', 'D002', 1, 1),
('S007', 'Michael', 'Abraham', 'michael@student.com', 'D003', 2, 2),
('S008', 'Lily', 'Tesfaye', 'lily@student.com', 'D001', 1, 3),
('S009', 'Elias', 'Mekonnen', 'elias@student.com', 'D002', 2, 1),
('S010', 'Sara', 'Fikre', 'sara@student.com', 'D003', 1, 2);

-- 5. Insert Courses
INSERT INTO attendance_schema."Cource"(cource_id, cource_code, cource_name, credit_hour, department_id)
VALUES
('C001', 'CS101', 'Intro to CS', 3, 'D001'),
('C002', 'CS102', 'Data Structures', 3, 'D001'),
('C003', 'IT201', 'Networking Basics', 3, 'D002'),
('C004', 'EE301', 'Circuits', 3, 'D003'),
('C005', 'EE302', 'Signals', 3, 'D003');

-- 6. Assign Teachers to Courses
INSERT INTO attendance_schema."course_teacher"(course_id, teacher_id, academic_year, semester)
VALUES
('C001', 'T001', '2025/2026', 1),
('C002', 'T002', '2025/2026', 1),
('C003', 'T003', '2025/2026', 1),
('C004', 'T004', '2025/2026', 1),
('C005', 'T005', '2025/2026', 2);

-- 7. Enroll Students in Courses
INSERT INTO attendance_schema."course_enrollments"(enrollment_id, student_id, course_id, academic_year, semester)
VALUES
('E001', 'S001', 'C001', '2025/2026', 1),
('E002', 'S002', 'C001', '2025/2026', 1),
('E003', 'S003', 'C003', '2025/2026', 1),
('E004', 'S004', 'C004', '2025/2026', 1),
('E005', 'S005', 'C002', '2025/2026', 1),
('E006', 'S006', 'C003', '2025/2026', 1),
('E007', 'S007', 'C004', '2025/2026', 1),
('E008', 'S008', 'C002', '2025/2026', 1),
('E009', 'S009', 'C003', '2025/2026', 1),
('E010', 'S010', 'C005', '2025/2026', 2);
