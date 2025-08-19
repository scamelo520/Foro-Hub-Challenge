create table if not exists responses (
    id bigint not null auto_increment,
    message text not null,
    topic_id bigint not null,
    creation_date datetime not null,
    author_id bigint not null,
    solution boolean not null default false,
    primary key (id),
    constraint fk_responses_topics foreign key (topic_id) references topics(id),
    constraint fk_responses_users foreign key (author_id) references users(id)
);
