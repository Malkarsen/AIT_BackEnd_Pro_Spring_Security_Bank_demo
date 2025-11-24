insert into users (username, password, enabled)
values ('user', '$2a$10$2mm26nOirI5UEqElZ/4PBeOFds92d2/jG6JJsmB/9gvugfuO1Jd/q', true);

insert into users (username, password, enabled)
values ('admin', '$2a$10$Sxjvng9V3NUjVVR0QlENbeJnM5yhhtiLJ9vd.2YlUr4j9ng.9173S', true);

insert into authorities (username, authority)
values ('user','ROLE_USER');

insert into authorities (username, authority)
values ('admin','ROLE_ADMIN');

insert into users(username, password, enabled)
values ('manager', '$2a$10$2mEScOGyniVOO2/U1dIlKO62oou5glIhrgh2sYBQCEQ22IH/SQwAu', true);

insert into authorities(username, authority)
values ('manager', 'ROLE_MANAGER');