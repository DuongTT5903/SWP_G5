-- Create and use the database
CREATE DATABASE IF NOT EXISTS project_tracking2;
USE project_tracking2;


-- ========================
-- 1. Table: setting
-- ========================
CREATE TABLE setting (
    setting_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    type VARCHAR(50),
    description TEXT,
    priority INT,
    status VARCHAR(20) DEFAULT 'active'
);

-- Create a trigger to auto-increment priority
DELIMITER //
CREATE TRIGGER set_setting_priority_before_insert
BEFORE INSERT ON setting
FOR EACH ROW
BEGIN
    SET NEW.priority = (SELECT COALESCE(MAX(priority), 0) + 1 FROM setting);
END //
DELIMITER ;

-- Insert data into setting
INSERT INTO setting (name, type, description) VALUES
('Admin', 'Role', 'Administrator role'),
('Teacher', 'Role', 'Teacher role'),
('Student', 'Role', 'Student role'),
('Guest', 'Role', 'Guest role'),
('Java', 'Subject', 'Java subject'),
('C#', 'Subject', 'C# subject'),
('HTML', 'Subject', 'HTML subject'),
('JavaScript', 'Subject', 'JavaScript subject'),
('Subject', NULL, 'Subject'),
('Role', NULL, 'Role'),
('Semester', NULL, 'Semester'),
('Fall2025', 'Semester', 'Fall2025'),
('Summer2025', 'Semester', 'Summer2025'),
('Subject Type', 'Subject', 'Python subject');

-- ========================
-- 2. Table: user
-- ========================
CREATE TABLE `user` (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    mobile VARCHAR(20),
    role_id INT,
    status VARCHAR(20) DEFAULT 'active',
    FOREIGN KEY (role_id) REFERENCES setting(setting_id)
);

-- Insert data into user
INSERT INTO `user` (full_name, email, password, mobile, role_id) VALUES
('Alice Admin', 'alice@admin.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0123456789', 1),
('Alice', 'admin@gmail.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0123456789', 1),
('Bob Teacher', 'bob@teach1.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0987654321', 2),
('Bob Teacher', 'bob@teach2.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0987654321', 2),
('Bob Teacher', 'bob@teach3.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0987654321', 2),
('Bob Teacher', 'bob@teach4.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0987654321', 2),
('Charlie Student', 'charlie@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Charlie Student1', 'charlie1@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Charlie Student2', 'charlie2@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Charlie Student3', 'charlie3@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Charlie Student4', 'charlie4@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Charlie Student5', 'charlie5@student.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0911222333', 3),
('Daisy Guest', 'daisy@guest.com', '$2a$10$w2RLTfnZ1ahgubi0MWzuvOpvPl3et9/GvF2HUHP/OTgE5KuH4eiqG', '0900000000', 4);

-- ========================
-- 3. Table: subject_setting
-- ========================
CREATE TABLE subject_setting (
    setting_id INT AUTO_INCREMENT PRIMARY KEY,
    subject_id INT,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50),
    value VARCHAR(100),
    description TEXT,
    priority INT,
    status VARCHAR(20) DEFAULT 'active',
    FOREIGN KEY (subject_id) REFERENCES setting(setting_id)
);

-- Create a trigger to auto-increment priority
DELIMITER //
CREATE TRIGGER set_priority_before_insert
BEFORE INSERT ON subject_setting
FOR EACH ROW
BEGIN
    SET NEW.priority = (SELECT COALESCE(MAX(priority), 0) + 1 FROM subject_setting);
END //
DELIMITER ;

