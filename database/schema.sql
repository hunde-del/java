DROP DATABASE IF EXISTS todo_management;
CREATE DATABASE todo_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE todo_management;

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  email VARCHAR(120) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  full_name VARCHAR(120) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE tasks (
  task_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  task_title VARCHAR(150) NOT NULL,
  task_description TEXT,
  priority_level ENUM('High','Medium','Low') NOT NULL DEFAULT 'Medium',
  category ENUM('Personal','Work','Study','Other') NOT NULL DEFAULT 'Other',
  due_date DATE NOT NULL,
  completion_status ENUM('Pending','Completed') NOT NULL DEFAULT 'Pending',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_tasks_users FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
  INDEX idx_tasks_user_status (user_id, completion_status),
  INDEX idx_tasks_due_date (due_date),
  INDEX idx_tasks_priority (priority_level)
) ENGINE=InnoDB;

-- Password for both sample accounts: Demo@1234
INSERT INTO users (username, email, password_hash, full_name) VALUES
('demo', 'demo@example.com', '120000:YWFhYWFhYWFhYWFhYWFhYQ==:AUXhUz54tHL27O8QapPv2XL36IF99IobQUOzS/XqUOY=', 'Demo User'),
('student', 'student@example.com', '120000:YWFhYWFhYWFhYWFhYWFhYQ==:AUXhUz54tHL27O8QapPv2XL36IF99IobQUOzS/XqUOY=', 'Student Planner');

INSERT INTO tasks (user_id, task_title, task_description, priority_level, category, due_date, completion_status) VALUES
(1, 'Finish database report', 'Finalize ER diagram, relationship notes, and SQL deliverable.', 'High', 'Study', CURRENT_DATE(), 'Pending'),
(1, 'Weekly planning review', 'Review goals, deadlines, and productivity metrics.', 'Medium', 'Personal', DATE_ADD(CURRENT_DATE(), INTERVAL 2 DAY), 'Pending'),
(1, 'Submit sprint update', 'Share project progress and blockers with the team.', 'High', 'Work', DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), 'Pending'),
(1, 'Read chapter on Servlets', 'Review MVC request flow and session management.', 'Low', 'Study', DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 'Completed'),
(1, 'Grocery list', 'Prepare weekend grocery and household essentials list.', 'Low', 'Personal', DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), 'Pending'),
(2, 'Prepare presentation slides', 'Create concise slides for productivity app demo.', 'High', 'Study', DATE_ADD(CURRENT_DATE(), INTERVAL 3 DAY), 'Pending'),
(2, 'Clean workspace', 'Organize desk and archive old notes.', 'Low', 'Personal', CURRENT_DATE(), 'Completed');
