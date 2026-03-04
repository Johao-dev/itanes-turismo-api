-- 1. Insertar Categorías (Las insertamos primero por la FK en tourist_points)
INSERT IGNORE INTO categories (id, name, icon_url) VALUES
(1, 'Arqueológico', 'https://acortar.link/icon-arqueologico'),
(2, 'Natural', 'https://acortar.link/icon-natural'),
(3, 'Histórico', 'https://acortar.link/icon-historico');

-- 2. Insertar Usuarios
-- La contraseña es: 123456.
INSERT IGNORE INTO users (id, username, password) VALUES
(1, 'jhon-doe', '$2a$12$HoLnUCm/ZIWkiXJYX1QipuQmiL6otWC8dv6LcX8Fqe0zzXynVaxcC'),
(2, 'jane-doe', '$2a$12$HoLnUCm/ZIWkiXJYX1QipuQmiL6otWC8dv6LcX8Fqe0zzXynVaxcC');

-- 3. Insertar Puntos Turísticos
INSERT IGNORE INTO tourist_points (id, name, category_id, description, address, photo_url, latitude, longitude) VALUES
(1, 'Machu Picchu', 1, 
    'Antigua ciudadela inca ubicada en la cordillera de los Andes.', 
    'Región Cusco', 
    'https://acortar.link/machu-picchu', 
    -13.163141, -72.544963),

(2, 'Lago Titicaca', 2, 
    'El lago navegable más alto del mundo.', 
    'Región Puno', 
    'https://acortar.link/lago-titicaca-peru', 
    -15.765000, -69.530000),

(3, 'Líneas de Nazca', 1, 
    'Enormes geoglifos trazados en el desierto.', 
    'Nazca, Región Ica', 
    'https://acortar.link/lineas-de-nazca', 
    -14.739000, -75.130000),

(4, 'Cañón del Colca', 2, 
    'Uno de los cañones más profundos del mundo.', 
    'Región Arequipa', 
    'https://acortar.link/canon-del-colca', 
    -15.610000, -71.650000),

(5, 'Plaza Mayor de Lima', 3, 
    'Plaza principal de Lima, fundada en 1535.', 
    'Lima', 
    'https://acortar.link/plaza-mayor-de-lima-peru', 
    -12.046374, -77.042793);

-- 4. Insertar Favoritos
INSERT IGNORE INTO favorites (user_id, tourist_point_id) VALUES
-- Favoritos del Usuario 1
(1, 1), -- Machu Picchu
(1, 2), -- Lago Titicaca

-- Favoritos del Usuario 2
(2, 1), -- Machu Picchu
(2, 3), -- Líneas de Nazca
(2, 4); -- Cañón del Colca