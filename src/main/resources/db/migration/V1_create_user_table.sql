CREATE TABLE rft.usrs (
       usrs_id SERIAL PRIMARY KEY,
       usrs_uuid VARCHAR(64) NOT NULL UNIQUE default gen_random_uuid(),
       usrs_mail VARCHAR(100) NOT NULL,
       usrs_password VARCHAR(255) NOT NULL,
       usrs_username VARCHAR(200) NOT NULL,
       usrs_role_id int NOT NULL,
       usrs_status int NOT NULL,
       created_by int NOT NULL,
       created_date TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
       updated_by int,
       updated_date TIMESTAMPTZ
);