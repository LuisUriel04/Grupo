
SET FOREIGN_KEY_CHECKS = 0;

-- 1. AREAS
INSERT INTO areas (nombre) VALUES
('Tecnología y Sistemas'),
('Recursos Humanos'),
('Marketing y Comunicación'),
('Administración y Finanzas'),
('Logística y Operaciones');

-- 2. CONSULTORES
INSERT INTO usuarios (usuario, password, tipo_usuario) VALUES
('consultor1', 'hhh333', 'CONSULTOR'),
('consultor2', 'iii444', 'CONSULTOR');

-- 3. CLIENTES
INSERT INTO usuarios (usuario, password, tipo_usuario, rut, nombre, url, consultor_id) VALUES
('empresa1', 'pass1234', 'CLIENTE', 12345678, 'Empresa Uno', 'http://empresa1.com', 'consultor1'),
('empresa2', 'pass5678', 'CLIENTE', 87654321, 'Empresa Dos', 'http://empresa2.com', 'consultor1'),
('techsol', 'pass123', 'CLIENTE', 11111111, 'Tech Solutions', 'http://techsol.com', 'consultor2'),
('bioswork', 'pass456', 'CLIENTE', 22222222, 'Bios Work', 'http://bioswork.com', 'consultor2'),
('retailmax', 'pass789', 'CLIENTE', 33333333, 'Retail Max', 'http://retailmax.com', 'consultor1');

-- 4. POSTULANTES
-- Correcto (con guión bajo)
INSERT INTO usuarios (usuario, password, tipo_usuario, ci, nombre_comp, fecha_nac, departamento) VALUES
('juanp', 'fff111', 'POSTULANTE', '45000001', 'Juan Pérez', '1995-05-15', 'Montevideo'),
('anag', 'ggg222', 'POSTULANTE', '48000002', 'Ana Gómez', '1998-03-10', 'Canelones'),
('anaitas', 'ggg223', 'POSTULANTE', '58000004', 'Anaita Sosa', '1994-05-20', 'Maldonado');

-- 5. OFERTAS (nombres de columna corregidos)
INSERT INTO ofertas (fecha_pub, fecha_cierre, titulo, area_nombre, descripcion, vacantes, cliente_id) VALUES
('2025-09-29', '2025-10-29', 'Desarrollador Java', 'Tecnología y Sistemas', 'Desarrollo de aplicaciones Java', 3, 'empresa1'),
('2025-09-30', '2025-10-30', 'Analista de RRHH', 'Recursos Humanos', 'Gestión de personal y selección', 2, 'empresa2'),
('2025-09-29', '2025-11-01', 'Community Manager', 'Marketing y Comunicación', 'Manejo de redes sociales', 1, 'techsol'),
('2025-09-28', '2025-10-28', 'Contador Junior', 'Administración y Finanzas', 'Contabilidad y reportes financieros', 2, 'bioswork'),
('2025-09-27', '2025-10-27', 'Coordinador Logístico', 'Logística y Operaciones', 'Supervisión de procesos logísticos', 1, 'retailmax');

-- 6. POSTULACIONES
INSERT INTO fecha_postulacion (postulante_id, oferta_id, fecha_pos) VALUES
('juanp', 1, '2025-09-29 10:30:00'),
('anag', 1, '2025-09-29 11:45:00'),
('juanp', 2, '2025-09-30 09:15:00'),
('anag', 3, '2025-09-29 14:20:00'),
('anaitas', 1, '2025-09-29 16:00:00'),
('anaitas', 4, '2025-09-28 13:30:00');

SET FOREIGN_KEY_CHECKS = 1;