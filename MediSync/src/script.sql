-- ============================================================
-- PHARMACY AGGREGATOR - PostgreSQL Script
-- Database: healthdb
-- 11 Tables | 3 Independent Login Tables | No Roles Table
-- ============================================================

-- Drop tables if exist (in reverse dependency order)
DROP TABLE IF EXISTS nurse_reviews CASCADE;
DROP TABLE IF EXISTS pharmacy_reviews CASCADE;
DROP TABLE IF EXISTS nurse_requests CASCADE;
DROP TABLE IF EXISTS nurse_services CASCADE;
DROP TABLE IF EXISTS medicines CASCADE;
DROP TABLE IF EXISTS medicine_categories CASCADE;
DROP TABLE IF EXISTS password_resets CASCADE;
DROP TABLE IF EXISTS user_addresses CASCADE;
DROP TABLE IF EXISTS nurses CASCADE;
DROP TABLE IF EXISTS pharmacies CASCADE;
DROP TABLE IF EXISTS users CASCADE;

-- ===== 1. USERS (Customers Only) =====
CREATE TABLE users (
    user_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(15),
    status VARCHAR(20) DEFAULT 'active' CHECK (status IN ('active','inactive','blocked')),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===== 2. USER ADDRESSES =====
CREATE TABLE user_addresses (
    address_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    address_line VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    pincode VARCHAR(10) NOT NULL,
    latitude NUMERIC(10,8),
    longitude NUMERIC(11,8),
    is_default BOOLEAN DEFAULT FALSE
);

-- ===== 3. PASSWORD RESETS =====
CREATE TABLE password_resets (
    reset_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    otp_code VARCHAR(10) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    is_used BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===== 4. PHARMACIES (Independent Login) =====
CREATE TABLE pharmacies (
    pharmacy_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    owner_name VARCHAR(150) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    pharmacy_name VARCHAR(150) NOT NULL,
    license_number VARCHAR(100) NOT NULL UNIQUE,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    pincode VARCHAR(10) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    latitude NUMERIC(10,8),
    longitude NUMERIC(11,8),
    approval_status VARCHAR(20) DEFAULT 'pending' CHECK (approval_status IN ('pending','approved','rejected')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===== 5. NURSES (Independent Login) =====
CREATE TABLE nurses (
    nurse_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(15),
    qualification VARCHAR(200) NOT NULL,
    license_number VARCHAR(100) NOT NULL UNIQUE,
    specialization VARCHAR(150),
    availability_status VARCHAR(20) DEFAULT 'offline' CHECK (availability_status IN ('online','offline')),
    approval_status VARCHAR(20) DEFAULT 'pending' CHECK (approval_status IN ('pending','approved','rejected')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===== 6. MEDICINE CATEGORIES =====
CREATE TABLE medicine_categories (
    category_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- ===== 7. MEDICINES =====
CREATE TABLE medicines (
    medicine_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pharmacy_id INT NOT NULL REFERENCES pharmacies(pharmacy_id) ON DELETE CASCADE,
    category_id INT NOT NULL REFERENCES medicine_categories(category_id),
    medicine_name VARCHAR(150) NOT NULL,
    manufacturer VARCHAR(150),
    price NUMERIC(10,2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    expiry_date DATE NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (pharmacy_id, medicine_name)
);

-- ===== 8. NURSE SERVICES (Fixed 3 services) =====
CREATE TABLE nurse_services (
    service_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    service_name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500),
    base_price NUMERIC(10,2) NOT NULL
);

-- ===== 9. NURSE REQUESTS =====
CREATE TABLE nurse_requests (
    request_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    patient_id INT NOT NULL REFERENCES users(user_id),
    nurse_id INT NOT NULL REFERENCES nurses(nurse_id),
    service_id INT NOT NULL REFERENCES nurse_services(service_id),
    address VARCHAR(255) NOT NULL,
    health_issue TEXT,
    request_date DATE NOT NULL,
    preferred_time VARCHAR(50),
    request_status VARCHAR(20) DEFAULT 'pending' CHECK (request_status IN ('pending','accepted','in_progress','completed','cancelled')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===== 10. PHARMACY REVIEWS =====
CREATE TABLE pharmacy_reviews (
    review_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id),
    pharmacy_id INT NOT NULL REFERENCES pharmacies(pharmacy_id),
    rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    review_text TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (user_id, pharmacy_id)
);

-- ===== 11. NURSE REVIEWS =====
CREATE TABLE nurse_reviews (
    review_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id),
    nurse_id INT NOT NULL REFERENCES nurses(nurse_id),
    request_id INT NOT NULL REFERENCES nurse_requests(request_id),
    rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    review_text TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (user_id, nurse_id, request_id)
);

-- ===== SEED DATA =====

-- Nurse Services (fixed 3)
INSERT INTO nurse_services (service_name, description, base_price) VALUES
('Home Injection', 'Injection administration at patient home', 200.00),
('Wound Dressing', 'Professional wound cleaning and dressing', 300.00),
('Vital Monitoring', 'Blood pressure, sugar, and vital signs check', 150.00);

-- Medicine Categories
INSERT INTO medicine_categories (category_name, description) VALUES
('Tablets', 'Oral solid dosage medicines'),
('Syrups', 'Liquid oral medicines'),
('Injections', 'Injectable medicines'),
('Capsules', 'Oral capsule medicines'),
('Ointments', 'Topical application medicines'),
('Medical Equipment', 'Medical devices and equipment');

-- Sample Customer
INSERT INTO users (username, email, password_hash, phone) VALUES
('debjit', 'debjit@mail.com', 'hashed123', '9876543210');

-- Sample Pharmacy
INSERT INTO pharmacies (owner_name, email, password_hash, pharmacy_name, license_number, address, city, state, pincode, phone, latitude, longitude, approval_status) VALUES
('Rajesh Kumar', 'rajesh@mail.com', 'pharmhash123', 'HealthPlus Pharmacy', 'LIC-001', '45 MG Road', 'Kolkata', 'West Bengal', '700001', '9876543210', 22.57260000, 88.36390000, 'approved'),
('Amit Patel', 'amit@mail.com', 'pharmhash456', 'MedCare Pharmacy', 'LIC-002', '12 Park Street', 'Kolkata', 'West Bengal', '700016', '9123456789', 22.55500000, 88.35200000, 'approved');

-- Sample Nurse
INSERT INTO nurses (full_name, email, password_hash, phone, qualification, license_number, specialization, availability_status, approval_status) VALUES
('Priya Sharma', 'priya@mail.com', 'nursehash123', '9123456780', 'B.Sc Nursing', 'NUR-001', 'Home Care', 'online', 'approved');

-- Sample Medicines for Pharmacy 1 (HealthPlus)
INSERT INTO medicines (pharmacy_id, category_id, medicine_name, manufacturer, price, stock_quantity, expiry_date, description) VALUES
(1, 1, 'Paracetamol 500mg', 'Cipla', 25.50, 100, '2027-12-31', 'Fever and pain relief'),
(1, 1, 'Amoxicillin 250mg', 'Sun Pharma', 45.00, 50, '2027-06-30', 'Antibiotic'),
(1, 4, 'Pantoprazole 40mg', 'Dr Reddys', 80.00, 30, '2028-03-15', 'Acidity relief');

-- Sample Medicines for Pharmacy 2 (MedCare)
INSERT INTO medicines (pharmacy_id, category_id, medicine_name, manufacturer, price, stock_quantity, expiry_date, description) VALUES
(2, 1, 'Paracetamol 500mg', 'Mankind', 22.00, 200, '2027-12-31', 'Fever and pain relief'),
(2, 1, 'Amoxicillin 250mg', 'Cipla', 50.00, 80, '2027-08-30', 'Antibiotic');

-- Sample User Address
INSERT INTO user_addresses (user_id, address_line, city, state, pincode, latitude, longitude, is_default) VALUES
(1, '123 Main Street', 'Kolkata', 'West Bengal', '700001', 22.57260000, 88.36390000, TRUE);
