CREATE TABLE weather_reports
(
    id            BIGINT PRIMARY KEY,
    region_id     BIGINT       NOT NULL,
    gust               BIGINT       NULL,
     dt               BIGINT       NULL,
     latitude            INTEGER NOT NULL,
     longitude       INTEGER NOT NULL,
    wind_speed    DECIMAL(10,6),
    visibility    INTEGER NOT NULL,
    degrees      DECIMAL(14,10) NOT NULL,
    time_zone   INTEGER NOT NULL,
    cod   INTEGER NOT NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (region_id) REFERENCES regions(id) ON DELETE CASCADE,
    INDEX idx_weather_reports_region_id (region_id),
    INDEX idx_weather_reports_created_at (created_at)
);