CREATE TABLE rft.roles (
                                role_id SERIAL PRIMARY KEY,
                                role_uuid VARCHAR(64) NOT NULL UNIQUE default gen_random_uuid(),
                                role_desc VARCHAR(100) NOT NULL,
                                role_status int NOT NULL,
                                created_by int NOT NULL,
                                created_date TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
                                updated_by int,
                                updated_date TIMESTAMPTZ
);