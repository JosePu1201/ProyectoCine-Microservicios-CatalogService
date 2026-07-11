-- Movie and Poster tables
CREATE TABLE movie (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    original_title VARCHAR(255),
    synopsis TEXT,
    duration_minutes INT,
    release_date DATE,
    release_year INT,
    tagline VARCHAR(500),
    status_id BIGINT,
    classification_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_movie_status FOREIGN KEY (status_id) REFERENCES status(id),
    CONSTRAINT fk_movie_classification FOREIGN KEY (classification_id) REFERENCES classification(id)
);

CREATE TABLE poster (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT NOT NULL,
    image_url VARCHAR(1000) NOT NULL,
    CONSTRAINT fk_poster_movie FOREIGN KEY (movie_id) REFERENCES movie(id)
);
