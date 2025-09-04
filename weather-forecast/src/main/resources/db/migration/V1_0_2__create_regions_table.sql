CREATE TABLE regions
(
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(255) NOT NULL UNIQUE,
    region_status VARCHAR(50)  NOT NULL,
    region_geo_id BIGINT  NOT NULL,
    latitude            INTEGER NOT NULL,
    longitude       INTEGER NOT NULL,
    country_code    VARCHAR(5)  NOT NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO regions (name, region_status, region_geo_id, latitude, longitude, country_code, created_at)
VALUES ('Nigeria',  'active', 2328926, 10, 8, 'NG', now()),
       ('Ghana', 'active', 2300660, 8, -2, 'GH', now()),
       ('Kenya', 'active', 192950, 1, 3, 'KE', now()),
       ('Rwanda', 'active', 49518, -2, 30, 'RW', now());
