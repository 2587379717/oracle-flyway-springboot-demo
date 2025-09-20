CREATE TABLE users
(
    id       NUMBER PRIMARY KEY,
    username VARCHAR2(50)  NOT NULL,
    password VARCHAR2(255) NOT NULL,
    CONSTRAINT uq_users_username UNIQUE (username)
);
