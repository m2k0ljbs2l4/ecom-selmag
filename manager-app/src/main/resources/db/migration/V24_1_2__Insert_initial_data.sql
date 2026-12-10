INSERT INTO user_management.t_user (c_username, c_password)
VALUES ('j.dewar', '{noop}password');

INSERT INTO user_management.t_authority (c_authority)
VALUES ('ROLE_MANAGER');

INSERT INTO user_management.t_user_authority (id_user, id_authority)
VALUES (1, 1);