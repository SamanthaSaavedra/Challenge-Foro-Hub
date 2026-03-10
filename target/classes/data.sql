-- Topicos de ejemplo para desarrollo
-- Nota: fecha_creacion se asigna aqui porque este INSERT es SQL directo (no pasa por @PrePersist)
-- H2 usa CURRENT_TIMESTAMP en lugar de NOW()
INSERT INTO topico (titulo, mensaje, fecha_creacion, status, autor, curso)
VALUES ('Bienvenida al foro', 'Este es el primer topico del foro ForoHub.', CURRENT_TIMESTAMP, 'ABIERTO', 'admin', 'General');

INSERT INTO topico (titulo, mensaje, fecha_creacion, status, autor, curso)
VALUES ('Como usar Spring Security?', 'Tengo dudas sobre como configurar JWT con Spring Boot 3.', CURRENT_TIMESTAMP, 'ABIERTO', 'admin', 'Java Backend');

INSERT INTO topico (titulo, mensaje, fecha_creacion, status, autor, curso)
VALUES ('Paginacion con Spring Data', 'Como implementar paginacion y ordenamiento correctamente?', CURRENT_TIMESTAMP, 'ABIERTO', 'admin', 'Java Backend');
