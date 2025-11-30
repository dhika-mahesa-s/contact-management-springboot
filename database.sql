CREATE DATABASE belajar_spring_restful_api;
USE belajar_spring_restful_api;

CREATE TABLE users (
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    name VARCHAR(100) NOT NULL,
    token VARCHAR(100),
    token_expired_at BIGINT,
    PRIMARY KEY (username),
    UNIQUE (token)
) ENGINE InnoDB;

SELECT * FROM users;

DESC users;

CREATE TABLE contacts(
    id VARCHAR(100) NOT NULL ,
    username VARCHAR(100) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    phone VARCHAR(100),
    email VARCHAR(100),
    primary key (id),
    foreign key fk_users_contacts (username) REFERENCES users (username)
)ENGINE InnoDB;

select * from contacts;

DESC contacts;

CREATE TABLE adresses(
    id varchar(100) not null ,
    contact_id varchar(100) not null ,
    street varchar(200),
    city varchar(100),
    province varchar(100),
    country varchar(100) not null ,
    postal_code varchar(10),
    primary key (id),
    foreign key fk_contacts_adrresses (contact_id) REFERENCES contacts (id)
)ENGINE InnoDB;

select * from adresses;

desc adresses

delete from addresses;

delete from contacts;

delete from users;


