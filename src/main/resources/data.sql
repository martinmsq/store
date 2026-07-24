-- =========================================================================
-- SCRIPT INITIALIZED DATA
-- =========================================================================

-- -------------------------------------------------------------------------
-- 0. RESET DATA FOR TEST/DEV DATABASE
-- -------------------------------------------------------------------------
TRUNCATE TABLE order_item CASCADE;
TRUNCATE TABLE orders CASCADE;
TRUNCATE TABLE product_category CASCADE;
TRUNCATE TABLE product CASCADE;
TRUNCATE TABLE category CASCADE;
TRUNCATE TABLE users CASCADE;

-- -------------------------------------------------------------------------
-- 1. INSERT CATEGORY
-- -------------------------------------------------------------------------
INSERT INTO category (category_id, name) VALUES
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'Figuras 3D'),
    ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22', 'Ilustraciones Gráficas');

-- -------------------------------------------------------------------------
-- 2. INSERT PRODUCTS
-- -------------------------------------------------------------------------

-- FIGURES 3D
INSERT INTO product (
    product_id, title, description, price, stock, enabled, thumbnail_url,
    width, height, depth, unit, created_at
) VALUES
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380101', 'Figura Cyberpunk Samurai 20cm',
          'Estatua impresa en resina de alta definición pintada a mano.',
          15500.00, 5, true, 'https://img.tienda.com/figura-samurai.jpg',
          12.5, 20.0, 10.0, 'CM', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380102', 'Busto Dragon Fan Art',
          'Busto coleccionable con lujo de detalle en escamas y cuernos.',
          12000.00, 3, true, 'https://img.tienda.com/busto-dragon.jpg',
          15.0, 18.0, 12.0, 'CM', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380103', 'Figura Mecha Robot Articulado',
          'Robot futurista articulado impreso en PLA Premium.',
          9800.00, 8, true, 'https://img.tienda.com/mecha-robot.jpg',
          10.0, 15.0, 8.0, 'CM', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380104', 'Soporte Joysticks / Celular Cráneo',
          'Soporte utilitario con diseño cadavérico para escritorios.',
          7500.00, 12, true, 'https://img.tienda.com/soporte-craneo.jpg',
          14.0, 16.0, 14.0, 'CM', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380105', 'Diorama Escena Fantasía Epica',
          'Diorama de colección edición limitada.',
          25000.00, 2, true, 'https://img.tienda.com/diorama-fantasia.jpg',
          25.0, 22.0, 20.0, 'CM', NOW()
      );

-- GRAPHIC ILLUSTRATIONS
INSERT INTO product (
    product_id, title, description, price, stock, enabled, thumbnail_url,
    file_url, file_size, format, created_at
) VALUES
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380201', 'Ilustración Digital - Neon City Dreams',
          'Arte conceptual en alta resolución 4K ideal para pósters.',
          3500.00, 999, true, 'https://img.tienda.com/thumb-neon-city.jpg',
          'https://downloads.tienda.com/files/neon-city-4k.png', 15420800, 'PNG', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380202', 'Pack 5 Wallpaper Sci-Fi Abstract',
          'Set de fondos de pantalla para monitores Ultrawide.',
          2500.00, 999, true, 'https://img.tienda.com/thumb-pack-wallpapers.jpg',
          'https://downloads.tienda.com/files/pack-scifi.zip', 45800000, 'ZIP', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380203', 'Retrato Vectorial Dark Fantasy',
          'Ilustración vectorial imprimible sin pérdida de calidad.',
          4200.00, 999, true, 'https://img.tienda.com/thumb-dark-portrait.jpg',
          'https://downloads.tienda.com/files/dark-portrait.svg', 5200000, 'SVG', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380204', 'Póster Imprimible - Astro Explorer',
          'Diseño de astronauta retro listo para impresión A2/A3.',
          3000.00, 999, true, 'https://img.tienda.com/thumb-astro.jpg',
          'https://downloads.tienda.com/files/astro-explorer.pdf', 28900000, 'PDF', NOW()
      ),
      (
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380205', 'Diseño Licencia Comercial - Character Sheet',
          'Hoja de personaje en capas PSD editable.',
          8000.00, 999, true, 'https://img.tienda.com/thumb-char-sheet.jpg',
          'https://downloads.tienda.com/files/character-sheet.psd', 112000000, 'PSD', NOW()
      );

-- -------------------------------------------------------------------------
-- 3. INSERT PRODUCT-CATEGORY RELATIONSHIPS
-- -------------------------------------------------------------------------
INSERT INTO product_category (product_id, category_id) VALUES
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380101', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380102', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380103', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380104', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380105', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11'),

    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380201', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380202', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380203', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380204', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22'),
    ('b1eebc99-9c0b-4ef8-bb6d-6bb9bd380205', 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22');

-- -------------------------------------------------------------------------
-- 4. INSERT USERS
-- -------------------------------------------------------------------------
INSERT INTO users (users_id, username, email, password, role, enabled) VALUES
    (
        'c1eebc99-9c0b-4ef8-bb6d-6bb9bd380001',
        'admin_user',
        'admin@mitienda.com',
        '$2a$10$e8T/S2v3q',
        'ADMIN',
        true
    );

-- -------------------------------------------------------------------------
-- 5. INSERT ORDERS
-- -------------------------------------------------------------------------
INSERT INTO orders (
    order_id, purchased_at, total, customer_name,
    customer_email, customer_phone, mp_payment_id, mp_payment_status
) VALUES
      (
          'd1eebc99-9c0b-4ef8-bb6d-6bb9bd380001', NOW() - INTERVAL '2 DAYS', 19000.00,
          'Lucas Gómez', 'lucas.gomez@email.com', '+541144332211',
          '1315894210', 'APPROVED'
      ),
      (
          'd1eebc99-9c0b-4ef8-bb6d-6bb9bd380002', NOW() - INTERVAL '1 HOUR', 3500.00,
          'María Rodríguez', 'maria.rod@email.com', '+542615558899',
          NULL, 'PENDING'
      );

-- -------------------------------------------------------------------------
-- 6. INSERT ORDER ITEMS
-- -------------------------------------------------------------------------
INSERT INTO order_item (
    order_item_id, order_id, product_id, quantity, purchase_at_price
) VALUES
      (
          'e1eebc99-9c0b-4ef8-bb6d-6bb9bd380001',
          'd1eebc99-9c0b-4ef8-bb6d-6bb9bd380001',
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380101',
          1, 15500.00
      ),
      (
          'e1eebc99-9c0b-4ef8-bb6d-6bb9bd380002',
          'd1eebc99-9c0b-4ef8-bb6d-6bb9bd380001',
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380201',
          1, 3500.00
      ),

      (
          'e1eebc99-9c0b-4ef8-bb6d-6bb9bd380003',
          'd1eebc99-9c0b-4ef8-bb6d-6bb9bd380002',
          'b1eebc99-9c0b-4ef8-bb6d-6bb9bd380201',
          1, 3500.00
      );
