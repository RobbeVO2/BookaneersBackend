-- Insert data into the text table
INSERT INTO text (id, title, created_at, content)
VALUES
    (gen_random_uuid(), 'Verhaal 1', now(), 'Dit is de inhoud van verhaal 1.'),
    (gen_random_uuid(), 'Verhaal 2', now() + INTERVAL '1 seconds', 'Dit is de inhoud van verhaal 2.'),
    ('515c7aae-c915-4805-853e-48f919d0c3e2', 'Loes en haar paard', now() + INTERVAL '2 seconds', 'Loes gaat naar de stal. Loes rijdt graag op haar paard. Het paard van Loes heet Chica. Loes geeft Chica een wortel. Dit is een hele lange zin om de hint te kunnen testen bla bla bla bla bla bla bla bla bla.'),
    ('99e2210a-fcfa-477a-ba45-d3f4104ef11e', 'Bril', now() + INTERVAL '3 seconds', 'ik wil geen bril! dag jongen, zegt ma. ze neemt de tas van stan aan. hij trekt de tas uit haar hand. hij is bang dot ze de brief vindt. stan, wat doe je? vraagt ma. ik neem mijn tas, zegt stan. ik maak eerst mijn taak. daar kijkt ma van op. ma kijkt naar haar zoon. is er iets, stan? stan schudt van nee, maar hij bloost.'),
    ('034cc02c-3e2a-474c-9120-19a892b9b596', 'Schoolreis', now() + INTERVAL '4 seconds', 'Yusef is laat. Heel laat. Om 9.00 gaan we, had de juf gezegd. Dat is over één minuut! Snel loopt Yusef de straat in. Voor de school staat een bus. Gelukkig, ze hebben gewacht! Yusef kijkt rond in de bus. Waar zit Umar? Iedereen zit al in de bus. Alleen de juf staat nog buiten. `Fijn dat je er bent!, zegt ze. `Kom maar naast mij zitten'', zegt de juf. Dan kunnen we meteen weg. Jij mag bij het raam.'' `Ja'', lacht Yusef. Hij stapt in de bus. Ook de juf stapt in. De bus rijdt weg. Yusef kijkt naar buiten. Gisteren had hij nog zin in deze reis. Fijn, een dag weg van school. Een dag zonder rekenen en taal. Maar nu zit hij naast de juf. En Yusef wil veel liever naast Umar zitten. Hij wil zijn eten met hem delen. En het snoep dat in zijn tas zit. Dat snoep mag de juf niet zien. Je mag geen snoep meenemen, heeft de juf gisteren gezegd. Maar toch heeft Yusef snoep in zijn tas gestopt. Soms kun je iets doen wat niet mag, vindt hij. Hij denkt aan het pretpark in zijn stad Raqqa. Het pretpark was net nieuw, gebouwd door soldaten van IS. Yusef kijkt naar buiten. Maar hij ziet niets. En nu gaat Yusef dus toch naar een pretpark. Alleen niet in Syrië, maar in Nederland. Yusef draait zich om. ''Zoek je Umar?, vraagt de juf. Zij weet dat Umar zijn beste vriend is. Umar is ziek. Daarom kon hij niet mee.'' Yusef zegt niets. `jammer, hè?, zegt de juf. `Maar je kunt met Lahip en Helen mee.'' Weer zegt Yusef niets. Ze vertrouwde de soldaten niet. `Ze zijn gevaarlijk, Yusef. Je weet niet wat ze gaan doen.'' Yusef wilde toch gaan. Maar zijn vader hield hem tegen. `Luister naar je moeder, zei hij. Het pretpark was dicht bij zijn huis. Maar van mama mocht hij er niet naartoe.''`Wat vind je daarvan?, vraagt de juf. `Goed, hoor, zegt Yusef. Maar hij meent er niets van. Hij zou met Umar in de achtbaan gaan. Samen over de kop. Waarom is Umar nou net vandaag ziek? Goed bij elkaar blijven!, roept de juf. `Ik wil niemand alleen zien!'' Lahip en Helen knikken : Kom, we gaan, zegt Lahip. `Zullen we naar de botsauto''s?'' Ik wil niet in de botsauto''s, zegt Helen. `Ben jij er ooit in geweest?, vraagt Lahip. Yusef knikt: `ja, in Raqqa.'' Waarom zegt hij dat nou? `Leuk, ik wil wel met je mee.'' `Ik wilde eigenlijk naar de achtbaan, zegt Yusef. `Echt?, vraagt Helen. `Daar ga ik zeker niet in.'' `Waarom niet?, vraagt Yusef. `Te hoog en te snel.'' `Daar merkje niks van, zegt Yusef.'),
    (gen_random_uuid(), 'Sneeuwpret', now() + INTERVAL '5 seconds', 'Saar kijkt naar buiten. Alles is wit! Vannacht heeft het gesneeuwd. Saar trekt snel haar jas aan. "Ik ga naar buiten!" roept ze. Buiten maakt ze een sneeuwbal. Dan nog een. Ze gooit de bal naar haar broer Tim. "Hé!" roept Tim. "Dat was koud!" Saar lacht. "Kom op, sneeuwballengevecht!" Tim pakt ook sneeuw en gooit een bal terug. Saar duikt opzij. De bal mist haar net. "Haha! Mis!" roept ze. Dan ziet Saar hun buurjongen Sam. "Sam! Kom je mee spelen?" Sam rent naar hen toe. "Ja! Ik maak een sneeuwpop!" Samen rollen ze grote ballen. Eerst een grote voor de buik, dan een kleinere voor het hoofd. "Wat een mooie sneeuwpop!" zegt Saar. "Nu nog een muts en een sjaal!" Mama komt naar buiten. "Wat een mooie sneeuwpop! Maar nu eerst warme chocomelk!" Saar en Tim rennen naar binnen. Buiten blijft de sneeuwpop staan, helemaal klaar voor nog een dag vol sneeuwpret.'),
    (gen_random_uuid(), 'Speurtocht', now() + INTERVAL '6 seconds', 'Sam en Noor lopen door het bos. Ze doen een speurtocht. "Volgens de kaart moeten we hier links," zegt Sam. "Kijk daar!" roept Noor. Ze wijst naar een grote steen. Op de steen ligt een briefje. "Een aanwijzing!" zegt Sam. Noor leest voor: "Zoek een boom met drie stammen." Ze kijken om zich heen. "Daar!" roept Sam. Ze rennen naar de boom. Onder de boom ligt een kleine houten kist. "Doe open!" zegt Noor. Sam tilt de deksel op. In de kist ligt een papiertje. "Gefeliciteerd! Jullie hebben de schat gevonden!" Noor pakt het papiertje en leest verder. "Jullie zijn echte speurneuzen! Maar nu moeten jullie terug naar het beginpunt om de beloning te krijgen." Sam en Noor kijken elkaar aan. "Een beloning?" zegt Sam. "Wat zou het zijn?" Ze rennen terug over het bospad. Bij het startpunt wacht hun meester met een grote glimlach. "Goed gedaan! Jullie krijgen allebei een mooie medaille voor de beste speurders!" Noor en Sam juichen. "Dit was de beste speurtocht ooit!" zegt Noor.'),
    (gen_random_uuid(), 'slapen bij oma en opa', now() + INTERVAL '7 seconds', 'Stan gaat logeren bij opa en oma. "Wat leuk dat je er bent!" zegt oma. Na het avondeten haalt opa een boek. "Een verhaaltje voor het slapengaan," zegt hij. Stan is heel blij en springt op het bed. “nou, nou. Ga maar rustig zitten en dan kunnen we beginnen”, zegt opa. Stan luistert aandachtig. Het verhaal gaat over een draak die vrienden maakt met een ridder. "Wat een mooi verhaal!" zegt Stan. Oma stopt Stan gezellig in. "Slaap lekker," zegt ze. Maar Stan kan niet slapen. Het is hier anders dan thuis. Het bed kraakt een beetje, en de klok in de gang tikt hard. Dan hoort hij voetstappen. Opa komt binnen. "Nog wakker?" vraagt hij. Stan knikt. Opa lacht. "Kom, we drinken samen een kop warme melk." Samen drinken ze warme melk in de keuken. Dan geeuwt Stan. "Nu ben ik wel moe," zegt hij. Opa brengt hem terug naar bed. "Slaap lekker, jongen." En dit keer slaapt Stan meteen in.'),
    (gen_random_uuid(), 'Spannend geheim', now() + INTERVAL '8 seconds', 'Sofie en Milan zitten op de speelplaats. "Ik moet je iets vertellen," fluistert Sofie. Milan kijkt nieuwsgierig en vraagt opgewekt: "Wat is er, wat is er?". Sofie wijst naar de struiken. "Daar in die struiken, heb ik iets verstopt." Samen lopen ze naar de struiken. Sofie graaft met haar handen in de aarde. "Kijk hoe mooi!" zegt ze. Milan ziet een kleine kist. "Wat zit erin?" vraagt hij. Sofie opent de kist. Binnenin ligt een oude munt. "Ik heb hem gevonden in de tuin van oma, achter de schuur!" zegt ze trots. "Wauw," zegt Milan. "We moeten dit onderzoeken! Misschien is het een schat!" Ze rennen naar de meester. "Meester, kijk eens!" De meester bekijkt de munt. "Dit lijkt wel een hele oude munt. Misschien wel honderd jaar oud!" Sofie en Milan kijken elkaar aan. "Wat een spannend geheim!" zegt Sofie.'),
    (gen_random_uuid(), 'Schoolfeest', now() + INTERVAL '9 seconds', 'Vandaag is het schoolfeest! Sarah trekt haar mooiste jurk aan. "Kom je, Finn?" roept ze naar haar broer. Op school klinkt muziek. Overal hangen ballonnen en slingers. Sarah danst met haar vriendinnen. "Wat een leuke muziek!" Finn loopt naar de tafel met snoep. "Hmm, wat zal ik kiezen?" Hij neemt een roze spekje. "Lekker!" De juf komt op het podium. "Iedereen klaar voor de spelletjes?" roept ze. Iedereen juicht. Ze doen stoelendans, een quiz en een danswedstrijd. Sarah wint! "Hoera!" juichen haar vriendinnen. Na de spelletjes krijgt iedereen een ijsje. Sarah likt tevreden aan haar aardbeienijs. "Dit is het lekkerste ijs ooit!" zegt ze. Dan begint de talentenshow. Finn speelt gitaar en Sarah zingt mee. Iedereen klapt. "Wat een optreden!" roept de juf. Na de show is het feest bijna voorbij. "Wat een leuk feest!" zegt Sarah. "Ik wou dat het elke dag schoolfeest was!"'),
    (gen_random_uuid(), 'Storm op zee', now() + INTERVAL '10 seconds', 'Simon zit in een boot met zijn vader. Ze gaan vissen. "Kijk eens, Simon! Een meeuw!" zegt zijn vader. Simon kijkt omhoog. "Wat vliegt hij mooi!" Maar dan worden de golven hoger. De lucht wordt donker. "Papa, het waait hard!" roept Simon. De boot schommelt op de golven. "Er komt een storm aan!" zegt papa. "We moeten terug naar de haven!" Ze varen zo snel mogelijk terug. De wind giert om hen heen. "Hou je goed vast, Simon!", zegt papa. Simon antwoord. “Oké ik ben wel bang!”. Eindelijk zien ze de haven. "Bijna thuis!" zegt papa. Ze leggen de boot aan. "Dat was spannend," zegt Simon. "Maar ook een beetje eng." Papa knikt. "Maar we zijn veilig aan land. En kijk eens, we hebben ook nog vis gevangen!" Simon lacht. "Wat een avontuur!" Ze lopen naar huis, waar mama hen opwacht met warme soep. "Dat is precies wat we nodig hebben na zo''n storm!"');

