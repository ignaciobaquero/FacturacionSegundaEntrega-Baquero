
INSERT INTO clientes (id, nombre, apellido, email) VALUES (1, 'Ignacio', 'Baquero', 'ignacio@chitercaps.com');
INSERT INTO clientes (id, nombre, apellido, email) VALUES (2, 'Sofía', 'Gómez', 'sofia@gmail.com');


INSERT INTO productos (id, nombre, precio) VALUES (1, 'Gorra New Era NY Black', 35000);
INSERT INTO productos (id, nombre, precio) VALUES (2, 'Gorra New Era LA Blue', 36000);


INSERT INTO facturas (id, cliente_id, fecha) VALUES (1, 1, NOW());
INSERT INTO facturas (id, cliente_id, fecha) VALUES (2, 2, NOW());


INSERT INTO detalle_factura (id, factura_id, producto_id, cantidad, subtotal) VALUES (1, 1, 1, 1, 35000);
INSERT INTO detalle_factura (id, factura_id, producto_id, cantidad, subtotal) VALUES (2, 2, 2, 2, 72000);