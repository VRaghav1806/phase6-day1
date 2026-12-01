CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;


CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);


CREATE TABLE Project (
    project_id INT PRIMARY KEY,
    project_name VARCHAR(50)
);


CREATE TABLE Employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50),
    salary INT,
    dept_id INT,
    project_id INT,
    FOREIGN KEY (dept_id) REFERENCES Department(dept_id),
    FOREIGN KEY (project_id) REFERENCES Project(project_id)
);


INSERT INTO Department VALUES
(101, 'IT'),
(102, 'HR'),
(103, 'Finance'),
(104, 'Marketing'),
(105, 'Sales');


INSERT INTO Project VALUES
(201, 'Web Development'),
(202, 'AI Chatbot'),
(203, 'Banking System'),
(204, 'Recruitment System');


INSERT INTO Employee VALUES
(1, 'Arun', 60000, 101, 201),
(2, 'Priya', 45000, 102, 204),
(3, 'Kumar', 50000, 103, 203),
(4, 'Rahul', 40000, 101, 202),
(5, 'Divya', 35000, 104, NULL),
(6, 'Vijay', 30000, NULL, NULL);


SELECT * FROM Employee;
SELECT * FROM Department;
SELECT * FROM Project;



SELECT e.emp_name, e.salary, d.dept_name
FROM Employee e
INNER JOIN Department d
ON e.dept_id = d.dept_id;


SELECT e.emp_name, e.salary, d.dept_name
FROM Employee e
LEFT JOIN Department d
ON e.dept_id = d.dept_id

UNION ALL

SELECT e.emp_name, e.salary, d.dept_name
FROM Employee e
RIGHT JOIN Department d
ON e.dept_id = d.dept_id
WHERE e.emp_id IS NULL;



SELECT e.emp_name, e.salary, d.dept_name
FROM Employee e
LEFT JOIN Department d
ON e.dept_id = d.dept_id;



SELECT e.emp_name, e.salary, d.dept_name
FROM Employee e
RIGHT JOIN Department d
ON e.dept_id = d.dept_id;


SELECT e.emp_name, d.dept_name, p.project_name
FROM Employee e
INNER JOIN Department d
ON e.dept_id = d.dept_id
INNER JOIN Project p
ON e.project_id = p.project_id;