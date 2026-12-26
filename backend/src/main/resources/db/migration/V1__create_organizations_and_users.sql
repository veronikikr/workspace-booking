CREATE TABLE organizations (
                               id                  BIGINT       NOT NULL AUTO_INCREMENT,
                               name                VARCHAR(255) NOT NULL,
                               vat_number          VARCHAR(20)  NOT NULL,
                               monthly_hours_quota INT          NOT NULL,
                               active              BOOLEAN      NOT NULL DEFAULT TRUE,

                               CONSTRAINT pk_organizations PRIMARY KEY (id),
                               CONSTRAINT uk_organizations_vat_number UNIQUE (vat_number),
                               CONSTRAINT ck_organizations_quota CHECK (monthly_hours_quota >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE users (
                       id              BIGINT       NOT NULL AUTO_INCREMENT,
                       email           VARCHAR(255) NOT NULL,
                       password_hash   VARCHAR(255) NOT NULL,
                       full_name       VARCHAR(255) NOT NULL,
                       role            VARCHAR(20)  NOT NULL,
                       active          BOOLEAN      NOT NULL DEFAULT TRUE,
                       organization_id BIGINT       NULL,      -- NULL για τον ADMIN

                       CONSTRAINT pk_users PRIMARY KEY (id),
                       CONSTRAINT uk_users_email UNIQUE (email),
                       CONSTRAINT ck_users_role CHECK (role IN ('MEMBER', 'MANAGER', 'ADMIN')),
                       CONSTRAINT fk_users_organization
                           FOREIGN KEY (organization_id) REFERENCES organizations (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
