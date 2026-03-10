-- =============================================
-- Script para crear la base de datos ForoHub
-- Ejecuta esto en MySQL antes de arrancar la app
-- =============================================

-- Crea la base de datos si no existe
CREATE DATABASE IF NOT EXISTS ForoHub;
USE ForoHub;

-- =============================================
-- Tabla de tópicos (hilos del foro)
-- =============================================
CREATE TABLE IF NOT EXISTS topico (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo         VARCHAR(255) NOT NULL,       -- Título del hilo
    mensaje        TEXT         NOT NULL,       -- Contenido del mensaje
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP, -- Se llena automáticamente
    status         VARCHAR(50),                -- Estado: ABIERTO, CERRADO, etc.
    autor          VARCHAR(100),               -- Nombre del autor
    curso          VARCHAR(100)                -- Curso al que pertenece
);

-- =============================================
-- Tabla de usuarios (para autenticación)
-- =============================================
CREATE TABLE IF NOT EXISTS usuario (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,    -- Nombre de usuario único
    password VARCHAR(255) NOT NULL            -- Contraseña encriptada con BCrypt
);

-- =============================================
-- Usuario de prueba (contraseña: "123456")
-- La contraseña está encriptada con BCrypt
-- Puedes generar una nueva en: https://bcrypt-generator.com
-- =============================================
INSERT INTO usuario (username, password)
VALUES ('admin', '$2a$10$Y.3mh1FgQJkbpRsAVn6GzOxBLQQWcO5sRlnj4gSxTjEBFxMk2.9Zy')
ON DUPLICATE KEY UPDATE username = username;
