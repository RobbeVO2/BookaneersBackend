-- Insert data into the text table
INSERT INTO text (id, title, content)
VALUES
    (gen_random_uuid(), 'Verhaal 1', 'Dit is de inhoud van verhaal 1.'),
    (gen_random_uuid(), 'Verhaal 2', 'Dit is de inhoud van verhaal 2.'),
    ('515c7aae-c915-4805-853e-48f919d0c3e2', 'Loes en haar paard', 'Loes gaat naar de stal. Loes rijdt graag op haar paard. Het paard van Loes heet Chica. Loes geeft Chica een wortel. Dit is een hele lange zin om de hint te kunnen testen bla bla bla bla bla bla bla bla bla.'),
    ('99e2210a-fcfa-477a-ba45-d3f4104ef11e', 'Bril', '
stan kijkt op.
juf noemt zijn naam.
stan, lees de zin op het bord, zegt ze. stan kijkt naar het bord.
hij leest de zin. het gaat niet vlot. juf helpt.
dan lukt het wel.
juf zet nog een zin op het bord.
stan, kom eens tot bij mij, zegt ze dan. stan gaat tot bij jut.
hij staat vlak bij het bord. lees je de zin?
jut vraagt het lief. stan leest.
het gaat heel vlot nu.
jij krijgt een brief, zegt jut.
een brief voor je mama en papa. ik denk dot je niet goed ziet.
je moet naar de arts). oh nee, denkt stan. dan moet ik een bril. dat wil ik niet.
ik vind een bril stom! erg stom!
juf maakt een brief op.
een brief voor mama en papa. ze steekt hem in de tas van stan.
geef die brief aan je mama, zegt juf. stan knikt.
ik doe het niet, denkt hij. ik hou die brief bij mij.
ik wil geen bril!
dag jongen, zegt ma.
ze neemt de tas van stan aan. hij trekt de tas uit haar hand. hij is bang dot ze de brief vindt. stan, wat doe je? vraagt ma.
ik neem mijn tas, zegt stan. ik maak eerst mijn taak. daar kijkt ma van op.
ma kijkt naar haar zoon. is er iets, stan?
stan schudt van nee, maar hij bloost.
ma ziet dot.
kom, geef die tas maar aan mij, zegt ze.
wat is dit? vraagt ma. ze toont de brief.
ik wil geen bril! roept stan. ma leest de brief.
nu snapt ze het.
dan belt ze naar een dokter. dat is in orde, zegt ze.
je mag morgen naar de dokter.
van de dokter moet stan een bril dragen. ik wil niet! roept de jongen.
je moet, zegt ma.
we gaan nu naar de winkel. in de winkel is stan stout. hij doet heel flauw .
hij zit op de grond. ma wordt het beu.
ze kiest dan zelf maar een bril. een groene.
stan vindt groen mooi.
ma zet de bril op de neus van stan. die past.
goed zo, zegt de man uit de winkel. kom er morgen maar om.
dan is de bril klaar.
stan heeft zijn bril.
morgen moet hij er mee naar school. ik steek mijn bril weg, denkt stan. als ma hem niet vindt,
dan kan ik zonder bril naar school. hij zoekt een goede plek.
in de koelkast !
waar is je bril? vraagt ma. ik weet het niet, zegt stan. ma zoekt.
op de kast, in de kast ... geen bril. maar ma trekt alle deuren open. ook die van de koelkast.
wat is dat? roept ma boos. je zet nu die bril op.
en je houdt hem op!
stan kijkt sip
en zet de koude bril op zijn neus.
dag stan!
dat is de stem van sien. zij komt bij stan in huis. nu krijg je het, denkt stan. nu lacht ze me uit.
maar sien lacht niet. stan, jij ziet er knap uit!
vind je? vraagt stan stil. ja hoor! roept sien.
ik vind een bril tot,
maar ik krijg er geen.
die bril staat jou heel goed. je lijkt wel een ster!
stan krijgt een blos.
stan ligt in bed met poes krol. stan draagt zijn bril nog.
weet je wat, krol? zegt stan. een bril is tof.
mama komt bij hem aan bed. stan slaapt, met zijn bril op! ook krol slaapt ...
met een bril op,
een oude bril van opa.');

-- Insert data into the game table
INSERT INTO game (id, code, text_id, type)
VALUES
    (gen_random_uuid(), 'CODE123', (SELECT id FROM text WHERE title = 'Verhaal 1' LIMIT 1), 1),
    (gen_random_uuid(), 'CODE456', (SELECT id FROM text WHERE title = 'Verhaal 2' LIMIT 1), 1),
    ('e1bd0ff9-6d42-498e-b0e8-233141a5aa4c', 'CODE789', (SELECT id FROM text WHERE title = 'Loes en haar paard' LIMIT 1), 1),
    ('41ca5994-20f8-437a-9ae6-8257f80da9c1', '4825-468C', (SELECT id FROM text WHERE title = 'Bril' LIMIT 1), 1);

-- Insert data into the team table
INSERT INTO team (id, player_count, score, role, game_id)
VALUES
    (gen_random_uuid(), 2, 10, 0, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 3, 10, 0, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1)),
    (gen_random_uuid(), 5, 0, 0, (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1)),
    (gen_random_uuid(), 1, 0, 1, (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1));


-- Insert data into the exercise table
INSERT INTO exercise (id, flower_stage, sentence, guessed_letters, game_id, word_guessed)
VALUES
    (gen_random_uuid(), 1, 'Dit is een zin.', 'ab', (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), false),
    ('a1b2c3d4-e5f6-7890-1234-567890abcdef', 7, 'Loes rijdt graag op haar _', 'tsedkhmipar', (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1), true),
    ('54752bb3-6152-4f9a-9a8d-5875368f84c5', 0, 'stan schudt van nee, maar hij _', '', (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1), false);

-- Insert data into the letter table
INSERT INTO letter (id, character, found, exercise_id, position)
VALUES
    (gen_random_uuid(), 'a', true, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 0),
    (gen_random_uuid(), 'b', false, (SELECT id FROM exercise WHERE sentence = 'Dit is een zin.' LIMIT 1), 1),
    (gen_random_uuid(), 'p', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 0),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 1),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 2),
    (gen_random_uuid(), 'r', false, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 3),
    (gen_random_uuid(), 'd', true, (SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 4),
    (gen_random_uuid(), 'b', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 0),
    (gen_random_uuid(), 'l', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 1),
    (gen_random_uuid(), 'o', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 2),
    (gen_random_uuid(), 'o', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 3),
    (gen_random_uuid(), 's', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 4),
    (gen_random_uuid(), 't', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 5);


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
    ((SELECT id FROM exercise WHERE sentence = 'Loes rijdt graag op haar _' LIMIT 1), 'ros'),
    ((SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 'gloeit'),
    ((SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 'kleurt');
