DELETE
FROM users
WHERE username LIKE 'dev_%';

INSERT INTO users (id, username, password)
SELECT 101, 'dev_admin1', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 101);

INSERT INTO users (id, username, password)
SELECT 1001, 'dev_user1', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 1001);

INSERT INTO users (id, username, password)
SELECT 1002, 'dev_user2', 'fixedhashedpwd'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 1002);
