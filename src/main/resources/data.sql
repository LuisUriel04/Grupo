
SET FOREIGN_KEY_CHECKS = 0;

-- 1. AREAS
INSERT INTO areas (nombre) VALUES
('Tecnología y Sistemas'),
('Recursos Humanos'),
('Marketing y Comunicación'),
('Administración y Finanzas'),
('Logística y Operaciones');

INSERT INTO roles(nombre_rol)
        VALUES
            ('consultor'),
            ('gerente'),
            ('postulante'),
            ('cliente');

-- 3. CLIENTES

 -- pepe pas 123456
 -- bios  pass  bios12
 -- retail pass retail
 -- postulante1 pas 654321
-- 1) Usuarios
INSERT INTO usuarios (usuario, password, activo) VALUES
('pepe', '$2a$12$ujtcH8azoAL5h1CWXhoJq.xiZBXWD9t0QM0GVlNaIVN1y95p0aBEq', 1),
('bios', '$2a$12$.Gg88riDhMxqYR6u80YogOrpnqS1EmijSoDIYktEnzdBBLkxkmZ1e', 1),
('retail', '$2a$12$ApiJ3AL1YfoZoK/jRsPI9Ox8C44o3H6IEA3BM5KiO8YzOx84jQgtS', 1);


-- 2) Consultores
INSERT INTO consultores (usuario) VALUES
('pepe'),
('bios'),
('retail');

-- 3) Clientes (FK hacia un consultor)
INSERT INTO clientes (usuario, rut, nombre, url, consultor_id) VALUES
('bios', 11111111, 'BiosWork', 'http://bioswork.com', 'bios');

-- 4) Postulantes
NSERT INTO postulantes (usuario, ci, nombre_comp, fecha_nac, departamento) VALUES
('pepe', '45678901', 'Carlos López', '20/07/1986', 'Montevideo');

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