-- Insert data into subject_setting
INSERT INTO subject_setting (subject_id, name, type, value, description) VALUES
(5, 'Beginner', 'Issue', '1', 'Basic Java'),
(5, 'milestone', 'Issue', '2', 'Medium Java'),
(11, 'milestone', NULL, '2', 'Interation Type'),
(11, 'Issue', NULL, '2', 'Level Type'),
(6, 'A', 'Level', '1', 'Basic C#'),
(7, 'B', 'milestone 3', '2', 'Medium HTML'),
(6, 'C', 'milestone 2', '1', 'Basic C#'),
(7, 'D', 'milestone 1', '2', 'Medium HTML'),
(5, 'Open', 'Issue', '1', 'Issue is open'),
(5, 'Closed', 'Issue', '2', 'Issue is resolved'),
(5, 'In Progress', 'Issue', '3', 'Work in progress'),
(11, 'Beginner', 'Level', '1', 'Basic Python'),
(7, 'Advanced', 'Level', '3', 'Advanced HTML/CSS'),
(7, 'Pending', 'Issue', '4', 'Issue is pending review'),
(8, 'Beginner', 'Level', '1', 'Basic JavaScript'),
(8, 'Intermediate', 'Level', '2', 'Intermediate JavaScript'),
(8, 'Advanced', 'Level', '3', 'Advanced JavaScript'),
(8, 'Open', 'Issue', '1', 'Issue is open'),
(8, 'Closed', 'Issue', '2', 'Issue is resolved'),
(11, 'Intermediate', 'Level', '2', 'Intermediate Python'),
(11, 'Advanced', 'Level', '3', 'Advanced Python'),
(11, 'Open', 'Issue', '1', 'Issue is open'),
(11, 'In Progress', 'Issue', '3', 'Work in progress'),
(11, 'Closed', 'Issue', '2', 'Issue is resolved');

-- ========================
-- 4. Table: Class
-- ========================
CREATE TABLE `Class` (
    class_id INT AUTO_INCREMENT PRIMARY KEY,
    class_name VARCHAR(100),
    subject_id INT,
    teacher_id INT,
    semester_id int,
    status VARCHAR(20) DEFAULT 'active',
    FOREIGN KEY (subject_id) REFERENCES setting(setting_id),
    FOREIGN KEY (teacher_id) REFERENCES `user`(user_id)
);

-- Insert data into Class
-- Insert additional data into Class
INSERT INTO `Class` (class_name, subject_id, teacher_id, semester_id, status) VALUES
('Java Advanced', 5, 3, 12, 'active'),
('C# Beginner', 6, 5, 12, 'active'),
('HTML Basics', 7, 4, 13, 'active'),
('JavaScript Advanced', 8, 6, 12, 'active'),
('Python Beginner', 14, 3, 13, 'active');  -- Changed subject_id from 11 to 14

-- ========================
-- 5. Table: Team
-- ========================
CREATE TABLE Team (
    team_id INT AUTO_INCREMENT PRIMARY KEY,
    team_name VARCHAR(100),
    class_id INT,
    description VARCHAR(1000),
    
    FOREIGN KEY (class_id) REFERENCES `Class`(class_id)
);

-- Insert data into Team
-- Clear Team table if needed (optional)


-- Insert into Team (team_id 1 to 8, class_id 1 to 4)
INSERT INTO Team (team_name, class_id, description) VALUES
('Team A1', 1, 'First team for Java Intermediate class'),
('Team A2', 1, 'Second team for Java Intermediate class'),
('Team B1', 2, 'First team for C# Advanced class'),
('Team B2', 2, 'Second team for C# Advanced class'),
('Team C1', 3, 'First team for HTML Pro class'),
('Team C2', 3, 'Second team for HTML Pro class'),
('Team D1', 4, 'First team for Python Project Class'),
('Team D2', 4, 'Second team for Python Project Class');

-- ========================
-- 6. Table: Class_Student
-- ========================
CREATE TABLE Class_Student (
    class_id INT,
    team_id INT NULL,
    student_id INT,
    isLeader VARCHAR(10) DEFAULT 'no',
    PRIMARY KEY (class_id, student_id),
    FOREIGN KEY (class_id) REFERENCES `Class`(class_id),
    FOREIGN KEY (team_id) REFERENCES Team(team_id) ON DELETE SET NULL,
    FOREIGN KEY (student_id) REFERENCES `user`(user_id)
);


