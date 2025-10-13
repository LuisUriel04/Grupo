
SET FOREIGN_KEY_CHECKS = 0;

-- 1. AREAS
INSERT INTO areas (nombre) VALUES
('Tecnología y Sistemas'),
('Recursos Humanos'),
('Marketing y Comunicación'),
('Administración y Finanzas'),
('Logística y Operaciones');

-- Inserta la tabla base de roles (si es necesario)
INSERT INTO roles(nombre_rol)
VALUES
    ('consultor'),
    ('gerente'),
    ('postulante'),
    ('cliente');

-- pepe pas 123456 consultor
 -- bios  pass  bios12
 -- retail pass retail consultor
 -- postulante1 pass aaaaaa
-- cliente 2 pass bbbbbb
INSERT INTO usuarios (usuario, password, activo) VALUES
('pepe', '$2a$12$0ZTGyHrobcJ9Z73nPPcInuMCsBL59Atmzr2u7HarCBgUFciPBIscC', 1),     -- Consultor rol gerente
('bios', '$2a$12$.Gg88riDhMxqYR6u80YogOrpnqS1EmijSoDIYktEnzdBBLkxkmZ1e', 1),     -- Cliente 1
('retail', '$2a$12$ApiJ3AL1YfoZoK/jRsPI9Ox8C44o3H6IEA3BM5KiO8YzOx84jQgtS', 1), -- Consultor 2
('postu1', '$2a$12$qTGWHgj5lOxKIR6XTqYMU.GC8Crv44B489ZlgKsF1lqdaUGEw2tlS', 1), -- Postulante 1
('cliente2', '$2a$12$v7dWXvBwksHc8VhY9bcPEeg7nHOJCxlbQDMeyxSSaorqeTdaT2GUq', 1), -- Cliente 2
('cliente3', '$2a$12$q9S8XgQf2dD4W3nF6tL5W.h5Y7c2FfJ5L6L1J9K2L4D3Z2E1A0E', 1); 

-- 2) Consultores (Heredan de Usuarios)
INSERT INTO consultores (usuario) VALUES
('pepe'),
('retail'); 


--  Clientes (Heredan de Usuarios y tienen FK a Consultor)
INSERT INTO clientes (usuario, rut, nombre, url, consultor_id) VALUES
('bios', 11111111, 'BiosWork', 'http://bioswork.com', 'pepe'),       -- Asignado a pepe
('cliente2', 22222222, 'TechCorp Ltda.', 'http://techcorp.com', 'pepe'),   -- Asignado a pepe
('cliente3', 33333333, 'Finanzas Global', 'http://finanzasglobal.com', 'retail'); -- Asignado a retail

-- Postulantes (Heredan de Usuarios)

INSERT INTO postulantes (usuario, ci, nombre_comp, fecha_nac, departamento, tiene_archivo) VALUES
('postu1', '45678901', 'Carlos López', '1986-07-20', 'Montevideo', 0);


-- 5) Asignación de Roles (Crucial)
INSERT INTO usuarios_roles (usuario_nombre_usuario, rol_nombre_rol) VALUES
('pepe', 'gerente'),
('bios', 'cliente'),
('retail', 'consultor'),
('postu1', 'postulante'),
('cliente2', 'cliente'),
('cliente3', 'cliente'); 


-- 5. OFERTAS (¡Corregido!)
INSERT INTO ofertas (fecha_pub, fecha_cierre, titulo, area_nombre, descripcion, vacantes, cliente_id) VALUES
('2025-09-29', '2025-10-29', 'Desarrollador Java', 'Tecnología y Sistemas', 'Desarrollo de aplicaciones Java', 3, 'bios'),      -- Usar 'bios' (o 11111111 si usas rut)
('2025-09-30', '2025-10-30', 'Analista de RRHH', 'Recursos Humanos', 'Gestión de personal y selección', 2, 'cliente2'),   -- Usar 'cliente2'
('2025-09-29', '2025-11-01', 'Community Manager', 'Marketing y Comunicación', 'Manejo de redes sociales', 1, 'cliente3'),   -- Usar 'cliente3'
('2025-09-28', '2025-10-28', 'Contador Junior', 'Administración y Finanzas', 'Contabilidad y reportes financieros', 2, 'bios'),      -- Ejemplo: usar 'bios' de nuevo
('2025-09-27', '2025-10-27', 'Coordinador Logístico', 'Logística y Operaciones', 'Supervisión de procesos logísticos', 1, 'cliente2'); -- Ejemplo: usar 'cliente2' de nuevo

-- 6. POSTULACIONES
INSERT INTO fecha_postulacion (postulante_id, oferta_id, fecha_pos) VALUES
('juanp', 1, '2025-09-29 10:30:00'),
('anag', 1, '2025-09-29 11:45:00'),
('juanp', 2, '2025-09-30 09:15:00'),
('anag', 3, '2025-09-29 14:20:00'),
('anaitas', 1, '2025-09-29 16:00:00'),
('anaitas', 4, '2025-09-28 13:30:00');

SET FOREIGN_KEY_CHECKS = 1;