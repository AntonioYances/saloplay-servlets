CREATE DATABASE IF NOT EXISTS saloplay_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'saloplay_user'@'localhost' IDENTIFIED BY 'Saloplay1234!';
GRANT ALL PRIVILEGES ON saloplay_db.* TO 'saloplay_user'@'localhost';
FLUSH PRIVILEGES;

USE saloplay_db;

CREATE TABLE IF NOT EXISTS sports (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO sports (name)
SELECT 'Fútbol'
WHERE NOT EXISTS (SELECT 1 FROM sports WHERE name = 'Fútbol');

INSERT INTO sports (name)
SELECT 'Baloncesto'
WHERE NOT EXISTS (SELECT 1 FROM sports WHERE name = 'Baloncesto');

INSERT INTO sports (name)
SELECT 'Tenis'
WHERE NOT EXISTS (SELECT 1 FROM sports WHERE name = 'Tenis');
