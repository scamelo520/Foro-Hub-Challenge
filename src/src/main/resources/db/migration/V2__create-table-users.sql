create table users (

    id bigint not null auto_increment,
    name varchar(100) not null,
    email varchar(100) not null unique,
    password varchar(255) not null,
    profile varchar(100),

    primary key(id)

);