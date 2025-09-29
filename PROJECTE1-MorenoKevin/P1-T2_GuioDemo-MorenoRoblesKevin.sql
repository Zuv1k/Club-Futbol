DELETE FROM MEMBRE;
DELETE FROM JUGADOR;
DELETE FROM EQUIP;
DELETE FROM TEMPORADA;
DELETE FROM CATEGORIA;



INSERT INTO temporada (anny)VALUES (2024);
INSERT INTO temporada (anny)VALUES (2023);
INSERT INTO temporada (anny)VALUES (2028);
INSERT INTO temporada (anny)VALUES (2017);


INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('BENJAMI','7','8');
INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('ALEVI','9','10');
INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('INFANTIL','11','13');
INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('CADET','14','15');
INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('JUVENIL','16','17');
INSERT INTO categoria (nom,edat_min,edat_max)VALUES ('SENIOR','18','99999');

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Masculi A','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Masculi B','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta A','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta B','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Femeni A','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Femeni B','D',2024);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Masculi A','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Femeni A','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Femeni B','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Masculi B','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Mixta A','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Mixta B','M',2024);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Masculi A','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Masculi B','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Mixta A','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Mixta B','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Femeni A','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Femeni B','D',2024);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Masculi A','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Masculi B','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta A','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta B','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Femeni A','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Femeni B','D',2024);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Masculi A','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Masculi B','H',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Mixta A','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Mixta B','M',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Femeni A','D',2024);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='SENIOR'),'Senior Femeni B','D',2024);


-- temporada 23 equips

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Masculi A','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Masculi B','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Mixta A','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Mixta B','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Femeni A','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='BENJAMI'),'Benjami Femeni B','D',2023);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Masculi A','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Masculi B','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta A','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta B','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Femeni A','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Femeni B','D',2023);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Masculi A','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Femeni A','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Femeni B','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Masculi B','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Mixta A','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='INFANTIL'),'Infantil Mixta B','M',2023);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Masculi A','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Masculi B','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Mixta A','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Mixta B','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Femeni A','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='CADET'),'Cadet Femeni B','D',2023);

INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Masculi A','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Masculi B','H',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta A','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta B','M',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Femeni A','D',2023);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Femeni B','D',2023);
--2028
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta A','M',2028);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='JUVENIL'),'Juvenil Mixta B','M',2028);

--2017
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta A','M',2017);
INSERT INTO equip (categoria,nom,tipus,temporada) VALUES ((SELECT id FROM categoria WHERE nom='ALEVI'),'Alevi Mixta B','M',2017);


-- Categoría: BENJAM�?
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Alex', 'Vidal', 'H', TO_DATE('2016-03-14','YYYY-MM-DD'), '12345678Z', 'ES9121000418450200051347', TO_DATE('2026-05-14','YYYY-MM-DD'), 'c/ Fals 45$ Igualada$08700', 'img/12345678Z.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Lucia', 'Mas', 'D', TO_DATE('2016-07-20','YYYY-MM-DD'), '23456789D', 'ES9121000418450200051348', TO_DATE('2026-07-20','YYYY-MM-DD'), 'c/ Lluna 7$ Igualada$08700', 'img/23456789D.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Marc', 'Lopez', 'H', TO_DATE('2016-12-05','YYYY-MM-DD'), '34567890V', 'ES9121000418450200051349', TO_DATE('2026-05-05','YYYY-MM-DD'), 'c/ del Sol 21$ Igualada$08700', 'img/34567890V.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Pau', 'Ferrer', 'H', TO_DATE('2016-01-10','YYYY-MM-DD'), '11223344B', 'ES9121000418450200051370', TO_DATE('2026-01-10','YYYY-MM-DD'), 'c/ Canigó 12$ Igualada$08700', 'img/11223344B.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Julia', 'Domenech', 'D', TO_DATE('2016-09-22','YYYY-MM-DD'), '22376455P', 'ES9121000418450200051371', TO_DATE('2026-09-22','YYYY-MM-DD'), 'c/ Montserrat 18$ Igualada$08700', 'img/22376455P.jpg');

-- Categoría: ALEV�?
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Clara', 'Fernandez', 'D', TO_DATE('2014-04-11','YYYY-MM-DD'), '45678901G', 'ES9121000418450200051350', TO_DATE('2025-12-11','YYYY-MM-DD'), 'c/ Major 9$ Igualada$08700', 'img/45678901G.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Adrian', 'Gomez', 'H', TO_DATE('2014-09-15','YYYY-MM-DD'), '56789012B', 'ES9121000418450200051351', TO_DATE('2026-01-15','YYYY-MM-DD'), 'c/ Montanya 3$ Igualada$08700', 'img/56789012B.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Ines', 'Rodriguez', 'D', TO_DATE('2014-11-10','YYYY-MM-DD'), '67890123B', 'ES9121000418450200051352', TO_DATE('2025-11-10','YYYY-MM-DD'), 'c/ Estrella 12$ Igualada$08700', 'img/67890123B.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Arnau', 'Mas', 'H', TO_DATE('2014-03-03','YYYY-MM-DD'), '33445566R', 'ES9121000418450200051372', TO_DATE('2026-03-03','YYYY-MM-DD'), 'c/ Llibertat 6$ Igualada$08700', 'img/33445566R.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Claudia', 'Esteve', 'D', TO_DATE('2014-12-12','YYYY-MM-DD'), '44556677L', 'ES9121000418450200051373', TO_DATE('2025-12-12','YYYY-MM-DD'), 'c/ Verge del Pilar 15$ Igualada$08700', 'img/44556677L.jpg');

