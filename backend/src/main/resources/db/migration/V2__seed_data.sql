INSERT INTO permissions(code,name) VALUES
('TABLES_WRITE','Administrar mesas'),('MENU_WRITE','Administrar menú'),('INVENTORY_WRITE','Administrar inventario'),
('ORDERS_WRITE','Administrar pedidos'),('INVOICES_WRITE','Facturar'),('AUDIT_READ','Consultar auditoría'),('ADMIN','Administración general');
INSERT INTO roles(name) VALUES ('ROLE_ADMIN'),('ROLE_MANAGER'),('ROLE_WAITER');
INSERT INTO role_permissions(role_id,permission_id) SELECT r.id,p.id FROM roles r CROSS JOIN permissions p WHERE r.name='ROLE_ADMIN';
INSERT INTO role_permissions(role_id,permission_id) SELECT r.id,p.id FROM roles r JOIN permissions p ON p.code IN ('TABLES_WRITE','ORDERS_WRITE','INVOICES_WRITE') WHERE r.name='ROLE_WAITER';
-- BCrypt de Admin123!
INSERT INTO users(version,created_at,updated_at,deleted,full_name,email,password_hash,active)
VALUES (0,CURRENT_TIMESTAMP(6),CURRENT_TIMESTAMP(6),FALSE,'Administrador','admin@restaurant.local','$2a$10$7EqJtq98hPqEX7fNZaFWoO5vVZ9P6yYH6w6H3F1yBwvNJ7lW7dP7m',TRUE);
INSERT INTO user_roles(user_id,role_id) SELECT u.id,r.id FROM users u,roles r WHERE u.email='admin@restaurant.local' AND r.name='ROLE_ADMIN';
INSERT INTO inventory_items(version,created_at,updated_at,deleted,sku,name,unit,current_stock,minimum_stock,purchase_price,active) VALUES
(0,NOW(6),NOW(6),FALSE,'CARNE-001','Carne vacuna','kg',20,5,8500,TRUE),(0,NOW(6),NOW(6),FALSE,'PAN-001','Pan de hamburguesa','unidad',100,20,350,TRUE),(0,NOW(6),NOW(6),FALSE,'PAPA-001','Papa','kg',30,8,1200,TRUE);
INSERT INTO menu_items(version,created_at,updated_at,deleted,name,description,category,price,available) VALUES
(0,NOW(6),NOW(6),FALSE,'Hamburguesa de la casa','Carne, pan y papas','Principales',12500,TRUE);
INSERT INTO menu_item_ingredients(menu_item_id,inventory_item_id,quantity) SELECT m.id,i.id,CASE i.sku WHEN 'CARNE-001' THEN 0.2 WHEN 'PAN-001' THEN 1 ELSE 0.25 END FROM menu_items m JOIN inventory_items i ON i.sku IN ('CARNE-001','PAN-001','PAPA-001') WHERE m.name='Hamburguesa de la casa';
INSERT INTO restaurant_tables(version,created_at,updated_at,deleted,number,capacity,sector,status) VALUES
(0,NOW(6),NOW(6),FALSE,1,2,'Salón','AVAILABLE'),(0,NOW(6),NOW(6),FALSE,2,4,'Salón','AVAILABLE'),(0,NOW(6),NOW(6),FALSE,3,6,'Terraza','RESERVED'),(0,NOW(6),NOW(6),FALSE,4,4,'Terraza','OUT_OF_SERVICE');
