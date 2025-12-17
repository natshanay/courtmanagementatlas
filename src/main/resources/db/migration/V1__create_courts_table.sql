CREATE TYPE court_type_enum AS ENUM ('FEDERAL_DISTRICT', 'FEDERAL_CIRCUIT', 'FEDERAL_SUPREME', 'STATE_SUPREME', 'STATE_APPELLATE', 'STATE_TRIAL', 'MUNICIPAL', 'SPECIALTY');

CREATE TABLE IF NOT EXISTS courts (
                                      court_id BIGSERIAL PRIMARY KEY,
                                      court_name VARCHAR(255) NOT NULL,
    court_type court_type_enum NOT NULL,
    jurisdiction VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    city VARCHAR(100),
    state VARCHAR(2),
    zip_code VARCHAR(10),
    phone VARCHAR(20),
    active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_courts_state ON courts(state);
CREATE INDEX idx_courts_type ON courts(court_type);
CREATE INDEX idx_courts_jurisdiction ON courts(jurisdiction);

-- Insert sample data
INSERT INTO courts (court_name, court_type, jurisdiction, city, state, zip_code) VALUES
                                                                                     ('United States District Court for the Southern District of New York', 'FEDERAL_DISTRICT', 'S.D.N.Y.', 'New York', 'NY', '10007'),
                                                                                     ('United States District Court for the Central District of California', 'FEDERAL_DISTRICT', 'C.D. Cal.', 'Los Angeles', 'CA', '90012'),
                                                                                     ('United States District Court for the District of Columbia', 'FEDERAL_DISTRICT', 'D.D.C.', 'Washington', 'DC', '20001');