-- Categoría: INFANTIL
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Alex', 'Perez', 'H', TO_DATE('2012-05-09','YYYY-MM-DD'), '78901234X', 'ES9121000418450200051353', TO_DATE('2025-12-09','YYYY-MM-DD'), 'c/ Riu 18$ Igualada$08700', 'img/78901234X.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Sofia', 'Gonzalez', 'D', TO_DATE('2012-07-14','YYYY-MM-DD'), '89012345E', 'ES9121000418450200051354', TO_DATE('2026-05-14','YYYY-MM-DD'), 'c/ Mar 19$ Igualada$08700', 'img/89012345E.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Raul', 'Diaz', 'H', TO_DATE('2012-02-01','YYYY-MM-DD'), '90123456A', 'ES9121000418450200051355', TO_DATE('2026-02-01','YYYY-MM-DD'), 'c/ del Llac 16$ Igualada$08700', 'img/90123456A.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Nil', 'Costa', 'H', TO_DATE('2012-06-07','YYYY-MM-DD'), '55667788Z', 'ES9121000418450200051374', TO_DATE('2025-06-07','YYYY-MM-DD'), 'c/ Pau Casals 8$ Igualada$08700', 'img/55667788Z.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Laia', 'Morera', 'D', TO_DATE('2012-11-18','YYYY-MM-DD'), '66778899D', 'ES9121000418450200051375', TO_DATE('2025-11-18','YYYY-MM-DD'), 'c/ Carrer Nou 21$ Igualada$08700', 'img/66778899D.jpg');

-- Categoría: CADET
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Irene', 'Sanchez', 'D', TO_DATE('2009-12-11','YYYY-MM-DD'), '01234567L', 'ES9121000418450200051356', TO_DATE('2025-11-11','YYYY-MM-DD'), 'c/ Mar 11$ Igualada$08700', 'img/01234567L.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Victor', 'Martinez', 'H', TO_DATE('2009-06-21','YYYY-MM-DD'), '23456781R', 'ES9121000418450200051357', TO_DATE('2026-03-21','YYYY-MM-DD'), 'c/ Lluna 23$ Igualada$08700', 'img/23456781R.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Paula', 'Ramos', 'D', TO_DATE('2009-04-10','YYYY-MM-DD'), '34567892L', 'ES9121000418450200051358', TO_DATE('2026-04-10','YYYY-MM-DD'), 'c/ Sol 10$ Igualada$08700', 'img/34567892L.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Jan', 'Puig', 'H', TO_DATE('2009-02-02','YYYY-MM-DD'), '77889900D', 'ES9121000418450200051376', TO_DATE('2026-02-02','YYYY-MM-DD'), 'c/ Sant Jordi 10$ Igualada$08700', 'img/77889900D.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Marina', 'Serra', 'D', TO_DATE('2009-08-15','YYYY-MM-DD'), '88990011K', 'ES9121000418450200051377', TO_DATE('2026-08-15','YYYY-MM-DD'), 'c/ Sant Pere 17$ Igualada$08700', 'img/88990011K.jpg');

-- Categoría: JUVENIL
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Alberto', 'Navarro', 'H', TO_DATE('2007-03-15','YYYY-MM-DD'), '45678903Y', 'ES9121000418450200051359', TO_DATE('2026-12-15','YYYY-MM-DD'), 'c/ del Mar 22$ Igualada$08700', 'img/45678903Y.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Noelia', 'Ruiz', 'D', TO_DATE('2007-11-20','YYYY-MM-DD'), '56789014J', 'ES9121000418450200051360', TO_DATE('2025-11-20','YYYY-MM-DD'), 'Avenida Major 33$ Igualada$08700', 'img/56789014J.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Jorge', 'Mas', 'H', TO_DATE('2007-08-05','YYYY-MM-DD'), '67890125J', 'ES9121000418450200051361', TO_DATE('2026-08-05','YYYY-MM-DD'), 'c/ Lluna 14$ Igualada$08700', 'img/67890125J.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Pol', 'Soler', 'H', TO_DATE('2007-04-21','YYYY-MM-DD'), '99001122Z', 'ES9121000418450200051378', TO_DATE('2026-04-21','YYYY-MM-DD'), 'c/ Raval 14$ Igualada$08700', 'img/99001122Z.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Nuria', 'Vila', 'D', TO_DATE('2007-05-25','YYYY-MM-DD'), '00112233Q', 'ES9121000418450200051379', TO_DATE('2025-05-25','YYYY-MM-DD'), 'c/ Lluís Millet 5$ Igualada$08700', 'img/00112233Q.jpg');

