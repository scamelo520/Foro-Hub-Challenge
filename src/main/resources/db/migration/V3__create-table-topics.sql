create table if not exists topics (
    id bigint not null auto_increment,
    title varchar(120) not null,
    message text not null,
    creation_date datetime not null,
    status varchar(30) not null,
    author_id bigint not null,
    course_id bigint not null,
    primary key (id),
    constraint fk_topics_users foreign key (author_id) references users(id),
    constraint fk_topics_courses foreign key (course_id) references courses(id)
);
