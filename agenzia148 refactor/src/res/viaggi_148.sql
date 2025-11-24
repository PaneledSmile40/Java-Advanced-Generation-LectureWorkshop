drop database if exists agenzia148;
create database agenzia148;
use agenzia148;

create table viaggi
(
	id int primary key auto_increment,
    destinazione varchar(100),
    biglietto double
);

create table passeggeri
(
	id int primary key auto_increment,
    id_viaggio int,
    nominativo varchar(100),
    eta int,
    foreign key (id_viaggio) references viaggi(id) on delete SET NULL
);

insert into viaggi
(destinazione,biglietto)
values
("amsterdam",300),
("palermo",20),
("bogota",589);

insert into passeggeri
(nominativo,id_viaggio,eta)
values
("clara",3,25),
("massimo",2,20),
("gennaro",2,89),
("claudio",1,7);

select * from viaggi;
select * from passeggeri;
