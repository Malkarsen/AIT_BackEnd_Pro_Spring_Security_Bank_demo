insert into users (username, password, enabled)
values ('user', '$2a$10$Bg.if8tlGKB78Vk1mPrFHO6LOfd0brxnhomCpupkWNmJnbm22vPPm', true);

insert into users (username, password, enabled)
values ('admin', '$2a$10$Sxjvng9V3NUjVVR0QlENbeJnM5yhhtiLJ9vd.2YlUr4j9ng.9173S', true);

insert into authorities (username, authority)
values ('user','ROLE_USER');

insert into authorities (username, authority)
values ('admin','ROLE_ADMIN');