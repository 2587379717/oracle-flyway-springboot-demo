DELETE
FROM USERS
WHERE username LIKE 'test_%';

INSERT INTO users (id, username, password)
SELECT 201, 'test_admin1', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 201);

INSERT INTO users (id, username, password)
SELECT 2001, 'test_user1', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 2001);

INSERT INTO users (id, username, password)
SELECT 2002, 'test_user2', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 2002);
