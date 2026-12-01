-- TP2 - Partie 1 : table students + données de départ
-- À exécuter dans la base isimm_lab2 :
--   psql -U isimm -d isimm_lab2 -f sql/02_students.sql
--
-- Équivalences MySQL -> PostgreSQL :
--   INT AUTO_INCREMENT  ->  SERIAL
--   DOUBLE              ->  DOUBLE PRECISION

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id      SERIAL PRIMARY KEY,
    name    VARCHAR(60)      NOT NULL,
    section VARCHAR(20)      NOT NULL,
    grade   DOUBLE PRECISION NOT NULL
);

INSERT INTO students (name, section, grade) VALUES
    ('Ali',     'GL', 15.5),
    ('Sarra',   'GL', 12.0),
    ('Youssef', 'RT', 14.0),
    ('Meriem',  'RT', 17.0);

-- Vérification : la table doit contenir 4 étudiants
SELECT COUNT(*) AS nb_etudiants FROM students;

SELECT * FROM students ORDER BY id;
