CREATE DATABASE login_system;

USE login_system;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO users(username,password)
VALUES('admin','1234');