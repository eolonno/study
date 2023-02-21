use CarShop;


CREATE TABLE Car (
  id int,
  brand nvarchar(50),
  cost int
);


select * from car;

go;

create procedure CountCar
 @x nvarchar(50),
  @u int out
as
select @u=count(id) from Car where Car.brand=@x;


insert Car values(3, 'lada',30000 );


select * from Car;