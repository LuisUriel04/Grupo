



CREATE PROCEDURE IF NOT EXISTS cargar_datos_iniciales()
BEGIN
    IF NOT EXISTS (
        SELECT *
        FROM logs
    ) THEN




-- 1. AREAS
INSERT INTO areas (nombre) VALUES
('Tecnología y Sistemas'),
('Recursos Humanos'),
('Marketing y Comunicación'),
('Administración y Finanzas'),
('Logística y Operaciones');

-- 2 ROLES
INSERT INTO roles(nombre_rol)
VALUES
    ('consultor'),
    ('gerente'),
    ('postulante'),
    ('cliente');

-- pepe pas 123456   (consultor)
 -- bios  pass  bios12 (cliente)
 -- retail pass retail (consultor)
 -- postu1 pass aaaaaa (postulante) 
-- cliente 2 pass bbbbbb (cliente)

-- 3 USUARIOS
INSERT INTO usuarios (usuario, password, activo) VALUES
('pepe', '$2a$12$0ZTGyHrobcJ9Z73nPPcInuMCsBL59Atmzr2u7HarCBgUFciPBIscC', 1),     -- Consultor rol gerente
('bios', '$2a$12$.Gg88riDhMxqYR6u80YogOrpnqS1EmijSoDIYktEnzdBBLkxkmZ1e', 1),     -- Cliente 1
('retail', '$2a$12$ApiJ3AL1YfoZoK/jRsPI9Ox8C44o3H6IEA3BM5KiO8YzOx84jQgtS', 1), -- Consultor 2
('postu1', '$2a$12$qTGWHgj5lOxKIR6XTqYMU.GC8Crv44B489ZlgKsF1lqdaUGEw2tlS', 1), -- Postulante 1
('cliente2', '$2a$12$v7dWXvBwksHc8VhY9bcPEeg7nHOJCxlbQDMeyxSSaorqeTdaT2GUq', 1), -- Cliente 2
('cliente3', '$2a$12$q9S8XgQf2dD4W3nF6tL5W.h5Y7c2FfJ5L6L1J9K2L4D3Z2E1A0E', 1); 

-- 4 CONSULTORES
INSERT INTO consultores (usuario) VALUES
('pepe'),
('retail'); 


-- 5 CLIENTES
INSERT INTO clientes (usuario, rut, nombre, url, consultor_id) VALUES
('bios', 11111111, 'BiosWork', 'http://bioswork.com', 'pepe'),       -- Asignado a pepe
('cliente2', 22222222, 'TechCorp Ltda.', 'http://techcorp.com', 'pepe'),   -- Asignado a pepe
('cliente3', 33333333, 'Finanzas Global', 'http://finanzasglobal.com', 'retail'); -- Asignado a retail


-- 6 POSTULANTES
INSERT INTO postulantes (usuario, ci, nombre_comp, fecha_nac, departamento, tiene_archivo) VALUES
('postu1', '45678901', 'Carlos López', '1986-07-20', 'Montevideo', 0);


-- 7 ASIGNACION DE ROLES
INSERT INTO usuarios_roles (usuario_nombre_usuario, rol_nombre_rol) VALUES
('pepe', 'gerente'),
('bios', 'cliente'),
('retail', 'consultor'),
('postu1', 'postulante'),
('cliente2', 'cliente'),
('cliente3', 'cliente'); 



-- 8. OFERTAS 
INSERT INTO ofertas (id, fecha_pub, fecha_cierre, titulo, area_nombre, descripcion, vacantes, cliente_id) VALUES
(1, CURRENT_DATE, '2025-12-29', 'Desarrollador Java', 'Tecnología y Sistemas', 'Desarrollo de aplicaciones Java', 3, 'bios'),    
(2, CURRENT_DATE, '2025-12-30', 'Analista de RRHH', 'Recursos Humanos', 'Gestión de personal y selección', 2, 'cliente2'),  
(3, CURRENT_DATE, '2025-12-01', 'Community Manager', 'Marketing y Comunicación', 'Manejo de redes sociales', 1, 'cliente3'),  
(4, CURRENT_DATE, '2025-12-28', 'Contador Junior', 'Administración y Finanzas', 'Contabilidad y reportes financieros', 2, 'bios'),      
(5, CURRENT_DATE, '2025-12-27', 'Coordinador Logístico', 'Logística y Operaciones', 'Supervisión de procesos logísticos', 1, 'cliente2');

-- 9. POSTULACIONES 
INSERT INTO fecha_postulacion (postulante_id, oferta_id, fecha_pos) VALUES
('postu1', 1, CURRENT_TIMESTAMP);
--('ana', 1, CURRENT_TIMESTAMP),
--('juan', 2, CURRENT_TIMESTAMP),
--('jose', 3, CURRENT_TIMESTAMP);



        INSERT INTO logs(fecha_hora, mensaje)
        VALUES (NOW(), 'Datos iniciales cargados.');
    END IF;
END^;

CALL cargar_datos_iniciales()^;

--SET FOREIGN_KEY_CHECKS = 0;

--SET FOREIGN_KEY_CHECKS = 1;

