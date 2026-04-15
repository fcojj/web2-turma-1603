-- Definir o schema a ser utilizado
--SET SCHEMA web2schema;

-- Deletar as tabelas se existirem
DROP TABLE IF EXISTS authorities;
DROP TABLE IF EXISTS users;

-- Criar a tabela de usuários
create table IF NOT EXISTS users(
    username varchar_ignorecase(50) not null primary key,
    password varchar_ignorecase(500) not null,
    enabled boolean not null
    );

-- Criar a tabela de roles/autorizações
create table IF NOT EXISTS authorities (
    username varchar_ignorecase(50) not null,
    authority varchar_ignorecase(50) not null,
    constraint fk_authorities_users foreign key(username) references users(username)
    );
create unique index IF NOT EXISTS ix_auth_username on authorities (username,authority);