-- Insert into Class_Student (replace student_id=13 with 11)
INSERT INTO Class_Student (class_id, team_id, student_id, isLeader) VALUES
(1, 1, 7, 'yes'), (1, 1, 8, 'no'),
(1, 2, 9, 'yes'), (1, 2, 10, 'no'),
(2, 3, 11, 'yes'), (2, 3, 12, 'no'),
(2, 4, 10, 'yes'), (2, 4, 7, 'no'), -- Replaced student_id=12 with 10
(3, 5, 8, 'yes'), (3, 5, 9, 'no'),
(3, 6, 10, 'no'), (3, 6, 11, 'yes'),
(4, 7, 12, 'yes'), (4, 7, 11, 'no'),
(4, 8, 7, 'no'), (4, 8, 8, 'yes');
-- 7. Table: Milestone
-- ========================
CREATE TABLE Milestone (
    milestone_id INT AUTO_INCREMENT PRIMARY KEY,
    class_id INT,
    assignment_id INT,
    description varchar(100),
       status varchar(20), 
    start_in DATETIME,
    deadline DATETIME,

    FOREIGN KEY (class_id) REFERENCES `Class`(class_id),
    FOREIGN KEY (assignment_id) REFERENCES subject_setting(setting_id)
);

-- Insert data into Milestone
INSERT INTO Milestone (class_id, assignment_id, description, status, start_in, deadline) VALUES
(1, 1, 'Math Assignment 1', 'Completed', '2025-06-01 09:00:00', '2025-06-15 23:59:59'),
(2, 6, 'Science Project', 'Completed', '2025-06-10 09:00:00', '2025-06-20 23:59:59'),
(3, 7, 'History Essay', 'Completed', '2025-06-15 09:00:00', '2025-06-25 23:59:59'),
(4, 12, 'Literature Review', 'Completed', '2025-06-20 09:00:00', '2025-07-05 23:59:59'),
(1, 2, 'Math Assignment 2', 'Completed', '2025-06-16 09:00:00', '2025-06-30 23:59:59'),
(2, 7, 'Physics Lab Report', 'Completed', '2025-06-21 09:00:00', '2025-07-05 23:59:59'),
(3, 8, 'Geography Presentation', 'Completed', '2025-06-26 09:00:00', '2025-07-10 23:59:59'),
(4, 3, 'English Essay', 'In Progress', '2025-07-06 09:00:00', '2025-07-20 23:59:59');

-- ========================
-- 8. Table: Requirement
-- ========================
CREATE TABLE Requirement (
    requirement_id INT AUTO_INCREMENT PRIMARY KEY,
    requirement_name VARCHAR(100),
    requirement_description VARCHAR(500),
    milestone_id INT,
    owner_id INT,
    team_id INT,
    status INT DEFAULT 0,
    FOREIGN KEY (milestone_id) REFERENCES Milestone(milestone_id),
    FOREIGN KEY (owner_id) REFERENCES `user`(user_id),
    FOREIGN KEY (team_id) REFERENCES Team(team_id)
);

-- Insert data into Requirement
INSERT INTO Requirement (requirement_name, requirement_description, milestone_id, owner_id, team_id, status) VALUES
('Java Project Setup', 'Set up Java project environment', 1, 8, 1, 0),
('C# Database Integration', 'Integrate database with C# project', 2, 9, 3, 0),
('HTML UI Ascending | Descending UI Design', 'Design UI for HTML project', 3, 10, 5, 0),
('Java Advanced Features', 'Implement advanced Java features like streams and lambdas', 4, 7, 2, 0),
('C# Web API', 'Create RESTful API using C# and .NET', 5, 11, 4, 0),
('HTML Responsive Design', 'Make HTML layout responsive for mobile devices', 6, 8, 6, 0),
('Python Data Analysis', 'Implement data analysis features using Python', 7, 12, 7, 0),
('Python Web Scraping', 'Add web scraping functionality', 8, 7, 8, 0);



