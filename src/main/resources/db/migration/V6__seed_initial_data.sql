-- Seed data for major catalogs

-- Status
INSERT INTO status (name) VALUES ('Released'), ('Post Production'), ('In Production'), ('Rumored'), ('Canceled');

-- Classification
INSERT INTO classification (code, description) VALUES 
('G', 'General Audiences'),
('PG', 'Parental Guidance Suggested'),
('PG-13', 'Parents Strongly Cautioned'),
('R', 'Restricted'),
('NC-17', 'Adults Only');

-- Genre
INSERT INTO genre (name) VALUES 
('Action'), ('Adventure'), ('Animation'), ('Comedy'), ('Crime'), 
('Documentary'), ('Drama'), ('Family'), ('Fantasy'), ('History'), 
('Horror'), ('Music'), ('Mystery'), ('Romance'), ('Science Fiction'), 
('TV Movie'), ('Thriller'), ('War'), ('Western');

-- Role
INSERT INTO role (name) VALUES 
('Director'), ('Actor'), ('Producer'), ('Writer'), ('Cinematographer'), 
('Editor'), ('Composer'), ('Production Designer'), ('Costume Designer'), ('Executive Producer');

-- Company Role
INSERT INTO company_role (name) VALUES 
('Production Company'), ('Distributor'), ('Animation Studio'), ('Visual Effects'), ('Copyright Holder');

-- Language
INSERT INTO language (name) VALUES 
('English'), ('Spanish'), ('French'), ('German'), ('Italian'), 
('Japanese'), ('Korean'), ('Mandarin'), ('Portuguese'), ('Russian');

-- Country
INSERT INTO country (name) VALUES 
('United States of America'), ('United Kingdom'), ('Mexico'), ('Canada'), ('France'), 
('Germany'), ('Italy'), ('Spain'), ('Japan'), ('South Korea'), ('Australia'), ('India');

-- Relation Type
INSERT INTO relation_type (name) VALUES 
('Sequel'), ('Prequel'), ('Spinoff'), ('Remake'), ('Reboot'), ('Side Story');
