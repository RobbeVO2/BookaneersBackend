-- Insert data into the team table
INSERT INTO team (id, player_count, score)
VALUES
    (gen_random_uuid(), 2, 10),
    (gen_random_uuid(), 1, 20);

-- Insert data into the text table
INSERT INTO text (id, title, content)
VALUES
    (gen_random_uuid(), 'Verhaal 1', 'Dit is de inhoud van verhaal 1.'),
    (gen_random_uuid(), 'Verhaal 2', 'Dit is de inhoud van verhaal 2.');

-- Insert data into the game table
INSERT INTO game (id, code)
VALUES
    (gen_random_uuid(), 'CODE123');

-- Insert data into the game_teams table
INSERT INTO game_teams (game_id, teams_id)
SELECT id, id FROM team WHERE player_count = 2 AND id = (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)
UNION ALL
SELECT id, id FROM team WHERE player_count = 1 AND id = (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1);

-- Insert data into the letter table
INSERT INTO letter (id, character, found, exercise_id)
VALUES
    (gen_random_uuid(), 'a', true, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1)),
    (gen_random_uuid(), 'b', false, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1));

-- Insert data into the exercise table
INSERT INTO exercise (id, flower_stage, sentence, guessed_letters, game_id)
VALUES
    (gen_random_uuid(), 1, 'Dit is een zin.', '{"a", "b"}', (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1));

-- Insert data into the exercise_synonyms table
INSERT INTO exercise_synonyms (exercise_id, synonyms)
VALUES
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 'synoniem1'),
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 'synoniem2');

-- Insert data into the exercise_letter table
INSERT INTO exercise_letter (exercise_id, letter_id)
VALUES
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), (SELECT id FROM letter WHERE character = 'a' LIMIT 1)),
    ((SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), (SELECT id FROM letter WHERE character = 'b' LIMIT 1));

-- Insert data into the game_exercises table
INSERT INTO game_exercises (game_id, exercises_id)
VALUES
    ((SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1));

-- Insert data into the game_texts table
INSERT INTO game_texts (game_id, texts_id)
VALUES
    ((SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), (SELECT id FROM text WHERE title = 'Verhaal 1' LIMIT 1)),
    ((SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), (SELECT id FROM text WHERE title = 'Verhaal 2' LIMIT 1));