
create table if not exists users(
    userid int primary key ,
    name varchar(50) not null ,
    email varchar(50) not null ,
    password varchar(50),
    city varchar(50),
    salary int default 0,
    price_for_day int

);

create table if not exists books(
    id int auto_increment primary key,
    title varchar(250) not null ,
    about text ,
    author varchar(200),
    language varchar(200),
    available boolean default true,
    book_price int
);

create table if not exists Issued_book(
    issued_book_id INT auto_increment primary key ,
    book_id INT,
    user_id INT,
    issued_date DATE,
    price_total int,
    issue_for_day int,
    submit_Date DATE,
    penalty_amount int default 0,
    returned BOOLEAN DEFAULT FALSE,

    Foreign Key (book_id) REFERENCES books(id),
    FOREIGN KEY (user_id) REFERENCES users(userid)
);