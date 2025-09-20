COMMENT ON TABLE user_roles IS 'Mapping table between users and roles';
COMMENT ON COLUMN user_roles.id IS 'Primary key';
COMMENT ON COLUMN user_roles.user_id IS 'References users.id (logical foreign key)';
COMMENT ON COLUMN user_roles.role_id IS 'References roles.id (logical foreign key)';
