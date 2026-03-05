
CREATE DATABASE IF NOT EXISTS sis;
USE sis;

CREATE TABLE student_t (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_code VARCHAR(20),
    full_name VARCHAR(100),
    address VARCHAR(255)
);

CREATE TABLE subject_t (
    subject_id INT AUTO_INCREMENT PRIMARY KEY,
    subject_code VARCHAR(20),
    subject_name VARCHAR(100),
    credit INT
);

CREATE TABLE student_score_t (
    student_score_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    subject_id INT,
    score1 DOUBLE,
    score2 DOUBLE,
    FOREIGN KEY (student_id) REFERENCES student_t(student_id),
    FOREIGN KEY (subject_id) REFERENCES subject_t(subject_id)
);

INSERT INTO student_t (student_code, full_name, address) VALUES
('SV001','Nguyen Van A','Ha Noi'),
('SV002','Tran Thi B','Hai Phong');

INSERT INTO subject_t (subject_code, subject_name, credit) VALUES
('SUB001','Java Programming',3),
('SUB002','Database Systems',3);

INSERT INTO student_score_t (student_id, subject_id, score1, score2) VALUES
(1,1,7,9),
(2,2,6,8);
