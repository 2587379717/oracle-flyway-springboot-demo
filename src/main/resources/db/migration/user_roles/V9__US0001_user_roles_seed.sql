INSERT INTO user_roles (id, user_id, role_id)
SELECT 1, '${SUPER_ADMIN_ID}', 1
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 1);

INSERT INTO user_roles (id, user_id, role_id)
SELECT 2, '${ADMIN_ID}', 2
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 2);
