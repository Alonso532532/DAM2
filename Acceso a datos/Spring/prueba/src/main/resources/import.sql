-- =====================================================================
-- DATOS DEMO - Parque de atracciones
-- Colocar en src/main/resources/import.sql
-- Requiere spring.jpa.hibernate.ddl-auto=create o create-drop
-- Los ids se autogeneran (IDENTITY) y salen 1..N en el orden de inserción.
-- Hibernate lee una sentencia por línea: no partir los INSERT en varias líneas.
-- =====================================================================

-- TRABAJADORES (ids 1-6)
INSERT INTO trabajador (nombre, dni, edad) VALUES ('Laura Gómez', '11111111A', '34'), ('Carlos Ruiz', '22222222B', '41'), ('Marta Sanz', '33333333C', '28'), ('Pablo Navarro', '44444444D', '37'), ('Elena Torres', '55555555E', '45'), ('Javier Lozano', '66666666F', '23');

-- ATRACCIONES (ids 1-8) con su encargado (trabajador_acargo_id; la Torre de Caída Libre no tiene)
INSERT INTO atraccion (nombre, intensidad, precio, trabajadoracargo_id) VALUES ('Montaña Rusa Dragón', 9, 12.50, 1), ('Noria Gigante', 3, 6.00, 2), ('Casa del Terror', 7, 8.50, 3), ('Coches de Choque', 5, 5.00, 2), ('Río Salvaje', 6, 9.00, 4), ('Carrusel Clásico', 1, 3.50, 5), ('Torre de Caída Libre', 10, 14.00, NULL), ('Tren Minero', 4, 7.50, 1);

-- CLIENTES (ids 1-8; Raúl Vidal no ha visitado nada)
INSERT INTO cliente (nombre, dni, edad) VALUES ('Ana Martínez', '70000001G', '25'), ('Luis Fernández', '70000002H', '31'), ('Sofía López', '70000003J', '19'), ('Diego Pérez', '70000004K', '42'), ('Lucía Moreno', '70000005L', '16'), ('Andrés Castillo', '70000006M', '27'), ('Paula Ortega', '70000007N', '35'), ('Raúl Vidal', '70000008P', '52');

-- TRABAJADORES QUE TRABAJAN EN CADA ATRACCIÓN (id_trabajador, id_atraccion)
-- Javier Lozano (6) no está asignado a ninguna
INSERT INTO trabajadores_atracciones (id_trabajador, id_atraccion) VALUES (1, 1), (1, 8), (2, 2), (2, 4), (3, 3), (3, 1), (4, 5), (4, 2), (5, 6), (5, 3), (2, 7), (4, 7);

-- VISITAS DE CLIENTES (atraccion_id, cliente_id)
INSERT INTO clientes_atracciones (atraccion_id, cliente_id) VALUES (1, 1), (1, 2), (1, 3), (1, 6), (2, 1), (2, 4), (2, 5), (2, 7), (3, 2), (3, 3), (3, 6), (4, 4), (4, 5), (4, 7), (5, 1), (5, 6), (5, 7), (6, 4), (6, 5), (7, 2), (7, 6), (8, 3), (8, 7);
