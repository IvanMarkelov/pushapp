INSERT INTO APP_USER (id, name) VALUES (1, 'John');
INSERT INTO APP_USER (id, name) VALUES (2, 'Mark');

INSERT INTO skill (id, name) VALUES (1, 'Push-ups');
INSERT INTO skill (id, name) VALUES (2, 'Dips');

INSERT INTO exercise (id, title, ex_type, skill_id, progression_type, sets_amount, requirement_type, minimal_value, required_value, difficulty_order, training_group, is_two_sides)
VALUES
(101, 'Wall Push-ups', 'PH', 1, 0, 3, 0, 8, 30, 1, 2, false),
(102, 'Knee Push-ups', 'PH', 1, 0, 3, 0, 8, 30, 2, 2, false),
(103, 'Standard Push-ups', 'PH', 1, 0, 3, 0, 8, 30, 3, 2, false),

(201, 'Assisted Hold', 'PH', 2, 0, 3, 1, 30, 60, 1, 2, false),
(202, 'Hold On Bars', 'PH', 2, 0, 3, 1, 30, 60, 2, 2, false),
(203, 'Assisted Dips', 'PH', 2, 0, 3, 0, 8, 16, 3, 2, false),
(204, 'Dips', 'PH', 2, 0, 3, 0, 8, 16, 4, 2, false);