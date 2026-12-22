-- Default Users (Admin & Resident)
-- Using INSERT IGNORE ensures that if they already exist, MySQL skips them on restart.

INSERT IGNORE INTO users (id, villa_no, full_name, email, password, phone, role)
VALUES (1, 'V-101', 'Bala Vignesh', 'balavignesh@gmail.com', 'bala123', '9876543210', 'ADMIN');

INSERT IGNORE INTO users (id, villa_no, full_name, email, password, phone, role)
VALUES (2, 'V-102', 'Surya', 'surya@gmail.com', 'surya123', '9876543211', 'MEMBER');

-- Predefined Default Gym Slots
-- Using INSERT IGNORE ensures that if slots already exist, MySQL skips them without throwing duplicate key errors on server restart.

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (1, 'Early Morning (06:00 - 07:00 AM)', '06:00:00', '07:00:00', 3);

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (2, 'Morning (07:00 - 08:00 AM)', '07:00:00', '08:00:00', 3);

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (3, 'Morning (08:00 - 09:00 AM)', '08:00:00', '09:00:00', 3);

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (4, 'Evening (05:00 - 06:00 PM)', '17:00:00', '18:00:00', 3);

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (5, 'Evening (06:00 - 07:00 PM)', '18:00:00', '19:00:00', 3);

INSERT IGNORE INTO gym_slots (id, slot_name, start_time, end_time, max_capacity)
VALUES (6, 'Night (07:00 - 08:00 PM)', '19:00:00', '20:00:00', 3);
