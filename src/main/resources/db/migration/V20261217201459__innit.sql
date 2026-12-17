BEGIN TRANSACTION;

CREATE TYPE account_type AS ENUM ('CUSTOMER', 'PROFESSIONAL', 'ADMIN');

CREATE TABLE user_profiles (
    id BIGINT NOT NULL,
    email VARCHAR(255),
    keycloak_subject VARCHAR(255) NOT NULL UNIQUE,
    display_name VARCHAR(100),
    account_type account_type,
    CONSTRAINT PK_user_profiles PRIMARY KEY (id)
);

COMMIT;
