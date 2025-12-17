CREATE TYPE case_type_enum AS ENUM ('CIVIL_CONTRACT', 'CIVIL_TORT_PERSONAL_INJURY', 'CIVIL_CIVIL_RIGHTS', 'CIVIL_LABOR', 'CIVIL_PROPERTY_RIGHTS', 'CRIMINAL_FELONY', 'CRIMINAL_MISDEMEANOR', 'FAMILY_DIVORCE', 'FAMILY_CUSTODY', 'PROBATE', 'BANKRUPTCY_CHAPTER_7', 'BANKRUPTCY_CHAPTER_11', 'BANKRUPTCY_CHAPTER_13', 'APPELLATE', 'HABEAS_CORPUS', 'SMALL_CLAIMS');

CREATE TYPE case_status_enum AS ENUM ('FILED', 'SERVED', 'ANSWER_FILED', 'DISCOVERY', 'MOTION_PENDING', 'PRE_TRIAL', 'TRIAL', 'POST_TRIAL', 'APPEALED', 'CLOSED', 'DISMISSED', 'SETTLED', 'JUDGMENT_ENTERED');

CREATE TABLE IF NOT EXISTS cases (
                                     case_id BIGSERIAL PRIMARY KEY,
                                     case_number VARCHAR(50) UNIQUE NOT NULL,
    case_type case_type_enum NOT NULL,
    case_status case_status_enum DEFAULT 'FILED',
    filing_date DATE NOT NULL,
    jurisdiction VARCHAR(100),
    court_id BIGINT REFERENCES courts(court_id),
    assigned_judge_id BIGINT REFERENCES users(id),
    plaintiff_attorney_id BIGINT REFERENCES users(id),
    defendant_attorney_id BIGINT REFERENCES users(id),
    case_title TEXT NOT NULL,
    nature_of_suit VARCHAR(255),
    cause_of_action TEXT,
    jury_demand BOOLEAN DEFAULT false,
    sealed BOOLEAN DEFAULT false,
    closed_date DATE,
    appeal_from VARCHAR(255),
    related_case_numbers TEXT[],
    metadata JSONB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_cases_case_number ON cases(case_number);
CREATE INDEX idx_cases_court ON cases(court_id);
CREATE INDEX idx_cases_judge ON cases(assigned_judge_id);
CREATE INDEX idx_cases_status ON cases(case_status);
CREATE INDEX idx_cases_type ON cases(case_type);
CREATE INDEX idx_cases_filing_date ON cases(filing_date DESC);
CREATE INDEX idx_cases_title_fts ON cases USING gin(to_tsvector('english', case_title));
CREATE INDEX idx_cases_active ON cases(case_status) WHERE case_status NOT IN ('CLOSED', 'DISMISSED', 'SETTLED');