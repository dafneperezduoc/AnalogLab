USE analoglab;

-- =============================================
-- 1. CLIENTES
-- =============================================

INSERT INTO cliente
(id_cliente, nombre, telefono, correo)
VALUES
    (1, 'Tulio Triviño', '912345678', 'tulio@analoglab.cl'),
    (2, 'Juan Carlos Bodoque', '923456789', 'bodoque@analoglab.cl'),
    (3, 'Patana', '934567890', 'patana@analoglab.cl'),
    (4, 'Juanín Juan Harry', '945678901', 'juanin@analoglab.cl'),
    (5, 'Mario Hugo', '956789012', 'mariohugo@analoglab.cl')
    ON DUPLICATE KEY UPDATE
                         nombre = VALUES(nombre),
                         telefono = VALUES(telefono),
                         correo = VALUES(correo);

-- =============================================
-- 2. MATERIAL FOTOGRÁFICO
-- =============================================
-- Materiales 1 al 4: asociados a pedidos.
-- Materiales 5 al 7: inventario disponible para nuevos pedidos.

INSERT INTO material_fotografico
(id_material, marca, formato, sensibilidad_iso,
 numero_exposiciones, estado, tipo_material)
VALUES
    (1, 'Kodak Portra 400', 'MM35', 400, 36,
     'En proceso', 'PeliculaColor'),

    (2, 'Fujifilm 200', 'MM35', 200, 36,
     'En proceso', 'PeliculaColor'),

    (3, 'Ilford HP5 Plus', 'MM120', 400, 12,
     'En proceso', 'PeliculaBlancoNegro'),

    (4, 'Kodak Tri-X 400', 'MM35', 400, 36,
     'Procesado', 'PeliculaBlancoNegro'),

    (5, 'Kodak ColorPlus 200', 'MM35', 200, 36,
     'Disponible', 'PeliculaColor'),

    (6, 'Ilford Delta 400', 'MM35', 400, 36,
     'Disponible', 'PeliculaBlancoNegro'),

    (7, 'Kodak Gold 200', 'MM35', 200, 36,
     'Disponible', 'PeliculaColor')

    ON DUPLICATE KEY UPDATE
                         marca = VALUES(marca),
                         formato = VALUES(formato),
                         sensibilidad_iso = VALUES(sensibilidad_iso),
                         numero_exposiciones = VALUES(numero_exposiciones),
                         estado = VALUES(estado),
                         tipo_material = VALUES(tipo_material);


-- =============================================
-- 3. PELÍCULAS A COLOR
-- =============================================

INSERT INTO pelicula_color
(id_material, proceso_color, perfil_color)
VALUES
    (1, 'C-41', 'Natural'),
    (2, 'C-41', 'Cálido'),
    (5, 'C-41', 'Natural'),
    (7, 'C-41', 'Cálido')

    ON DUPLICATE KEY UPDATE
                         proceso_color = VALUES(proceso_color),
                         perfil_color = VALUES(perfil_color);


-- =============================================
-- 4. PELÍCULAS BLANCO Y NEGRO
-- =============================================

INSERT INTO pelicula_blanco_negro
(id_material, tipo_emulsion, revelador_recomendado)
VALUES
    (3, 'Pancromática', 'Ilford ID-11'),
    (4, 'Pancromática', 'Kodak D-76'),
    (6, 'Pancromática', 'Ilford ID-11')

    ON DUPLICATE KEY UPDATE
                         tipo_emulsion = VALUES(tipo_emulsion),
                         revelador_recomendado = VALUES(revelador_recomendado);


-- =============================================
-- 5. SERVICIOS FOTOGRÁFICOS
-- =============================================

INSERT INTO servicio_fotografico
(id_servicio, nombre, descripcion, precio)
VALUES
    (1, 'Revelado C-41',
     'Revelado de película a color', 8000.00),

    (2, 'Revelado B/N',
     'Revelado de película blanco y negro', 9000.00),

    (3, 'Digitalización',
     'Digitalización de negativos', 5000.00)

    ON DUPLICATE KEY UPDATE
                         nombre = VALUES(nombre),
                         descripcion = VALUES(descripcion),
                         precio = VALUES(precio);


-- =============================================
-- 6. PEDIDOS
-- =============================================
-- RECIBIDO y EN_PROCESO: material En proceso.
-- LISTO: material Procesado.

INSERT INTO pedido
(id_pedido, fecha_recepcion, fecha_entrega, estado,
 observaciones, id_cliente, id_material)
VALUES
    (1, '2026-12-15', NULL, 'RECIBIDO',
     'Pedido de Tulio Triviño', 1, 1),

    (2, '2026-12-15', NULL, 'EN_PROCESO',
     'Pedido de Juan Carlos Bodoque', 2, 2),

    (3, '2026-12-16', NULL, 'RECIBIDO',
     'Pedido de Patana', 3, 3),

    (4, '2026-12-16', NULL, 'LISTO',
     'Pedido de Juanín Juan Harry', 4, 4)

    ON DUPLICATE KEY UPDATE
                         fecha_recepcion = VALUES(fecha_recepcion),
                         fecha_entrega = VALUES(fecha_entrega),
                         estado = VALUES(estado),
                         observaciones = VALUES(observaciones),
                         id_cliente = VALUES(id_cliente),
                         id_material = VALUES(id_material);


-- =============================================
-- 7. DETALLES DE PEDIDOS
-- =============================================

INSERT INTO detalle_pedido
(id_detalle, cantidad, subtotal, id_pedido, id_servicio)
VALUES
    (1, 1, 8000.00, 1, 1),
    (2, 1, 5000.00, 1, 3),
    (3, 1, 8000.00, 2, 1),
    (4, 1, 9000.00, 3, 2),
    (5, 1, 9000.00, 4, 2),
    (6, 1, 5000.00, 4, 3)

    ON DUPLICATE KEY UPDATE
                         cantidad = VALUES(cantidad),
                         subtotal = VALUES(subtotal),
                         id_pedido = VALUES(id_pedido),
                         id_servicio = VALUES(id_servicio);


-- =============================================
-- FIN DEL SEED
-- =============================================
