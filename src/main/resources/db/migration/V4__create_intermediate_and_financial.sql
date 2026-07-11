-- Intermediate tables with additional attributes and movie_financial
CREATE TABLE movie_person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT,
    person_id BIGINT,
    role_id BIGINT,
    character_name VARCHAR(255),
    CONSTRAINT fk_mp_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mp_person FOREIGN KEY (person_id) REFERENCES person(id),
    CONSTRAINT fk_mp_role FOREIGN KEY (role_id) REFERENCES role(id)
);

CREATE TABLE movie_company (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT,
    company_id BIGINT,
    company_role_id BIGINT,
    CONSTRAINT fk_mc_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mc_company FOREIGN KEY (company_id) REFERENCES company(id),
    CONSTRAINT fk_mc_role FOREIGN KEY (company_role_id) REFERENCES company_role(id)
);

CREATE TABLE movie_relation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT,
    related_movie_id BIGINT,
    relation_type_id BIGINT,
    CONSTRAINT fk_mr_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mr_related FOREIGN KEY (related_movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mr_type FOREIGN KEY (relation_type_id) REFERENCES relation_type(id)
);

CREATE TABLE movie_financial (
    movie_id BIGINT PRIMARY KEY,
    budget DECIMAL(19, 2),
    revenue DECIMAL(19, 2),
    CONSTRAINT fk_mf_movie FOREIGN KEY (movie_id) REFERENCES movie(id)
);
