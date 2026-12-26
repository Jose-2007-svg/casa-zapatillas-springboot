USE bd_casazapatillas;

-- Tablas simples
INSERT INTO categoria (nombre, estado) VALUES
('Urbano', 1), ('Running', 1), ('Basketball', 1), ('Casual', 1), ('Skate', 1);

INSERT INTO marca (nombre, estado) VALUES
('Nike', 1), ('Adidas', 1), ('Puma', 1), ('New Balance', 1), ('Vans', 1);

INSERT INTO talla (nombre, estado) VALUES
('38', 1), ('39', 1), ('40', 1), ('41', 1), ('42', 1), ('43', 1);

INSERT INTO color (nombre, estado) VALUES
('Blanco', 1), ('Negro', 1), ('Rojo', 1), ('Azul Marino', 1), ('Gris', 1);

INSERT INTO distrito (nombre, estado) VALUES
('Los Olivos', 1), ('San Martín de Porres', 1), ('Comas', 1), ('Independencia', 1), ('Miraflores', 1);

INSERT INTO sexo (nombre, estado) VALUES
('Masculino', 1), ('Femenino', 1);

INSERT INTO tipodocumento (nombre, estado) VALUES
('DNI', 1), ('Carnet de Extranjería', 1), ('Pasaporte', 1);

INSERT INTO rol (nombre, estado) VALUES
('Administrador', 1), ('Vendedor', 1), ('Almacenero', 1);

-- Zapatillas
INSERT INTO zapatilla (nomzap, deszap, fecing, preven, precom, stock, estzap, codcat, codmar, codtal, codcol) VALUES
('Air Force 1 Low', 'Zapatilla urbana clásica de cuero sintético', '2026-11-01', 380.00, 260.00, 20, 1, 1, 1, 4, 1),
('Ultraboost Light', 'Zapatilla running con amortiguación ligera', '2026-11-05', 450.00, 310.00, 15, 1, 2, 2, 5, 2),
('Suede Classic XXI', 'Zapatilla casual de gamuza', '2026-11-10', 290.00, 195.00, 18, 1, 4, 3, 3, 3),
('574 Core', 'Zapatilla urbana retro cómoda para uso diario', '2026-11-12', 340.00, 230.00, 12, 1, 1, 4, 4, 5),
('Old Skool', 'Zapatilla skate clásica con banda lateral', '2026-11-15', 260.00, 175.00, 25, 1, 5, 5, 2, 2);

-- Clientes
INSERT INTO cliente (nombre, apellidopaterno, apellidomaterno, numerodocumento, fechanacimiento, nacionalidad, direccion, telefono, celular, correo, estado, coddis, codsex, codtipd) VALUES
('Carlos', 'Mendoza', 'Quispe', '71234567', '1998-05-14', 'Peruana', 'Av. Antúnez de Mayolo 1250', '015214587', '987654321', 'carlos.mendoza@gmail.com', 1, 1, 1, 1),
('Lucía', 'Torres', 'Vargas', '72345678', '2001-09-22', 'Peruana', 'Av. Carlos Izaguirre 840', '015321478', '976543210', 'lucia.torres@gmail.com', 1, 1, 2, 1),
('Diego', 'Salazar', 'Ríos', '73456789', '1995-03-10', 'Peruana', 'Jr. Las Palmeras 420', '015412369', '965432109', 'diego.salazar@gmail.com', 1, 2, 1, 1);

-- Empleados (claves sin encriptar)
INSERT INTO empleado (nombre, apellidopaterno, apellidomaterno, numerodocumento, fechanacimiento, nacionalidad, direccion, telefono, celular, correo, usuemp, claemp, estado, coddis, codsex, codtipd, codrol) VALUES
('José', 'Ramírez', 'Campos', '71000001', '2007-01-15', 'Peruana', 'Av. Universitaria 1500', '014200001', '930000001', 'admin@casazapatillas.pe', 'emp01', 'hash01', 1, 1, 1, 1, 1),
('Esteban', 'Ramírez', 'Campos', '71000002', '2007-01-15', 'Peruana', 'Av. Universitaria 1500', '014200002', '930000002', 'ventas@casazapatillas.pe', 'emp02', 'hash02', 1, 1, 1, 1, 2);

-- Proveedores
INSERT INTO proveedor (razonsocial, ruc, direccion, telefono, correo, contacto, estado, coddis) VALUES
('Importaciones Sport Lima S.A.C.', '20512345671', 'Av. Argentina 2150', '014567890', 'ventas@sportlima.pe', 'Marco Paredes', 1, 2),
('Distribuidora Calzado Norte E.I.R.L.', '20609876542', 'Av. Túpac Amaru 3410', '015678901', 'pedidos@calzadonorte.pe', 'Rosa Huamán', 1, 3);

-- Proceso 1: Ventas y Detalles
INSERT INTO venta (fecven, estven, codcli, codemp) VALUES
('2026-12-01 10:30:00', 1, 1, 1),
('2026-12-02 15:45:00', 1, 2, 2);

INSERT INTO detalleventa (preven, canven, nroven, codzap) VALUES
(380.00, 1, 1, 1),
(260.00, 2, 1, 5),
(450.00, 1, 2, 2);

-- Proceso 2: Compras y Detalles
INSERT INTO compra (feccom, estcom, codprov, codemp) VALUES
('2026-11-28 09:00:00', 1, 1, 1),
('2026-12-03 11:15:00', 1, 2, 1);

INSERT INTO detallecompra (precom, cancom, nrocom, codzap) VALUES
(260.00, 10, 1, 1),
(310.00, 8, 1, 2),
(195.00, 12, 2, 3);