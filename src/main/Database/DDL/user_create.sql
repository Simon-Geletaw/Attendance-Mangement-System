create user attendance_admin password '12131945#Et';
alter user attendance_admin with superuser;
create tablespace attendance_mangement_tablespace owner attendance_admin
location 'D:\AttendanceMangementSystem\AttendanceMangementSystem\src\main\Database' 


Create database attendance_admin owner us_pd
Tablespace attendance_mangement_tablespace;

create schema attendance_schema authorization attendance_admin;
create type attendance_schema.usertype as ENUM ('Teacher','admin');


create table attendance_schema."Department"(
department_id varchar(125) primary key,
department_name varchar(26) unique
)tablespace attendance_mangement_tablespace;
create table attendance_schema."Teacher"(
teacher_id VARCHAR(125) primary key,
first_name VARCHAR(26) not null,
last_name VARCHAR(26) not null,
email VARCHAR(26) not null unique,
phone_number varchar(13) unique
)tablespace attendance_mangement_tablespace;


create table attendance_schema."Student"(
student_id VARCHAR(125) primary key,
first_name VARCHAR(26) not null,
last_name VARCHAR(26) not null,
email VARCHAR(26) not null unique,
department_id varchar(125) not null,
section_id int ,
year int not null,
constraint fk_department
foreign key(department_id)
references attendance_schema."Department"(department_id)
)tablespace attendance_mangement_tablespace;


create table attendance_schema."Cource"(
cource_id varchar(125) primary key,
cource_code varchar(10) unique not null,
cource_name varchar(26) unique,
credit_hour INT not null,
department_id varchar(125),

 CONSTRAINT fk_course_department
        FOREIGN KEY (department_id)
        REFERENCES attendance_schema."Department"(department_id)
)tablespace attendance_mangement_tablespace;

CREATE TABLE attendance_schema."course_teacher" (
  	course_teacher_id SERIAL PRIMARY KEY,
    course_id VARCHAR(125) NOT NULL,
    teacher_id VARCHAR(125) NOT NULL,
    academic_year VARCHAR(9) NOT NULL, 
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2)),

    CONSTRAINT fk_ct_course
        FOREIGN KEY (course_id)
        REFERENCES attendance_schema."Cource"(cource_id),

    CONSTRAINT fk_ct_teacher
        FOREIGN KEY (teacher_id)
        REFERENCES attendance_schema."Teacher"(teacher_id)
)tablespace attendance_mangement_tablespace;

CREATE TABLE attendance_schema."sessions" (
    session_id          UUID PRIMARY KEY,
    course_teacher_id   serial NOT NULL,
    academic_year       VARCHAR(9) NOT NULL,
    semester            INT NOT NULL,
    session_date        TIMESTAMP NOT NULL,

    CONSTRAINT fk_session_course_teacher
        FOREIGN KEY (course_teacher_id) 
		REFERENCES attendance_schema."course_teacher"(course_teacher_id),
    CONSTRAINT uq_course_session
        UNIQUE (course_teacher_id, session_date)
)tablespace attendance_mangement_tablespace;

CREATE TABLE attendance_schema."course_enrollments" (
    enrollment_id   varchar(125) PRIMARY KEY,
    student_id      varchar(125) NOT NULL,
    course_id       varchar(125) NOT NULL,
    academic_year   VARCHAR(9) NOT NULL,
    semester        INT NOT NULL,

    CONSTRAINT fk_enroll_student
        FOREIGN KEY (student_id) REFERENCES attendance_schema."Student"(student_id),

    CONSTRAINT fk_enroll_course
        FOREIGN KEY (course_id) REFERENCES attendance_schema."Cource"(cource_id),

    CONSTRAINT uq_student_course
        UNIQUE (student_id, course_id, academic_year, semester)
)tablespace attendance_mangement_tablespace;


CREATE TABLE attendance_schema."Attendance" (
    attendance_id   varchar(125) PRIMARY KEY,
    session_id      UUID NOT NULL,
    enrollment_id   varchar(125) NOT NULL,
    status          VARCHAR(10) NOT NULL
        CHECK (status IN ('PRESENT', 'ABSENT')),

    CONSTRAINT fk_attendance_session
        FOREIGN KEY (session_id) REFERENCES attendance_schema."sessions"(session_id),

    CONSTRAINT fk_attendance_enrollment
        FOREIGN KEY (enrollment_id) REFERENCES attendance_schema."course_enrollments"(enrollment_id),

    CONSTRAINT uq_session_enrollment
        UNIQUE (session_id, enrollment_id)
)tablespace attendance_mangement_tablespace;

create table attendance_schema."Users"(
user_id UUID primary key,
email varchar(26) unique,
password uuid unique,
role varchar(10)
check (role in ('admin','teacher')),
is_active BOOLEAN not null default TRUE,
created_at TIMESTAMP not null DEFAULT CURRENT_TIMESTAMP
)tablespace attendance_mangement_tablespace;

ALTER TABLE attendance_schema."Teacher"
ADD COLUMN user_id UUID UNIQUE NOT NULL,
ADD CONSTRAINT fk_teacher_user
    FOREIGN KEY (user_id) REFERENCES attendance_schema."Users"(user_id);


