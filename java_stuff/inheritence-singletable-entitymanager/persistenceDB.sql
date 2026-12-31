create database if not exists persistenceDB;
use persistenceDB;

select * from person_joined;
select * from employee_joined;
select * from student_joined;

drop table if exists person_default;