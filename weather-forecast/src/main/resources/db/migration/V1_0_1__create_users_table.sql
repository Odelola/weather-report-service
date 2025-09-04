CREATE TABLE IF NOT EXISTS users
(
    id                  BINARY(16)   NOT NULL PRIMARY KEY,
    user_name          VARCHAR(100) NOT NULL,
    email               VARCHAR(255) NOT NULL UNIQUE,
    email_hash               VARCHAR(255) NOT NULL UNIQUE,
    password            VARCHAR(255) NOT NULL,
    role                VARCHAR(25) NOT NULL,
    user_status         VARCHAR(20) NOT NULL,
    webhook_url        VARCHAR(255) NULL,
    api_key                 VARCHAR(255) NOT NULL,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


CREATE UNIQUE INDEX idx_users_username ON users (user_name);
CREATE UNIQUE INDEX idx_users_email ON users (email);