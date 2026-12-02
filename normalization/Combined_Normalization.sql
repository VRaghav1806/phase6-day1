CREATE DATABASE normalization_demo;
USE normalization_demo;

CREATE TABLE StudentDepartment (
 student_id INT PRIMARY KEY,
 student_name VARCHAR(50),
 department_id INT,
 department_name VARCHAR(50),
 department_office VARCHAR(50)
);
INSERT INTO StudentDepartment VALUES
(1,'Arun',101,'CSE','Block A'),
(2,'Bala',101,'CSE','Block A'),
(3,'Charan',102,'ECE','Block B');
CREATE TABLE Teaching (
 student_id INT,
 course_id INT,
 instructor_id INT,
 PRIMARY KEY (student_id, course_id)
);
INSERT INTO Teaching VALUES
(1,10,501),(2,10,501),(1,20,502),(3,20,502);

SELECT * FROM StudentDepartment;

CREATE TABLE Department (
 department_id INT PRIMARY KEY,
 department_name VARCHAR(50) NOT NULL,
 department_office VARCHAR(50)
);
CREATE TABLE Student (
 student_id INT PRIMARY KEY,
 student_name VARCHAR(50) NOT NULL,
 department_id INT,
 FOREIGN KEY (department_id) REFERENCES Department(department_id)
);

INSERT INTO Department VALUES
(101,'CSE','Block A'),(102,'ECE','Block B');
INSERT INTO Student VALUES
(1,'Arun',101),(2,'Bala',101),(3,'Charan',102);

SELECT s.student_id, s.student_name, d.department_name, d.department_office
FROM Student s
JOIN Department d ON s.department_id = d.department_id;

SELECT * FROM Teaching;

CREATE TABLE InstructorCourse (
 instructor_id INT PRIMARY KEY,
 course_id INT NOT NULL
);
CREATE TABLE StudentCourse (
 student_id INT,
 instructor_id INT,
 PRIMARY KEY (student_id, instructor_id),
 FOREIGN KEY (instructor_id) REFERENCES InstructorCourse(instructor_id)
);

INSERT INTO InstructorCourse VALUES (501,10),(502,20);
INSERT INTO StudentCourse VALUES
(1,501),(2,501),(1,502),(3,502);
SELECT sc.student_id, ic.course_id, sc.instructor_id
FROM StudentCourse sc
JOIN InstructorCourse ic ON sc.instructor_id = ic.instructor_id;