-- ========================
-- 10. Table: Release
-- ========================
CREATE TABLE `Release` (
    release_id INT AUTO_INCREMENT PRIMARY KEY,
    release_name VARCHAR(100) NOT NULL,
    release_description TEXT,
    requirement_id INT NOT NULL,
    version VARCHAR(50),
    release_date DATE,
    status int DEFAULT 0,
    created_by INT,
    file_path VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (requirement_id) REFERENCES Requirement(requirement_id),
    FOREIGN KEY (created_by) REFERENCES user(user_id)
);

-- Insert data into Release
INSERT INTO `Release` (release_name, release_description, requirement_id, version, release_date, status, created_by, file_path) VALUES
('Java Project v1.0', 'First release of Java project with basic functionality', 1, '1.0.0', '2025-06-20', 0, 7, '/releases/java_project_v1_0.zip'),
('Java Project v1.1', 'Bug fixes and improvements', 1, '1.1.0', '2025-06-25', 0, 7, '/releases/java_project_v1_1.zip'),
('C# Database v1.0', 'Initial release with database integration', 2, '1.0.0', '2025-06-30', 0, 9, '/releases/csharp_db_v1_0.zip'),
('C# Database v1.2', 'Enhanced database features', 2, '1.2.0', '2025-07-05', 0, 9, '/releases/csharp_db_v1_2.zip'),
('HTML UI v1.0', 'First version of HTML user interface', 3, '1.0.0', '2025-07-01', 0, 10, '/releases/html_ui_v1_0.zip'),
('HTML UI v2.0', 'Responsive design update', 3, '2.0.0', '2025-07-10', 0, 10, '/releases/html_ui_v2_0.zip'),
('Java Advanced v1.0', 'First release with advanced Java features', 4, '1.0.0', '2025-07-01', 0, 7, '/releases/java_advanced_v1_0.zip'),
('C# Web API v1.0', 'Initial API release', 5, '1.0.0', '2025-07-06', 0, 11, '/releases/csharp_api_v1_0.zip'),
('HTML Mobile v1.0', 'Mobile responsive version', 6, '1.0.0', '2025-07-11', 0, 8, '/releases/html_mobile_v1_0.zip'),
('Python Analytics v1.0', 'Data analysis features', 7, '1.0.0', '2025-07-21', 0, 12, '/releases/python_analytics_v1_0.zip'),
('Python Scraper v1.0', 'Web scraping functionality', 8, '1.0.0', '2025-07-21', 0, 7, '/releases/python_scraper_v1_0.zip');
-- ========================
-- 11. Table: Notification
-- ========================
CREATE TABLE Notification (
    notification_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    sender_id INT NOT NULL,
    is_public BOOLEAN DEFAULT TRUE, -- luôn là TRUE vì gửi cho toàn bộ người dùng
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES `user`(user_id)
);


INSERT INTO Notification (title, message, sender_id) VALUES
('Chào mừng đến hệ thống!', 'Chúc bạn có trải nghiệm tuyệt vời với hệ thống quản lý dự án.', 1),
('Bảo trì hệ thống', 'Hệ thống sẽ được bảo trì vào lúc 00:00 đêm nay.', 1),
('Cập nhật tính năng', 'Chúng tôi đã thêm tính năng theo dõi tiến độ dự án.', 1),
('Lưu ý bảo mật', 'Vui lòng đổi mật khẩu định kỳ để bảo vệ tài khoản của bạn.', 1),
('Thông báo nghỉ lễ', 'Hệ thống sẽ không hoạt động từ ngày 30/4 đến 1/5.', 1);

CREATE TABLE Release_Comment (
        comment_id INT AUTO_INCREMENT PRIMARY KEY,
        release_id INT,
        user_id INT,
        comment_text TEXT,
        created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
        FOREIGN KEY (release_id) REFERENCES `Release`(release_id),
        FOREIGN KEY (user_id) REFERENCES `user`(user_id)
    );


