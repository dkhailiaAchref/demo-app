-- Insert default admin user if not exists
INSERT INTO users (name, username, email, password)
SELECT 'Admin User', 'admin', 'admin@example.com', '{bcrypt}$2a$10$XptfskLsT1SL/bOzZL1puO2sTGU0mo5hK1X1oYUlfrqYtl6J7vCH6' -- password is 'admin'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

-- Assign admin role to the admin user
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'admin' AND r.name = 'ROLE_ADMIN'
AND NOT EXISTS (SELECT 1 FROM user_roles ur WHERE ur.user_id = u.id AND ur.role_id = r.id);

-- Also assign user role to admin for backward compatibility
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'admin' AND r.name = 'ROLE_USER'
AND NOT EXISTS (SELECT 1 FROM user_roles ur WHERE ur.user_id = u.id AND ur.role_id = r.id);
