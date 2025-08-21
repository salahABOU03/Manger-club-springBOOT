CREATE DATABASE IF NOT EXISTS cours_manager_db;
USE cours_manager_db;

CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS course (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date DATETIME NOT NULL,
    moniteur_id BIGINT,
    client_id BIGINT,
    status VARCHAR(50),
    FOREIGN KEY (moniteur_id) REFERENCES user(id),
    FOREIGN KEY (client_id) REFERENCES user(id)
);