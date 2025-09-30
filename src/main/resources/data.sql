USE bios_work;

SET FOREIGN_KEY_CHECKS = 0; 





INSERT INTO area (id, nombre) VALUES
(1, 'Tecnología y Sistemas'),
(2, 'Recursos Humanos'),
(3, 'Marketing y Comunicación'),
(4, 'Administración y Finanzas'),
(5, 'Logística y Operaciones');

-- ===================
-- 2. INSERTS USUARIOS
-- ===================

-- Clientes
INSERT INTO usuarios (usuario, password, tipo_usuario, rut, nombre, url) VALUES
('empresa1', 'pass1234', 'CLIENTE', 12345678, 'Empresa Uno', 'http://empresa1.com'),
('empresa2', 'pass5678', 'CLIENTE', 87654321, 'Empresa Dos', 'http://empresa2.com'),
('techsol', 'pass123', 'CLIENTE', 11111111, 'Tech Solutions', 'http://techsol.com'),
('bioswork', 'pass456', 'CLIENTE', 22222222, 'Bios Work', 'http://bioswork.com'),
('retailmax', 'pass789', 'CLIENTE', 33333333, 'Retail Max', 'http://retailmax.com');

-- Postulantes
INSERT INTO usuarios (usuario, password, tipo_usuario, ci, nombreComp, fechaNac, departamento) VALUES
('juanp', 'fff111', 'POSTULANTE', '45000001', 'Juan Pérez', '1995-05-15', 'Montevideo'),
('anag', 'ggg222', 'POSTULANTE', '48000002', 'Ana Gómez', '1998-03-10', 'Canelones');
('anag', 'ggg222', 'POSTULANTE', '58000004', 'Anaita sosa', '1994-05-20', 'Maldonado');

-- Consultores
INSERT INTO usuarios (usuario, password, tipo_usuario) VALUES
('consultor1', 'hhh333', 'CONSULTOR'),
('consultor2', 'iii444', 'CONSULTOR');

-- ===================
-- 3. INSERTS OFERTAS
-- ===================
INSERT INTO ofertas (id, fechaPub, fechaCierre, titulo, area_nombre, descripcion, vacantes) VALUES
(1, '2025-09-29', '2025-10-29', 'Desarrollador Java', 'Tecnología y Sistemas', 'Desarrollo de aplicaciones Java', 3),
(2, '2025-09-30', '2025-10-30', 'Analista de RRHH', 'Recursos Humanos', 'Gestión de personal y selección', 2),
(3, '2025-09-29', '2025-11-01', 'Community Manager', 'Marketing y Comunicación', 'Manejo de redes sociales', 1),
(4, '2025-09-28', '2025-10-28', 'Contador Junior', 'Administración y Finanzas', 'Contabilidad y reportes financieros', 2),
(5, '2025-09-27', '2025-10-27', 'Coordinador Logístico', 'Logística y Operaciones', 'Supervisión de procesos logísticos', 1);


-- ===========================
-- 4. INSERTS POSTULACIONES
-- ===========================

INSERT INTO postulacion (oferta_id, postulante_usuario, fecha_postulacion) VALUES
(101, 'juanp', NOW()), 
(101, 'anag', NOW()), 
(102, 'juanp', NOW()), 
(103, 'anag', NOW());

SET FOREIGN_KEY_CHECKS = 1; 
