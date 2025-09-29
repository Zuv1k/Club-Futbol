
DROP TABLE membre CASCADE CONSTRAINTS;
DROP TABLE equip CASCADE CONSTRAINTS;
DROP TABLE jugador CASCADE CONSTRAINTS;
DROP TABLE temporada CASCADE CONSTRAINTS;
DROP TABLE categoria CASCADE CONSTRAINTS;
DROP TABLE usuari CASCADE CONSTRAINTS;
DROP INDEX idx_nom_cnom;
DROP INDEX idx_edat;
DROP INDEX idx_temp;
DROP INDEX idx_temp_cat;

CREATE TABLE categoria (
    id NUMBER GENERATED ALWAYS AS IDENTITY,
    nom VARCHAR2(40) CONSTRAINT categoria_nom_nn NOT NULL,
    edat_min NUMBER CONSTRAINT categoria_min_nn NOT NULL,
    edat_max NUMBER,
    CONSTRAINT categoria_pk PRIMARY KEY(id),
    CONSTRAINT categoria_nom_unique UNIQUE (nom),
    CONSTRAINT edat_min_nega_ck CHECK(edat_min>0),
    CONSTRAINT edat_min_check CHECK (edat_min < edat_max OR edat_max IS NULL),
    CONSTRAINT nom_valido_check CHECK (UPPER(nom) IN ('BENJAMI', 'ALEVI', 'INFANTIL', 'CADET', 'JUVENIL', 'SENIOR'))
);

CREATE TABLE temporada(
    anny NUMBER CONSTRAINT temporada_pk PRIMARY KEY,
    CONSTRAINT anny_ck CHECK(anny>1890)
);


CREATE TABLE jugador (
    id NUMBER GENERATED ALWAYS AS IDENTITY,
    nom varchar2(40) CONSTRAINT nom_jug_nn not null,
    cognom varchar2(40) CONSTRAINT cognom_nn not null,
    sexe char(1) CONSTRAINT sexe_jug_nn not null,
    data_naix date CONSTRAINT data_naix_jug_nn not null,
    idLegal varchar2(20) CONSTRAINT idLegal_jug_nn not null,
    IBAN char (24) CONSTRAINT iban_jug_nn not null,
    any_fi_revisio_medica date CONSTRAINT anyfi_jug_nn not null,
    adresa varchar2(60)CONSTRAINT adre_jug_nn not null,
    foto varchar2(60)CONSTRAINT fot_nn not null,
    CONSTRAINT jugador_pk PRIMARY KEY(id),
    CONSTRAINT iban_ck CHECK (REGEXP_LIKE(IBAN,'^[A-Z]{2}\d{22}$')),
    CONSTRAINT sexe_ck CHECK(upper(sexe) in ('H','D'))
);
CREATE TABLE equip(
    id NUMBER  GENERATED ALWAYS AS IDENTITY, 
    categoria NUMBER CONSTRAINT categoria_temporada_nn not null,
    nom VARCHAR2(40) CONSTRAINT nom_equip_nn not null,
    tipus CHAR(1) CONSTRAINT tip_equi_nn not null,
    temporada number CONSTRAINT equip_temporada_nn not null,
    CONSTRAINT equip_pk PRIMARY KEY(id),
    CONSTRAINT equip_fk_temporada foreign key(temporada) references temporada(anny),
    CONSTRAINT equip_fk_categoria foreign key(categoria) references categoria(id),
    CONSTRAINT tipus_ck CHECK(upper(tipus) in ('H','D','M'))
);

CREATE TABLE membre(
    jugador number,
    titular char(2)CONSTRAINT titular_membre_nn not null,
    equip number,
    CONSTRAINT membre_pk PRIMARY KEY(jugador, equip),
    CONSTRAINT titular_ck CHECK(upper(titular) in('SI','NO')),
    CONSTRAINT membre_fk_jugador foreign key(jugador) references jugador(id),
    CONSTRAINT membre_fk_equip foreign key(equip) references equip(id)
);

CREATE TABLE usuari(
    LOGIN VARCHAR2(40) CONSTRAINT usari_pk PRIMARY key,
    nom VARCHAR2(40) CONSTRAINT usuari_nom_nn not null,
    PASSWORD VARCHAR2(500) CONSTRAINT usuari_pasw_nn not null
);
-- CREATE GLOBAL TEMPORARY TABLE temp_titular_check (
--     jugador NUMBER,
--     categoria NUMBER,
--     titular CHAR(2),
--     equip NUMBER
-- ) ON COMMIT DELETE ROWS;
--index
CREATE index idx_nom_cnom on jugador (nom,cognom);
CREATE index idx_edat on jugador (data_naix);
CREATE index idx_temp on equip(temporada);
CREATE INDEX idx_temp_cat ON equip (categoria, temporada);


--fucions 

CREATE OR REPLACE FUNCTION calcular_categoria_jugador (p_edat NUMBER) RETURN NUMBER IS
    jugador_categoria NUMBER;
BEGIN
    IF p_edat BETWEEN 7 AND 8 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'BENJAMI';
    ELSIF p_edat BETWEEN 9 AND 10 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'ALEVI';
    ELSIF p_edat BETWEEN 11 AND 13 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'INFANTIL';
    ELSIF p_edat BETWEEN 14 AND 15 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'CADET';
    ELSIF p_edat BETWEEN 16 AND 17 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'JUVENIL';
    ELSIF p_edat >= 18 THEN
        SELECT id INTO jugador_categoria FROM categoria WHERE UPPER(nom) = 'SENIOR' AND edat_max IS NULL;
    ELSE
        RAISE_APPLICATION_ERROR(-20005, 'L''edat no és vàlida.');
    END IF;
    RETURN jugador_categoria;
END;



-- --triggers

