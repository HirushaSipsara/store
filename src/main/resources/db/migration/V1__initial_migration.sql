create table categories
(
    id   tinyint auto_increment
        primary key,
    name varchar(255) not null
);

create table products
(
    id          bigint auto_increment
        primary key,
    name        varchar(255)   not null,
    price       decimal(10, 2) not null,
    category_id tinyint        null,
    constraint fk_category
        foreign key (category_id) references categories (id)
);

create table tags
(
    id   int auto_increment
        primary key,
    name varchar(255) not null
);

create table users
(
    id       bigint auto_increment
        primary key,
    name     varchar(255) not null,
    email    varchar(255) not null,
    password varchar(255) not null
);

create table addresses
(
    id      bigint auto_increment
        primary key,
    street  varchar(255) not null,
    city    varchar(255) not null,
    zip     varchar(255) not null,
    user_id bigint       not null,
    state   varchar(255) null,
    constraint addresses_users_id_fk
        foreign key (user_id) references users (id)
);

create table profiles
(
    id             bigint                   not null
        primary key,
    bio            text                     null,
    phone_number   varchar(15)              null,
    date_of_birth  date                     null,
    loyalty_points int unsigned default '0' null,
    constraint profiles_ibfk_1
        foreign key (id) references users (id)
);

create table user_tags
(
    user_id bigint not null,
    tag_id  int    not null,
    primary key (user_id, tag_id),
    constraint user_tags_ibfk_1
        foreign key (user_id) references users (id)
            on delete cascade,
    constraint user_tags_ibfk_2
        foreign key (tag_id) references tags (id)
            on delete cascade
);

create index tag_id
    on user_tags (tag_id);