-- Categoría: SENIOR
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Carmen', 'Perez', 'D', TO_DATE('2000-10-12','YYYY-MM-DD'), '78901236N', 'ES9121000418450200051362', TO_DATE('2026-10-12','YYYY-MM-DD'), 'c/ Estrella 25$ Igualada$08700', 'img/78901236N.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Alex', 'Jimenez', 'H', TO_DATE('1998-06-17','YYYY-MM-DD'), '89012347R', 'ES9121000418450200051363', TO_DATE('2026-06-17','YYYY-MM-DD'), 'Avenida Major 7$ Igualada$08700', 'img/89012347R.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Marta', 'Herrera', 'D', TO_DATE('1995-01-22','YYYY-MM-DD'), '90123458M', 'ES9121000418450200051364', TO_DATE('2025-01-22','YYYY-MM-DD'), 'c/ Riu 9$ Igualada$08700', 'img/90123458M.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Roger', 'Balcells', 'H', TO_DATE('1999-07-30','YYYY-MM-DD'), '22223344P', 'ES9121000418450200051380', TO_DATE('2026-07-30','YYYY-MM-DD'), 'c/ Francesc Macià 19$ Igualada$08700', 'img/22223344P.jpg');
INSERT INTO jugador (nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto) VALUES
('Anna', 'Gallart', 'D', TO_DATE('1997-03-12','YYYY-MM-DD'), '22334455Y', 'ES9121000418450200051381', TO_DATE('2025-03-12','YYYY-MM-DD'), 'c/ Santa Maria 16$ Igualada$08700', 'img/22334455Y.jpg');


--membres

--alevi

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678901G'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Femeni B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678901G'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Femeni A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890123B'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890123B'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Femeni A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22376455P'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Femeni A' and temporada=2024));

--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678901G'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Femeni B' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678901G'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Femeni A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890123B'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890123B'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Femeni A' and temporada=2023));

--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='56789014J'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Mixta A' and temporada=2017));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='56789014J'), 'NO', (SELECT id FROM equip WHERE nom = 'Alevi Mixta B' and temporada=2017));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='99001122Z'), 'SI', (SELECT id FROM equip WHERE nom = 'Alevi Mixta A' and temporada=2017));

--bejami
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='12345678Z'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Masculi B' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='34567890V'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Masculi A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='12345678Z'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22376455P'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Mixta A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22376455P'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Femeni A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22376455P'), 'NO', (SELECT id FROM equip WHERE nom = 'Benjami Femeni B' and temporada=2023));

--infantil
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Masculi B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='90123456A'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Masculi B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='90123456A'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Masculi A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Masculi A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='55667788Z'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Masculi A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='55667788Z'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Masculi B' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='66778899D'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Femeni A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='66778899D'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Femeni B' and temporada=2024));
--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Masculi B' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Masculi A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='66778899D'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Mixta A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'SI', (SELECT id FROM equip WHERE nom = 'Infantil Femeni A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='66778899D'), 'NO', (SELECT id FROM equip WHERE nom = 'Infantil Femeni B' and temporada=2023));

--cadet

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='23456781R'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Masculi B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='34567892L'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Masculi A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='01234567L'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='77889900D'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='88990011K'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Femeni A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='88990011K'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Femeni B' and temporada=2024));
--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='23456781R'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Masculi B' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='34567892L'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Masculi A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='01234567L'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012345E'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='77889900D'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Mixta A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='88990011K'), 'SI', (SELECT id FROM equip WHERE nom = 'Cadet Femeni A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='88990011K'), 'NO', (SELECT id FROM equip WHERE nom = 'Cadet Femeni B' and temporada=2023));

--juve

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890125J'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890125J'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='99001122Z'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='00112233Q'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Femeni A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='00112233Q'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Femeni B' and temporada=2024));
--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi B' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890125J'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Masculi A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='45678903Y'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='67890125J'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='99001122Z'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2023));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='00112233Q'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Femeni A' and temporada=2023));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='00112233Q'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Femeni B' and temporada=2023));
--
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'SI', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta A' and temporada=2028));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901234X'), 'NO', (SELECT id FROM equip WHERE nom = 'Juvenil Mixta B' and temporada=2028));
--senior
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012347R'), 'NO', (SELECT id FROM equip WHERE nom = 'Senior Masculi B' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='89012347R'), 'SI', (SELECT id FROM equip WHERE nom = 'Senior Masculi A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='11223344B'), 'SI', (SELECT id FROM equip WHERE nom = 'Senior Masculi A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='77889900D'), 'NO', (SELECT id FROM equip WHERE nom = 'Senior Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='11223344B'), 'NO', (SELECT id FROM equip WHERE nom = 'Senior Mixta A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='78901236N'), 'SI', (SELECT id FROM equip WHERE nom = 'Senior Mixta A' and temporada=2024));

INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22334455Y'), 'SI', (SELECT id FROM equip WHERE nom = 'Senior Femeni A' and temporada=2024));
INSERT INTO membre (jugador, titular, equip) VALUES 
((SELECT id FROM jugador WHERE idLegal='22334455Y'), 'NO', (SELECT id FROM equip WHERE nom = 'Senior Femeni B' and temporada=2024));


COMMIT;

