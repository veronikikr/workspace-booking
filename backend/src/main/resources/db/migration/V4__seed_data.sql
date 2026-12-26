-- Δοκιμαστικά δεδομένα. Κωδικός για όλους τους χρήστες: Demo123! (αποθηκεύεται μόνο το BCrypt hash)

INSERT INTO organizations (name, vat_number, monthly_hours_quota) VALUES
                                                                      ('Acme AE',      '999999991', 40),
                                                                      ('Beta Studio',  '999999992', 20);

INSERT INTO users (email, password_hash, full_name, role, organization_id) VALUES
                                                                               ('admin@workspace.test',  '$2a$10$iHM26.7fUZxl6prS6L2/feQNf7J5nXiFRB7KIADDH5EF/vyZpnlPW', 'System Admin',  'ADMIN',   NULL),
                                                                               ('manager@acme.test',     '$2a$10$iHM26.7fUZxl6prS6L2/feQNf7J5nXiFRB7KIADDH5EF/vyZpnlPW', 'Acme Manager',  'MANAGER', (SELECT id FROM organizations WHERE vat_number = '999999991')),
                                                                               ('member@acme.test',      '$2a$10$iHM26.7fUZxl6prS6L2/feQNf7J5nXiFRB7KIADDH5EF/vyZpnlPW', 'Acme Member',   'MEMBER',  (SELECT id FROM organizations WHERE vat_number = '999999991')),
                                                                               ('member@beta.test',      '$2a$10$iHM26.7fUZxl6prS6L2/feQNf7J5nXiFRB7KIADDH5EF/vyZpnlPW', 'Beta Member',   'MEMBER',  (SELECT id FROM organizations WHERE vat_number = '999999992'));

INSERT INTO resources (name, type, capacity, hourly_rate) VALUES
                                                              ('Meeting Room A', 'MEETING_ROOM', 8,  25.00),
                                                              ('Meeting Room B', 'MEETING_ROOM', 4,  15.00),
                                                              ('Desk 1',         'DESK',         1,  5.00),
                                                              ('Desk 2',         'DESK',         1,  5.00);

-- Όλοι οι χώροι: Δευτέρα-Παρασκευή, 08:00-20:00
INSERT INTO resource_schedules (resource_id, day_of_week, open_time, close_time)
SELECT r.id, d.day_of_week, '08:00:00', '20:00:00'
FROM resources r
         CROSS JOIN (
    SELECT 'MONDAY' AS day_of_week
    UNION ALL SELECT 'TUESDAY'
    UNION ALL SELECT 'WEDNESDAY'
    UNION ALL SELECT 'THURSDAY'
    UNION ALL SELECT 'FRIDAY'
) d;
