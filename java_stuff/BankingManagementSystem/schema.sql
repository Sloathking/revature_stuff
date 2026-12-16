create database if not exists banking_db;
use banking_db;

drop table if exists transactions, accounts, customers;

create table if not exists customers (
	customer_id		int auto_increment primary key,
    customer_name 	varchar(100) not null,
    email			varchar(100) unique,
    phone			varchar(15) not null
);

create table if not exists accounts (
	account_number	bigint auto_increment primary key,
    customer_id		int not null,
    account_type	varchar(20) not null,
    balance			decimal(12,2) not null default 0.0,
    created_date	date not null default (current_date),
    foreign key (customer_id) references customers(customer_id)
);

create table if not exists transactions (
	transaction_id		int auto_increment primary key,
    account_number		bigint not null,
    transaction_type	varchar(20) not null,
    amount				decimal(12,2) not null,
    transaction_ref		varchar(50) not null,
    transaction_date	timestamp not null default current_timestamp,
    check (transaction_type in('DEPOSIT', 'WITHDRAWAL', 'TRANSFER'))
);

select * from transactions;