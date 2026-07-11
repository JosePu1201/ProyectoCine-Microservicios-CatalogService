-- Person and Company tables (depends on country)
CREATE TABLE person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    birth_date DATE,
    country_id BIGINT,
    CONSTRAINT fk_person_country FOREIGN KEY (country_id) REFERENCES country(id)
);

CREATE TABLE company (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
