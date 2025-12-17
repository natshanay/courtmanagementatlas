CREATE TYPE role_enum AS ENUM ('COURT_ADMINISTRATOR', 'JUDGE', 'ATTORNEY', 'CLERK_OF_COURT', 'MAGISTRATE_JUDGE', 'COURT_REPORTER', 'PRO_SE_LITIGANT', 'PUBLIC');

CREATE TABLE IF NOT EXISTS users (
                                     id BIGSERIAL PRIMARY KEY,
                                     username VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    name VARCHAR(255),
    role role_enum NOT NULL,
    bar_number VARCHAR(50),
    email VARCHAR(255),
    phone VARCHAR(20),
    court_id BIGINT REFERENCES courts(court_id),
    active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_users_court ON users(court_id);
CREATE INDEX idx_users_username ON users(username);