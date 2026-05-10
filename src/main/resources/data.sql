INSERT INTO fix_role(usr_id, usr_role_name) VALUES
(1, 'ADMIN'),
(2, 'USER'),
(3, 'CALLCENTER');

INSERT INTO fix_user(use_id, use_name, use_email, use_passwd, usr_id) VALUES
(1, 'Juan Pérez','juan@tickets.com', '$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 1),
(2, 'María García', 'maria@tickets.com', '$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 2),
(3, 'Carlos Ramírez', 'carlos@tickets.com','$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 2),
(4, 'Ana Martínez', 'ana@tickets.com', '$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 3),
(5, 'Ana Torres', 'anatorres@tickets.com', '$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 3),
(6, 'Fabiola Moreno', 'fabiola.moreno2207@gmail.com', '$2y$10$JTHKP.kV6qjPaEaOrkKqIu785n06ckQAqbljyK2EXadHdppn9Hct2', 1);



INSERT INTO cliente(nombre, email, telefono) VALUES
('Jose Mendez Espinoza', 'jose@correo.com', '555-2001'),
('Juan Morales Jimenez', 'juan@correo.com', '555-2002'),
('Patricia Reyes Reyes', 'paty@correo.com', '555-2003'),
('Luis Fernández López', 'luis@correo.com', '555-2004'),
('María Torres Díaz', 'maria.torres@correo.com', '555-2005'),
('Carlos Ramírez Soto', 'carlos.ramirez@correo.com', '555-2006'),
('Ana González Pérez', 'ana.gonzalez@correo.com', '555-2007'),
('Ricardo Mendoza Cruz', 'ricardo.mendoza@correo.com', '555-2008'),
('Claudia Vega Herrera', 'claudia.vega@correo.com', '555-2009'),
('Miguel Herrera Ruiz', 'miguel.herrera@correo.com', '555-2010'),
('Gabriela Flores León', 'gabriela.flores@correo.com', '555-2011'),
('Héctor Sánchez Lara', 'hector.sanchez@correo.com', '555-2012'),
('Paola Reyes Martínez', 'paola.reyes@correo.com', '555-2013'),
('Andrés Navarro Silva', 'andres.navarro@correo.com', '555-2014'),
('Mónica Jiménez Rojas', 'monica.jimenez@correo.com', '555-2015'),
('Francisco Silva Campos', 'francisco.silva@correo.com', '555-2016'),
('Isabel Paredes Luna', 'isabel.paredes@correo.com', '555-2017'),
('Diego Estrada Gómez', 'diego.estrada@correo.com', '555-2018'),
('Verónica Campos Rivera', 'veronica.campos@correo.com', '555-2019'),
('Arturo León Salas', 'arturo.leon@correo.com', '555-2020');

--INSERT INTO ticket(fecha, falla, observaciones, id_cliente) VALUES
--('2026-03-01', 'Error de conexión', 'La bocina no enlaza al bluetooth', 1),
--('2026-03-02', 'Falla de encendido', 'No enciende', 2),
--('2026-03-03', 'Pantalla en blanco', 'La pantalla no tiene imagen', 3);



INSERT INTO parte(sku, descripcion, ubicacion, stock) VALUES
('P2026-A001', 'Cable', 'B1', 15),
('P2026-A002', 'Mainboard', 'B2', 50),
('P2026-A003', 'Powerboard', 'B3', 30),
('P2026-R001', 'Cono de bocina 6 pulgadas', 'K1', 40),
('P2026-R002', 'Cono de bocina 10 pulgadas', 'K2', 25),
('P2026-R003', 'Bobina de voz 2 pulgadas', 'K3', 60),
('P2026-R004', 'Bobina de voz 4 pulgadas', 'K4', 30),
('P2026-R005', 'Imán de bocina estándar', 'K5', 20),
('P2026-R006', 'Imán de bocina neodimio', 'K6', 15),
('P2026-R007', 'Rejilla protectora metálica', 'K7', 50),
('P2026-R008', 'Rejilla plástica negra', 'K8', 70),
('P2026-R009', 'Terminal de conexión doble', 'K9', 100),
('P2026-R010', 'Cable interno de bocina', 'K10', 200),
('P2026-R011', 'Suspensión de goma 6 pulgadas', 'K11', 35),
('P2026-R012', 'Suspensión de tela 10 pulgadas', 'K12', 25),
('P2026-R013', 'Diafragma para tweeter', 'K13', 45),
('P2026-R014', 'Diafragma para driver', 'K14', 30),
('P2026-R015', 'Caja acústica madera MDF', 'K15', 12);

INSERT INTO producto(sku, nombre, serie, ubicacion) VALUES
('2026WA01', 'Soundbar', 'SER123', 'A1'),
('2026WB02', 'Soundlink', 'SER876', 'A1'),
('2026WC03', 'Bass Module', 'SER098', 'A3'),
('2026WD04', 'Bocina portátil Bluetooth', 'SER201', 'B1'),
('2026WE05', 'Bocina inalámbrica WiFi', 'SER202', 'B2'),
('2026WF06', 'Bocina inteligente con asistente', 'SER203', 'B3'),
('2026WG07', 'Bocina de escritorio USB', 'SER204', 'C1'),
('2026WH08', 'Bocina profesional PA', 'SER205', 'C2'),
('2026WI09', 'Bocina portátil resistente al agua', 'SER206', 'C3'),
('2026WJ10', 'Bocina de auto 6 pulgadas', 'SER207', 'D1'),
('2026WK11', 'Bocina de auto 10 pulgadas', 'SER208', 'D2'),
('2026WL12', 'Bocina estéreo 2.1', 'SER209', 'D3'),
('2026WM13', 'Bocina estéreo 5.1', 'SER210', 'E1'),
('2026WN14', 'Bocina de techo empotrable', 'SER211', 'E2'),
('2026WO15', 'Bocina de pared', 'SER212', 'E3');

INSERT INTO producto_parte (id_producto, id_parte, cantidad) VALUES
(1, 1, 1),
(1, 2, 2),
(2, 3, 1);

INSERT INTO ticket(id_ticket,id_cliente,fecha) VALUES
(1,3,'2026-03-24'),
(2,1,'2026-03-06'),
(3,3,'2026-03-08'),
(4,2,'2026-03-10'),
(5,1,'2026-03-12'),
(6,2,'2026-03-14'),
(7,3,'2026-03-15'),
(8,1,'2026-03-16'),
(9,2,'2026-03-18'),
(10,3,'2026-03-19'),
(11,1,'2026-03-20'),
(12,2,'2026-03-21'),
(13,3,'2026-03-22'),
(14,1,'2026-03-23'),
(15,2,'2026-03-25'),
(16,3,'2026-03-26'),
(17,1,'2026-03-27'),
(18,2,'2026-03-28'),
(19,3,'2026-03-29'),
(20,1,'2026-03-30');
INSERT INTO detalle_ticket(id_detalle,id_ticket,id_producto,cantidad) VALUES
(1,1,3,2),
(2,1,2,2);

