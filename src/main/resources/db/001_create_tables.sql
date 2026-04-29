--liquibase formatted sql
--changeset techgeeknext:create-tables

CREATE TABLE IF NOT EXISTS address(
   id BIGINT PRIMARY KEY,
   city VARCHAR(40)
);

CREATE TABLE IF NOT EXISTS student(
   id BIGINT PRIMARY KEY,
   name VARCHAR(40),
   address_id BIGINT,
   FOREIGN KEY(address_id) REFERENCES address(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS subject(
   id BIGINT PRIMARY KEY,
   name VARCHAR(40),
   student_id BIGINT,
   FOREIGN KEY(student_id) REFERENCES student(id) ON DELETE CASCADE
);
