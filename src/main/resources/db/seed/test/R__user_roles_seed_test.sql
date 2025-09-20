DELETE
FROM user_roles
WHERE user_id IN (SELECT id
                  FROM users
                  WHERE username LIKE 'test_%');

INSERT INTO user_roles (id, user_id, role_id)
SELECT 201, 201, 2
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 201);

INSERT INTO user_roles (id, user_id, role_id)
SELECT 2001, 2001, 3
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 2001);

INSERT INTO user_roles (id, user_id, role_id)
SELECT 2002, 2002, 3
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 2002);