-- Insert data into the game table
INSERT INTO game (id, code, text_id, type)
VALUES
    (gen_random_uuid(), 'CODE123', (SELECT id FROM text WHERE title = 'Verhaal 1' LIMIT 1), 1),
    (gen_random_uuid(), 'CODE456', (SELECT id FROM text WHERE title = 'Verhaal 2' LIMIT 1), 1),
    ('e1bd0ff9-6d42-498e-b0e8-233141a5aa4c', 'CODE789', (SELECT id FROM text WHERE title = 'Loes en haar paard' LIMIT 1), 1),
    ('41ca5994-20f8-437a-9ae6-8257f80da9c1', '4825-468C', (SELECT id FROM text WHERE title = 'Bril' LIMIT 1), 1),
    ('2e22f397-9a7b-42c2-ac5b-ffba35dc0ea5', 'BD97-758D', (SELECT id FROM text WHERE title = 'Schoolreis' LIMIT 1), 1);

-- Insert data into the team table
INSERT INTO team (id, player_count, score, role, game_id)
VALUES
    (gen_random_uuid(), 2, 10, 0, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1)),
    (gen_random_uuid(), 3, 10, 0, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1)),
    (gen_random_uuid(), 1, 20, 1, (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1)),
    (gen_random_uuid(), 5, 0, 0, (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1)),
    (gen_random_uuid(), 1, 0, 1, (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1)),
    (gen_random_uuid(), 3, 0, 0, (SELECT id FROM game WHERE code = 'BD97-758D' LIMIT 1)),
    (gen_random_uuid(), 1, 0, 1, (SELECT id FROM game WHERE code = 'BD97-758D' LIMIT 1));


