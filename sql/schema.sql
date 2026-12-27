

CREATE DATABASE IF NOT EXISTS tp_jdbc
  CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE tp_jdbc;

DROP TABLE IF EXISTS etudiant;
DROP TABLE IF EXISTS compte;
DROP TABLE IF EXISTS users;


CREATE TABLE etudiant (
  id      INT AUTO_INCREMENT PRIMARY KEY,
  nom     VARCHAR(50) NOT NULL,
  prenom  VARCHAR(50) NOT NULL,
  age     INT         NOT NULL,
  filiere VARCHAR(20) NOT NULL
);

INSERT INTO etudiant (nom, prenom, age, filiere) VALUES
  ('ahel khallou',   'safia',   21, 'GI'),
  ('errahouti',  'aya',   23, 'GI'),
  ('chaima', 'chaima',  22, 'GI'),
  ('Tazi',    'ikram',  20, 'GE');


CREATE TABLE compte (
  id        INT PRIMARY KEY,
  titulaire VARCHAR(50)    NOT NULL,
  solde     DECIMAL(10,2)  NOT NULL
);

INSERT INTO compte (id, titulaire, solde) VALUES
  (1, 'safia',   1000.00),
  (2, 'chaima',   500.00),
  (3, 'Idrissi',   50.00);


CREATE TABLE users (
  login VARCHAR(50) PRIMARY KEY,
  pwd   VARCHAR(50) NOT NULL
);

INSERT INTO users (login, pwd) VALUES
  ('admin', 'Adm!n2026'),
  ('sara',  'sara123');
