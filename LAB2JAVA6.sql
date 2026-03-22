CREATE DATABASE J6Security2;
GO
USE J6Security2;
GO

CREATE TABLE J6users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(500) NOT NULL,
    enabled BIT NOT NULL
);

CREATE TABLE J6roles (
    id VARCHAR(50) PRIMARY KEY,
    name NVARCHAR(50) NOT NULL
);

CREATE TABLE J6userroles (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    roleid VARCHAR(50) NOT NULL,
    FOREIGN KEY (username) REFERENCES J6users(username),
    FOREIGN KEY (roleid) REFERENCES J6roles(id)
);

-- Chèn dữ liệu mẫu
INSERT INTO J6users(username, password, enabled) VALUES
('user@gmail.com', '{noop}123', 1),
('admin@gmail.com', '{noop}123', 1),
('both@gmail.com', '{noop}123', 1);

INSERT INTO J6roles(id, name) VALUES
('ROLE_USER', N'Nhân viên'),
('ROLE_ADMIN', N'Quản lý');

INSERT INTO J6userroles(username, roleid) VALUES
('user@gmail.com', 'ROLE_USER'),
('admin@gmail.com', 'ROLE_ADMIN'),
('both@gmail.com', 'ROLE_USER'),
('both@gmail.com', 'ROLE_ADMIN');