create table if not exists user_profiles (
    user_id bigint not null,
    profile_id bigint not null,
    primary key (user_id, profile_id),
    constraint fk_up_user foreign key (user_id) references users(id),
    constraint fk_up_profile foreign key (profile_id) references profiles(id)
);
