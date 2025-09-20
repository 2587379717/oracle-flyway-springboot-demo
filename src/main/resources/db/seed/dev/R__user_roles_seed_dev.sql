DELETE
FROM user_roles
WHERE user_id IN (SELECT id
                  FROM users
                  WHERE username LIKE 'dev_%');

INSERT INTO user_roles (id, user_id, role_id)
SELECT 101, 101, 2
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 101);

INSERT INTO user_roles (id, user_id, role_id)
SELECT 1001, 1001, 3
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 1001);

INSERT INTO user_roles (id, user_id, role_id)
SELECT 1002, 1002, 3
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM user_roles WHERE id = 1002);
