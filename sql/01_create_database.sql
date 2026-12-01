-- TP2 - Partie 1 : création de l'utilisateur et de la base
-- À exécuter avec un compte administrateur PostgreSQL :
--   psql -d postgres -f sql/01_create_database.sql

CREATE ROLE isimm WITH LOGIN PASSWORD 'isimm';

CREATE DATABASE isimm_lab2 OWNER isimm;
