
create database notebook;
use notebook;
select * from users;
create table users
(
	id  int identity(1,1),
	name nvarchar(255),
	phoneNumber nvarchar(50),
	primary key(id)
);

insert into users	values	('User 1', '+375290000000'),
							('User 2',  '+375290000000'),
							('User 3',  '+375290000000'),
							('User 4', '+375290000000');