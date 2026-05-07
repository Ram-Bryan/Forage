-- ============================================
-- DATABASE
-- ============================================
DROP DATABASE IF EXISTS forage;
CREATE DATABASE forage CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE forage;

-- ============================================
-- REGION
-- ============================================
CREATE TABLE region (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(100) NOT NULL UNIQUE
);

-- ============================================
-- DISTRICT
-- ============================================
CREATE TABLE district (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(100) NOT NULL,
    id_region BIGINT NOT NULL,

    CONSTRAINT fk_district_region
        FOREIGN KEY (id_region)
        REFERENCES region(id)
        ON DELETE CASCADE
);

-- ============================================
-- COMMUNE
-- ============================================
CREATE TABLE commune (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(100) NOT NULL,
    id_district BIGINT NOT NULL,

    CONSTRAINT fk_commune_district
        FOREIGN KEY (id_district)
        REFERENCES district(id)
        ON DELETE CASCADE
);

-- ============================================
-- CLIENT
-- ============================================
CREATE TABLE client (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    adresse VARCHAR(255),
    telephone VARCHAR(50)
);

-- ============================================
-- STATUT
-- ============================================
CREATE TABLE statut (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(50) NOT NULL UNIQUE
);

-- ============================================
-- DEMANDE
-- ============================================
CREATE TABLE demande (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reference VARCHAR(100),

    id_client BIGINT NOT NULL,
    id_commune BIGINT NOT NULL,

    lieu VARCHAR(255), -- optionnel (description libre)

    CONSTRAINT fk_demande_client
        FOREIGN KEY (id_client)
        REFERENCES client(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_demande_commune
        FOREIGN KEY (id_commune)
        REFERENCES commune(id)
        ON DELETE CASCADE
);

-- ============================================
-- DEMANDE_STATUT
-- ============================================
CREATE TABLE demande_statut (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_demande BIGINT NOT NULL,
    id_statut BIGINT NOT NULL,
    date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_ds_demande
        FOREIGN KEY (id_demande)
        REFERENCES demande(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_ds_statut
        FOREIGN KEY (id_statut)
        REFERENCES statut(id)
        ON DELETE CASCADE
);

-- ============================================
-- INDEX
-- ============================================
CREATE INDEX idx_ds_demande ON demande_statut(id_demande);
CREATE INDEX idx_ds_statut ON demande_statut(id_statut);
CREATE INDEX idx_ds_date ON demande_statut(date);

-- ============================================
-- DONNÉES INITIALES (optionnel mais utile)
-- ============================================
INSERT INTO statut (label) VALUES 
('demande_creer'),
('devis_creer'),
('devis_accepte'),
('forage_commence'),
('forage_suspendu'),
('forage termine'); 

-- ============================================
-- REGIONS
-- ============================================
INSERT INTO region (label) VALUES
('Analamanga'),
('Vakinankaratra'),
('Itasy');

-- ============================================
-- DISTRICTS
-- ============================================
INSERT INTO district (label, id_region) VALUES
('Antananarivo Renivohitra', 1),
('Ambohidratrimo', 1),
('Antsirabe I', 2),
('Miarinarivo', 3);

-- ============================================
-- COMMUNES
-- ============================================
INSERT INTO commune (label, id_district) VALUES
('Antananarivo', 1),
('Analakely', 1),
('Ivato', 2),
('Ambohidratrimo', 2),
('Antsirabe', 3),
('Betafo', 3),
('Miarinarivo Ville', 4);

INSERT INTO client (nom, adresse, telephone) VALUES
('Rakoto Jean', 'Lot II A 45 Antananarivo', '0341234567'),
('Rabe Marie', 'Analakely Centre', '0329876543'),
('Andry Paul', 'Ivato Aéroport', '0331122334'),
('Rasoa Clara', 'Antsirabe Ville', '0345566778');