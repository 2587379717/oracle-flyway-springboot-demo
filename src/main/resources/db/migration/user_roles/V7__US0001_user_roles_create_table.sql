CREATE TABLE user_roles
(
    id      NUMBER NOT NULL,
    user_id NUMBER NOT NULL,
    role_id NUMBER NOT NULL,
    CONSTRAINT pk_user_roles PRIMARY KEY (id),
    CONSTRAINT uq_user_roles UNIQUE (user_id, role_id)
);
