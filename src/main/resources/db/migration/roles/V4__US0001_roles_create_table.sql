CREATE TABLE roles
(
    id          NUMBER PRIMARY KEY,
    role_name   VARCHAR2(50) NOT NULL,
    description VARCHAR2(255),
    CONSTRAINT uq_roles_role_name UNIQUE (role_name)
);
