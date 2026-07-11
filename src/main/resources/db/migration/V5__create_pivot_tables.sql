-- Simple many-to-many pivot tables
CREATE TABLE movie_genre (
    movie_id BIGINT NOT NULL,
    genre_id BIGINT NOT NULL,
    PRIMARY KEY (movie_id, genre_id),
    CONSTRAINT fk_mg_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mg_genre FOREIGN KEY (genre_id) REFERENCES genre(id)
);

CREATE TABLE movie_language (
    movie_id BIGINT NOT NULL,
    language_id BIGINT NOT NULL,
    PRIMARY KEY (movie_id, language_id),
    CONSTRAINT fk_ml_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_ml_language FOREIGN KEY (language_id) REFERENCES language(id)
);

CREATE TABLE movie_country (
    movie_id BIGINT NOT NULL,
    country_id BIGINT NOT NULL,
    PRIMARY KEY (movie_id, country_id),
    CONSTRAINT fk_mco_movie FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_mco_country FOREIGN KEY (country_id) REFERENCES country(id)
);
