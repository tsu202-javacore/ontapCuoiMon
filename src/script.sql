create database if not exists db_student_management;
use db_student_management;

create table students (
                          student_id int primary key auto_increment,
                          full_name varchar(150) not null,
                          birth_date date not null ,
                          email varchar(100) not null unique ,
                          address varchar(255) not null ,
                          major varchar(50) not null ,
                          gpa double not null
);

insert into students values
                         (null, "Quoc Tuan", "1999-12-22", "tuan@gmail.com", "Nha trang", "IT", 3),
                         (null, "Quoc Bao", "2001-10-22", "bao@gmail.com", "Nha trang", "IT", 3),
                         (null, "Khanh Hung", "1995-12-12", "hung@gmail.com", "HCM", "QTKD", 3);

delimiter //
create procedure get_all_student()
begin
select *
from students;
end //
delimiter ;

delimiter //
create procedure create_student(new_name varchar(150), new_date date, new_email varchar(100), new_add varchar(255), new_major varchar(50), new_gpa double)
begin
insert into students values (null, new_name, new_date, new_email, new_add, new_major, new_gpa);
end //
delimiter ;

delimiter //
create procedure find_student(id_search int)
begin
SELECT *
from students
where student_id = id_search;
end //
delimiter ;


delimiter //
create procedure update_student(id_search int, new_name varchar(150), new_date date, new_email varchar(100), new_add varchar(255), new_major varchar(50), new_gpa double)
begin
update students
set full_name = new_name, birth_date = new_date, email = new_email, address = new_add, major = new_major, gpa = new_gpa
where student_id = id_search;
end //
delimiter ;