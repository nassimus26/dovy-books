alter table deals add column owner text;
-- down
alter table deals drop column owner;
