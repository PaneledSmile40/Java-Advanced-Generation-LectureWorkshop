drop database if exists scuola_bella;
create database scuola_bella;
use scuola_bella;

-- truncate table persone;
-- drop table docenti;
-- drop table studenti;
-- drop table voti;
create table PERSONE(
	ID int primary key auto_increment,
    NOME varchar(50),
    COGNOME varchar(50),
    DATA_NASCITA date
);

create table STUDENTI(
	ID int primary key auto_increment,
    ID_PERSONA int unique,
	ANNO int,
    SEZIONE varchar(2),
    foreign key (ID_PERSONA) references PERSONE(ID)
);

create table DOCENTI(
	ID int primary key auto_increment,
    ID_PERSONA int unique,
	MATERIA varchar(50),
    foreign key (ID_PERSONA) references PERSONE(ID)
);

create table VOTI(
	ID int primary key auto_increment,
	DATA_TEST date,
    VOTO int,
    ID_STUDENTE int,
    foreign key (ID_STUDENTE) references STUDENTI(ID)
);

-- PERSONE MENO GIOVANI
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (1, 'Berte', 'Nawton', '1974-01-21');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (3, 'Prentice', 'Cuthbert', '1975-09-22');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (7, 'Jemmy', 'Manueli', '1951-10-17');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (10, 'Humfried', 'Denisot', '1965-12-19');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (13, 'Erskine', 'Jesteco', '1971-05-09');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (14, 'Niccolo', 'Boles', '1979-04-13');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (15, 'Tomasine', 'Blanking', '1968-09-17');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (16, 'Beitris', 'Varlow', '1978-12-31');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (18, 'Candi', 'Gascoyen', '1956-03-17');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (20, 'Irena', 'Cheeke', '1976-07-15');


-- PERSONE GIOVANI
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (2, 'Maris', 'Abendroth', '2001-10-13');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (4, 'Darius', 'Slegg', '1993-03-28');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (5, 'Josie', 'Tombling', '1993-08-02');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (6, 'Kelcie', 'Poplee', '1995-06-28');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (8, 'Joletta', 'Wallwork', '1989-01-01');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (9, 'Sara', 'Gosse', '1980-02-03');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (11, 'Christy', 'Monson', '2003-11-18');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (12, 'Flossie', 'Roback', '1980-10-23');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (17, 'Dee', 'Deverille', '1980-06-27');
insert into PERSONE (ID, NOME, COGNOME, DATA_NASCITA) values (19, 'Inez', 'Benedettini', '1984-06-04');





-- STUDENTI
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (1, 2, 'M', 4);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (2, 4, 'Y', 1);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (3, 5, 'V', 2);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (4, 6, 'M', 3);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (5, 8, 'H', 3);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (6, 9, 'J', 1);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (7, 11, 'M', 1);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (8, 12, 'B', 1);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (9, 17, 'T', 1);
insert into STUDENTI (ID, ID_PERSONA, SEZIONE, ANNO) values (10, 19, 'T', 5);


-- VOTI
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (1, 9, '2022-05-11', 5);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (2, 1, '2022-07-29', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (3, 4, '2022-04-20', 4);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (4, 2, '2022-12-25', 4);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (5, 4, '2022-05-15', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (6, 8, '2022-08-26', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (7, 5, '2022-06-06', 10);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (8, 9, '2022-06-27', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (9, 8, '2023-01-07', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (10, 5, '2022-07-25', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (11, 8, '2022-12-02', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (12, 5, '2022-11-13', 8);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (13, 1, '2023-01-10', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (14, 2, '2022-10-01', 8);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (15, 5, '2022-11-10', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (16, 9, '2022-08-08', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (17, 2, '2022-06-14', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (18, 2, '2023-02-23', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (19, 10, '2023-01-08', 7);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (20, 9, '2023-03-02', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (21, 2, '2022-06-08', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (22, 8, '2023-02-26', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (23, 9, '2022-08-25', 4);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (24, 3, '2022-12-02', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (25, 4, '2023-04-14', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (26, 10, '2022-08-19', 8);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (27, 6, '2023-03-09', 4);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (28, 9, '2023-03-19', 10);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (29, 10, '2022-08-24', 9);
insert into VOTI (ID, ID_STUDENTE, DATA_TEST, VOTO) values (30, 4, '2022-05-10', 10);




-- DOCENTI

insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (1, 1, 'Informatica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (2, 3, 'Inglese');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (3, 7, 'Matematica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (4, 10,'Chimica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (5, 13,'Fisica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (6, 14,'Storia');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (7, 15, 'Chimica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (8, 16, 'Matematica');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (9, 18, 'Storia');
insert into DOCENTI (ID, ID_PERSONA, MATERIA) values (10, 20, 'Fisica');


select * from PERSONE;
select * from STUDENTI;
select * from docenti;
select * from voti;
select * from voti v join studenti s on s.id = v.id_studente join persone p on p.id = s.id_persona;
select * from persone p join docenti d on p.id = d.id_persona;
select * from persone p join studenti d on p.id = d.id_persona;
-- delete from docenti where id>0 and id_persona = 16;


select p.id as id,nome,cognome,data_nascita,d.id as id_docente, materia from PERSONE p join DOCENTI d on p.id = d.id_persona;
select p.id as id,nome,cognome,data_nascita, anno,sezione from PERSONE p join STUDENTI s on p.id = s.id_persona;