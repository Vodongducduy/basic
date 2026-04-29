--liquibase formatted sql
--changeset techgeeknext:create-tables
--preconditions onFail:MARK_RAN
--precondition-sql-check expectedResult:0 SELECT count(*) FROM student WHERE id=4

insert into student values (4,'Shubham', 2);
insert into student values (5,'Neha', 2);
insert into student values (6,'Sandip', 1);
insert into student values (7,'Parag', 1);
insert into student values (8,'Rupesh', 3);