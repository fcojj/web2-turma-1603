-- insere users e roles para esses users
insert into users (username, password, enabled) values ('admin', '$2a$10$xuBEc2GmLq55LIChPYVznOW.0jqYgJOWM6Oq0KvAXN/iUtPVm7HfO', true);
insert into users (username, password, enabled) values ('user', '$2a$10$xuBEc2GmLq55LIChPYVznOW.0jqYgJOWM6Oq0KvAXN/iUtPVm7HfO', true);
insert into authorities (username, authority) values ('admin', 'ROLE_ADMIN');
insert into authorities (username, authority) values ('admin', 'ROLE_USER');
insert into authorities (username, authority) values ('user', 'ROLE_USER');