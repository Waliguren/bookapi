insert into books(title, author) values ('To Kill a Mockingbird', 'Harper Lee');
insert into books(title, author) values ('Ulysses', 'James Joyce');

insert into users(email, password_hash, role)
values (
    'admin@example.com',
    '$2a$10$J.hujS5NTdWsgLRV76L87uWf5ptg8sjuGOOjPgc2Uq3VL7jePeYZC',
    'ADMIN'
);

insert into users(email, password_hash, role)
values (
    'user@example.com',
    '$2a$10$Qt1OM1VWcz2RXX8T91Nh6uioZQdl6ttvhcjFCoMALW/8fbi5INk8K',
    'USER'
);
