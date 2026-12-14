-- Виконати від імені root, якщо MySQL встановлений локально (замість docker compose up -d)
CREATE DATABASE IF NOT EXISTS todo CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON todo.* TO 'user'@'localhost';
FLUSH PRIVILEGES;
