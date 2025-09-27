-- #############################################
-- INSERTS PARA TABLAS INICIALES Y AUXILIARES
-- #############################################


INSERT INTO departamento (id, nombre) VALUES
(1, 'Artigas'), (2, 'Canelones'), (3, 'Cerro Largo'), (4, 'Colonia'),
(5, 'Durazno'), (6, 'Flores'), (7, 'Florida'), (8, 'Lavalleja'),
(9, 'Maldonado'), (10, 'Montevideo'), (11, 'Paysandú'), (12, 'Río Negro'),
(13, 'Rivera'), (14, 'Rocha'), (15, 'Salto'), (16, 'San José'),
(17, 'Soriano'), (18, 'Tacuarembó'), (19, 'Treinta y Tres');


INSERT INTO area (id, nombre) VALUES
(1, 'Tecnología y Sistemas'),
(2, 'Recursos Humanos'),
(3, 'Marketing y Comunicación'),
(4, 'Administración y Finanzas'),
(5, 'Logística y Operaciones');


INSERT INTO usuario (username, password) VALUES
('admin',  'aaa111'), -- Password: admin
('consultor', 'bbb111'); -- Password: consultor


INSERT INTO consultor (id, nombre, apellido, usuario_username) VALUES
(1, 'Administrador', 'Sistema', 'admin'),
(2, 'Ana', 'Gómez', 'consultor1');


INSERT INTO cliente (id, rut, nombre, url_web) VALUES
(1, '210000000012', 'BIOS Work S.A.', 'https://www.bioswork.com'),
(2, '210000000020', 'Tech Solutions Inc.', 'https://techsolutions.com'),
(3, '210000000039', 'Retail Max S.A.', NULL);


INSERT INTO oferta (id, fecha_pub, fecha_cierre, titulo, descripcion, vacantes, cliente_id, area_id) VALUES
(101, NOW(), '2025-10-30 00:00:00', 'Desarrollador Java Senior', 'Se busca desarrollador con experiencia en Spring Boot y microservicios.', 2, 2, 1),
(102, NOW(), '2025-11-15 00:00:00', 'Analista de RRHH', 'Búsqueda de profesional con experiencia en selección de personal.', 1, 1, 2),
(103, NOW(), '2025-09-29 00:00:00', 'Gerente de Logística', 'Puesto de alta responsabilidad en la cadena de suministro.', 1, 3, 5), -- Cierre cercano (vigente)
(104, '2025-01-01 00:00:00', '2025-02-01 00:00:00', 'Oferta Cerrada de Prueba', 'Esta oferta ya no está vigente.', 1, 2, 4); -- Oferta Cerrada

-- #############################################
-- INSERTS DE PRUEBA PARA POSTULANTES Y POSTULACIONES
-- #############################################


INSERT INTO postulante (id, cedula, nombre_completo, fecha_nac, curriculum, fotografia, departamento_id, usuario_username) VALUES
(201, '45000001', 'Juan Pérez', '1995-05-15', 'cv_juan_perez.pdf', 'foto_juan_perez.jpg', 10, 'juanp'), -- Montevideo
(202, '45000002', 'María Rodriguez', '2000-11-20', 'cv_maria_r.pdf', NULL, 2, 'mariar'), -- Canelones
(203, '45000003', 'Carlos Silva', '1988-08-25', 'cv_carlos_s.pdf', 'foto_carlos_s.png', 1, 'carloss'); -- Artigas

--  POSTULACIONES (Postulantes a Ofertas)

INSERT INTO postulacion (oferta_id, postulante_id, fecha_postulacion) VALUES
(101, 201, NOW()), -- Juan a Desarrollador Java
(101, 202, NOW()), -- María a Desarrollador Java
(102, 201, NOW()), -- Juan a Analista RRHH (Lleva 2)
(103, 203, NOW()); -- Carlos a Gerente Logística (Lleva 1)