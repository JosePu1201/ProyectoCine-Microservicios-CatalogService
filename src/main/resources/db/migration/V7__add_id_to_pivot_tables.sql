-- movie_genre
ALTER TABLE movie_genre
DROP FOREIGN KEY fk_mg_movie,
DROP FOREIGN KEY fk_mg_genre,
ADD COLUMN id BIGINT NOT NULL AUTO_INCREMENT FIRST,
DROP PRIMARY KEY,
ADD PRIMARY KEY (id),
ADD CONSTRAINT uq_movie_genre UNIQUE (movie_id, genre_id);

ALTER TABLE movie_genre
ADD CONSTRAINT fk_mg_movie
FOREIGN KEY (movie_id) REFERENCES movie(id);

ALTER TABLE movie_genre
ADD CONSTRAINT fk_mg_genre
FOREIGN KEY (genre_id) REFERENCES genre(id);


-- movie_language
ALTER TABLE movie_language
DROP FOREIGN KEY fk_ml_movie,
DROP FOREIGN KEY fk_ml_language,
ADD COLUMN id BIGINT NOT NULL AUTO_INCREMENT FIRST,
DROP PRIMARY KEY,
ADD PRIMARY KEY (id),
ADD CONSTRAINT uq_movie_language UNIQUE (movie_id, language_id);

ALTER TABLE movie_language
ADD CONSTRAINT fk_ml_movie
FOREIGN KEY (movie_id) REFERENCES movie(id);

ALTER TABLE movie_language
ADD CONSTRAINT fk_ml_language
FOREIGN KEY (language_id) REFERENCES language(id);