-- CREATE OR REPLACE TRIGGER trigger_delete_equip
-- BEFORE DELETE ON equip
-- FOR EACH ROW
-- DECLARE
--     num_jugadors NUMBER;
-- BEGIN
--     SELECT COUNT(*)
--     INTO num_jugadors
--     FROM membre
--     WHERE equip = :OLD.id;

--     IF num_jugadors > 0 THEN
--         RAISE_APPLICATION_ERROR(-20001, 'Aquest equip té jugadors.');
--     END IF;
-- END;

-- /




-- CREATE OR REPLACE TRIGGER trg_membre_before
-- BEFORE INSERT OR UPDATE OR DELETE ON membre
-- FOR EACH ROW
-- BEGIN
--     IF DELETING THEN
--         INSERT INTO temp_titular_check (jugador, categoria, titular, equip)
--         SELECT :OLD.jugador, e.categoria, :OLD.titular, :OLD.equip
--         FROM equip e
--         WHERE e.id = :OLD.equip;
--     ELSE
--         INSERT INTO temp_titular_check (jugador, categoria, titular, equip)
--         SELECT :NEW.jugador, e.categoria, :NEW.titular, :NEW.equip
--         FROM equip e
--         WHERE e.id = :NEW.equip;
--     END IF;
-- END;

-- /

-- CREATE OR REPLACE TRIGGER trg_membre_after
-- AFTER INSERT OR UPDATE OR DELETE ON membre
-- DECLARE
--     v_count NUMBER;
--     v_exi NUMBER;
--     temporada_act equip.temporada%TYPE;
--     naix_any NUMBER;
--     edat NUMBER;
--     jugador_sexe jugador.sexe%TYPE;
--     cat equip.categoria%TYPE;
--     jugador_categoria NUMBER;
--     equip_tipus equip.tipus%TYPE;
-- BEGIN
--     FOR rec IN (SELECT jugador, categoria,equip FROM temp_titular_check WHERE titular = 'SI') LOOP
--         SELECT COUNT(*)
--         INTO v_count
--         FROM membre m
--         JOIN equip e ON m.equip = e.id
--         WHERE m.jugador = rec.jugador
--         AND e.categoria = rec.categoria
--         AND m.titular = 'SI';

--         SELECT temporada INTO temporada_act FROM equip WHERE rec.equip=id;
--         SELECT EXTRACT(YEAR FROM data_naix) INTO naix_any FROM jugador WHERE id = rec.jugador;
--         edat := temporada_act - naix_any;
--         jugador_categoria := calcular_categoria_jugador(edat);

--         SELECT categoria INTO cat FROM equip WHERE id=rec.equip;

--         IF cat < jugador_categoria THEN
--             RAISE_APPLICATION_ERROR(-20008, 'El jugador no pot participar a categories inferiors.');
--         ELSIF cat > jugador_categoria THEN
--             RAISE_APPLICATION_ERROR(-20009, 'El jugador no pot participar com a titular a una categoria superior.');
--         end IF;
--         SELECT sexe INTO jugador_sexe FROM jugador WHERE id = rec.jugador;
--         select tipus into equip_tipus from equip where id=rec.equip;
--         IF (jugador_sexe = 'H' AND equip_tipus = 'D') OR (jugador_sexe = 'D' AND equip_tipus = 'H') THEN
--             RAISE_APPLICATION_ERROR(-20006, 'El jugador no pot estar a un equip d''un altre sexe.');
--         END IF;
--         IF v_count > 1 THEN
--             RAISE_APPLICATION_ERROR(-20010, 'El jugador ja es  titular d''un equip de la categoria');
--         END IF;
--     END LOOP;

--     FOR rec IN (SELECT jugador, categoria,equip FROM temp_titular_check WHERE titular = 'NO') LOOP
--         SELECT COUNT(*)
--         INTO v_exi
--         FROM membre m
--         JOIN equip e ON m.equip = e.id
--         WHERE m.jugador = rec.jugador
--         AND m.titular = 'SI';
       

--         SELECT temporada INTO temporada_act FROM equip where rec.equip=id;
--         SELECT EXTRACT(YEAR FROM data_naix) INTO naix_any FROM jugador WHERE id = rec.jugador;
--         edat := temporada_act - naix_any;
--         jugador_categoria := calcular_categoria_jugador(edat);
--         SELECT categoria into cat from equip where id=rec.equip;

--         IF cat < jugador_categoria THEN
--             RAISE_APPLICATION_ERROR(-20008, 'El jugador no pot participar a categories inferiors.');
--         end if;
--         select tipus into equip_tipus from equip where id=rec.equip;
--         SELECT sexe INTO jugador_sexe FROM jugador WHERE id = rec.jugador;
--         IF (jugador_sexe = 'H' AND equip_tipus = 'D') OR (jugador_sexe = 'D' AND equip_tipus = 'H') THEN
--             RAISE_APPLICATION_ERROR(-20006, 'El jugador no pot estar a un equip d''un altre sexe.');
--         END IF;
--         IF v_exi = 0  THEN
--             RAISE_APPLICATION_ERROR(-20011, 'El jugador ha de ser titular d''un equip de la categoria');
--         END IF;
--     END LOOP;
--         IF DELETING THEN
--         FOR rec IN (SELECT jugador, categoria, equip FROM temp_titular_check) LOOP
--             SELECT COUNT(*)
--             INTO v_count
--             FROM membre m
--             JOIN equip e ON m.equip = e.id
--             WHERE m.jugador = rec.jugador
--             AND m.titular = 'SI';
--             IF v_count = 0 THEN
--                 RAISE_APPLICATION_ERROR(-20011, 'El jugador ha de ser titular d''un equip.');
--             END IF;
--         END LOOP;
--     END IF;
-- END;





