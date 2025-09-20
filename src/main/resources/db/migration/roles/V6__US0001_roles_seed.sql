INSERT INTO roles (id, role_name, description)
SELECT 1, 'SUPER_ADMIN', 'Super administrator with the highest system privileges'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE id = 1);

INSERT INTO roles (id, role_name, description)
SELECT 2, 'ADMIN', 'System administrator with most management privileges'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE id = 2);

INSERT INTO roles (id, role_name, description)
SELECT 3, 'USER', 'Regular user with default privileges'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE id = 3);

INSERT INTO roles (id, role_name, description)
SELECT 4, 'GUEST', 'Guest account with limited privileges'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE id = 4);
