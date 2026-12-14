-- Виконати один раз від імені root (MySQL Workbench або mysqlsh --sql -u root -p)
CREATE USER IF NOT EXISTS 'user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON store.* TO 'user'@'localhost';
GRANT ALL PRIVILEGES ON todo.* TO 'user'@'localhost';
GRANT CREATE ON *.* TO 'user'@'localhost';
FLUSH PRIVILEGES;
