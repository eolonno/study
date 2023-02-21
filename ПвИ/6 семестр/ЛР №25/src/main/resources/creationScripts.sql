use [master]
go
create login [jdbcTest] with password = 'Pa$$w0rd',
CHECK_POLICY = OFF;
create user jdbcTest from login jdbcTest
go
use lab25
go
create user jdbcTest from login jdbcTest
go
exec sp_addrolemember 'db_datareader', jdbcTest
exec sp_addrolemember 'db_datawriter', jdbcTest
exec sp_addrolemember 'db_owner', jdbcTest
go

create table WSREF
(
    id INT IDENTITY(1,1) PRIMARY KEY,
    url varchar(100),
    description varchar(200),
    minus int,
    plus int
);
go
create table WSREFCOMMENT
(
    id INT IDENTITY(1,1) PRIMARY KEY,
    wsref_Id INT,
    session_id varchar(100),
    stamp date,
    comtext varchar(200),
    CONSTRAINT FK_WSREFCOMMENT_WSREF FOREIGN KEY (wsref_Id)
        REFERENCES [dbo].[WSREF](id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
go
