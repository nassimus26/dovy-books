-- create_deals
create table deals (
    id integer primary key,
    customer text not null,
    amount integer not null,
    won boolean not null default false
);
-- down
drop table deals;
