CREATE TABLE books (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(200) NOT NULL,
                       author VARCHAR(120) NOT NULL,
                       published_year INTEGER,
                       isbn VARCHAR(13) UNIQUE
);