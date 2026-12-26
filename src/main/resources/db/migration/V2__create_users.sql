CREATE TABLE users (
                       id       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       email    VARCHAR(150) NOT NULL UNIQUE,
                       password VARCHAR(100) NOT NULL,
                       role     VARCHAR(20)  NOT NULL
);