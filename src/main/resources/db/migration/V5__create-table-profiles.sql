create table if not exists profiles (
    id bigint not null auto_increment,
    name varchar(60) not null unique,
    primary key (id)
);