-- Insert data into the exercise table
INSERT INTO exercise (id, flower_stage, sentence, guessed_letters, game_id, word_guessed)
VALUES
    (gen_random_uuid(), 1, 'Dit is een zin.', 'ab', (SELECT id FROM game WHERE code = 'CODE123' LIMIT 1), false),
    ('a1b2c3d4-e5f6-7890-1234-567890abcdef', 7, 'Loes rijdt graag op haar _', 'tsedkhmipar', (SELECT id FROM game WHERE code = 'CODE456' LIMIT 1), true),
    ('54752bb3-6152-4f9a-9a8d-5875368f84c5', 0, 'stan schudt van nee, maar hij _', '', (SELECT id FROM game WHERE code = '4825-468C' LIMIT 1), false),
    ('34344f5d-5330-4b41-a15f-3fb96820d2c8', 0, 'Hij denkt aan het _ in zijn stad Raqqa', '', (SELECT id FROM game WHERE code = 'BD97-758D' LIMIT 1), false),
    ('2bc83e34-972b-4cc8-b44b-65b09c6ac207', 0, 'Hij zou met Umar in de _ gaan', '', (SELECT id FROM game WHERE code = 'BD97-758D' LIMIT 1), false),
    ('f61e4bc6-9c2a-4910-a568-5234b4af35de', 0, 'Het pretpark was net nieuw, gebouwd door _ van IS', '', (SELECT id FROM game WHERE code = 'BD97-758D' LIMIT 1), false);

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
    (gen_random_uuid(), 't', false, (SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 5),
    (gen_random_uuid(), 'p', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 0),
    (gen_random_uuid(), 'r', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 1),
    (gen_random_uuid(), 'e', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 2),
    (gen_random_uuid(), 't', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 3),
    (gen_random_uuid(), 'p', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 4),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 5),
    (gen_random_uuid(), 'r', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 6),
    (gen_random_uuid(), 'k', false, (SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 7),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 0),
    (gen_random_uuid(), 'c', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 1),
    (gen_random_uuid(), 'h', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 2),
    (gen_random_uuid(), 't', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 3),
    (gen_random_uuid(), 'b', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 4),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 5),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 6),
    (gen_random_uuid(), 'n', false, (SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 7),
    (gen_random_uuid(), 's', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 0),
    (gen_random_uuid(), 'o', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 1),
    (gen_random_uuid(), 'l', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 2),
    (gen_random_uuid(), 'd', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 3),
    (gen_random_uuid(), 'a', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 4),
    (gen_random_uuid(), 't', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 5),
    (gen_random_uuid(), 'e', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 6),
    (gen_random_uuid(), 'n', false, (SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 7);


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
    ((SELECT id FROM exercise WHERE sentence = 'stan schudt van nee, maar hij _' LIMIT 1), 'kleurt'),
    ((SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 'kermis'),
    ((SELECT id FROM exercise WHERE sentence = 'Hij denkt aan het _ in zijn stad Raqqa' LIMIT 1), 'achtbaan'),
    ((SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 'attractie'),
    ((SELECT id FROM exercise WHERE sentence = 'Hij zou met Umar in de _ gaan' LIMIT 1), 'draaimolen'),
    ((SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 'troepen'),
    ((SELECT id FROM exercise WHERE sentence = 'Het pretpark was net nieuw, gebouwd door _ van IS' LIMIT 1), 'leger');