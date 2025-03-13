-- Insert data into the text table
INSERT INTO text (id, title, content)
VALUES
    (gen_random_uuid(), 'Verhaal 1', 'Dit is de inhoud van verhaal 1.'),
    (gen_random_uuid(), 'Verhaal 2', 'Dit is de inhoud van verhaal 2.'),
    ('515c7aae-c915-4805-853e-48f919d0c3e2', 'Loes en haar paard', 'Loes gaat naar de stal. Loes rijdt graag op haar paard. Het paard van Loes heet Chica. Loes geeft Chica een wortel. Dit is een hele lange zin om de hint te kunnen testen bla bla bla bla bla bla bla bla bla.');

-- Insert data into the game table
INSERT INTO game (id, code, text_id, type)
VALUES
    (gen_random_uuid(), 'CODE123', (SELECT id FROM text WHERE title = 'Verhaal 1' LIMIT 1), 1),
    (gen_random_uuid(), 'CODE456', (SELECT id FROM text WHERE title = 'Verhaal 2' LIMIT 1), 1),
    ('e1bd0ff9-6d42-498e-b0e8-233141a5aa4c', 'CODE789', (SELECT id FROM text WHERE title = 'Loes en haar paard' LIMIT 1), 1);

-- Insert data into the team table
INSERT INTO team (id, player_count, score, role, game_id)
VALUES
    (gen_random_uuid(), 2, 10, 0, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 3, 10, 0, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1));

-- Insert data into the exercise table
INSERT INTO exercise (id, flower_stage, sentence, guessed_letters, game_id, word_guessed)
VALUES
    (gen_random_uuid(), 1, 'Dit is een zin.', 'ab', (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), false),
    ('a1b2c3d4-e5f6-7890-1234-567890abcdef', 7, 'Loes rijdt graag op haar _', 'tsedkhmipar', (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1), true);

-- Insert data into the letter table
INSERT INTO letter (id, character, found, exercise_id, position)
VALUES
    (gen_random_uuid(), 'a', true, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 0),
    (gen_random_uuid(), 'b', false, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 1),
    (gen_random_uuid(), 'p', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 0),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 1),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 2),
    (gen_random_uuid(), 'r', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 3),
    (gen_random_uuid(), 'd', true, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 4);

-- Insert data into the user table
INSERT INTO account (id, name, password, role)
VALUES
    (gen_random_uuid(), 'Robbe van Osselaer', 'Robbe123', 1),
    (gen_random_uuid(), 'Milan Marschang', 'Milan123', 1),
    (gen_random_uuid(), 'Gert Janssens', 'Gert123', 0);

-- Insert data into the exercise_synonyms table
INSERT INTO exercise_synonyms (exercise_id, synonyms)
VALUES
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 'synoniem1'),
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 'synoniem2'),
    ((SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 'knol'),
    ((SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 'ros');