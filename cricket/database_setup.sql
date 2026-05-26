-- Mahotsav Cricket Championship Database Setup Script
-- Run this script in MySQL Workbench or MySQL command line

-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS cricket_management;

-- Use the database
USE cricket_management;

-- The tables will be automatically created by Hibernate when you run the application
-- This script is just for reference and manual setup if needed

-- Sample data insertion (optional - for testing)

-- Insert sample teams
INSERT INTO teams (team_name, institute_name, captain, vice_captain, pool_number, promoted) VALUES
('VFSTR Warriors', 'VFSTR', 'Rajesh Kumar', 'Suresh Patel', 1, false),
('VLITS Champions', 'VLITS', 'Amit Singh', 'Rahul Sharma', 1, false),
('VPC Tigers', 'VPC', 'Vijay Kumar', 'Arun Reddy', 2, false),
('VFSTR Eagles', 'VFSTR', 'Kiran Kumar', 'Mohan Rao', 2, false);

-- Insert sample players for VFSTR Warriors (Team ID: 1)
INSERT INTO players (name, registration_number, year, branch, section, mobile_number, team_id) VALUES
('Rajesh Kumar', '21BCE1001', 2, 'CSE', 'A', '9876543210', 1),
('Suresh Patel', '21BCE1002', 2, 'CSE', 'A', '9876543211', 1),
('Ramesh Babu', '21BCE1003', 3, 'CSE', 'B', '9876543212', 1),
('Krishna Murthy', '21BCE1004', 2, 'IT', 'A', '9876543213', 1),
('Venkat Rao', '21BCE1005', 2, 'ECE', 'A', '9876543214', 1),
('Sai Kumar', '21BCE1006', 3, 'CSE', 'A', '9876543215', 1),
('Prakash Reddy', '21BCE1007', 2, 'MECH', 'B', '9876543216', 1),
('Naveen Kumar', '21BCE1008', 2, 'CSE', 'C', '9876543217', 1),
('Mahesh Babu', '21BCE1009', 3, 'IT', 'A', '9876543218', 1),
('Ravi Teja', '21BCE1010', 2, 'ECE', 'B', '9876543219', 1),
('Charan Kumar', '21BCE1011', 2, 'CSE', 'A', '9876543220', 1),
('Harish Rao', '21BCE1012', 3, 'MECH', 'A', '9876543221', 1),
('Srikanth Reddy', '21BCE1013', 2, 'IT', 'B', '9876543222', 1);

-- Verify data
SELECT * FROM teams;
SELECT * FROM players;

-- Useful queries for testing

-- Get all teams by institute
SELECT * FROM teams WHERE institute_name = 'VFSTR';

-- Get all players in a team
SELECT p.* FROM players p 
JOIN teams t ON p.team_id = t.id 
WHERE t.team_name = 'VFSTR Warriors';

-- Count players per team
SELECT t.team_name, COUNT(p.id) as player_count 
FROM teams t 
LEFT JOIN players p ON t.id = p.team_id 
GROUP BY t.id, t.team_name;

-- Get teams by pool
SELECT * FROM teams WHERE pool_number = 1;

-- Get promoted teams
SELECT * FROM teams WHERE promoted = true;

-- Clean up (use with caution)
-- DELETE FROM players;
-- DELETE FROM teams;
-- DROP DATABASE cricket_management;
