create extension if not exists pgcrypto;

create table if not exists public.users(
    id UUID not null,
    email text not null,
    username VARCHAR(60) not null,
    first_name VARCHAR(60) not null,
    last_name VARCHAR(60) not null,
    user_role VARCHAR(60) not null,
    password text not null,
    primary key (id)
);

create table if not exists public.cinema(
    id UUID not null,
    name text not null,
    address text not null,
    city text not null,
    phone_number VARCHAR(50) not null,
    email text not null,
    total_auditoriums INTEGER not null,
    primary key (id)
);

create table if not exists public.movie(
    id UUID not null,
    title VARCHAR(50) not null,
    description text not null,
    release_date DATE not null,
    duration_in_min INTEGER not null,
    poster_url text not null,
    primary key (id)
);

create table if not exists public.movie_genres (
    movie_id UUID not null,
    genres VARCHAR(50) not null,
    primary key (movie_id, genres),
    foreign key (movie_id) references public.movie (id) on delete cascade
);

create table if not exists public.auditorium(
    id UUID not null,
    name VARCHAR(100) not null,
    total_seats INTEGER not null,
    cinema_id UUID not null,
    primary key (id),
    foreign key (cinema_id) references public.cinema (id) on delete cascade
);

create table if not exists public.seat(
    id UUID not null,
    row_label VARCHAR(10) not null,
    seat_type text not null,
    seat_number INTEGER not null,
    auditorium_id UUID not null,
    primary key (id),
    foreign key (auditorium_id) references public.auditorium (id) on delete cascade
);

create table if not exists public.showtime (
    id UUID not null,
    movie_id UUID not null,
    auditorium_id UUID not null,
    start_time TIMESTAMP not null,
    end_time TIMESTAMP not null,
    price DECIMAL not null,
    currency VARCHAR(3) not null,
    foreign key (movie_id) REFERENCES public.movie(id),
    foreign key (auditorium_id) REFERENCES public.auditorium(id)
);

insert into public.cinema (id, name, address, city, phone_number, email, total_auditoriums) values ('6f6e141e-7e31-4203-be6f-dfdef0edc2bf', 'Cinema1', 'Address1', 'City1', 'PhoneNumber1', 'Email1', 3);
insert into public.cinema (id, name, address, city, phone_number, email, total_auditoriums) values ('90c920e1-721b-4ea2-8f85-eda5742dafc0', 'Cinema2', 'Address2', 'City2', 'PhoneNumber2', 'Email2', 2);
insert into public.cinema (id, name, address, city, phone_number, email, total_auditoriums) values ('3d53d24d-2572-44ae-9d97-a199d116e1bd', 'Cinema3', 'Address3', 'City3', 'PhoneNumber3', 'Email3', 3);

insert into public.movie (id, title, description, release_date, duration_in_min, poster_url) values ('0dd77a39-edfa-4363-b392-0fcb41ce4e8b', 'Movie1', 'Description1', '2023-11-13', 123, 'Poster url1');
insert into public.movie (id, title, description, release_date, duration_in_min, poster_url) values ('83674366-f708-417d-ac08-4bf334ae2b15', 'Movie2', 'Description2', '2020-07-03', 134, 'Poster url2');
insert into public.movie (id, title, description, release_date, duration_in_min, poster_url) values ('79358670-1308-45e2-8e69-6935544f3479', 'Movie3', 'Description3', '2022-08-23', 109, 'Poster url3');

insert into public.movie_genres (movie_id, genres) values ('0dd77a39-edfa-4363-b392-0fcb41ce4e8b', 'ROMANCE');
insert into public.movie_genres (movie_id, genres) values ('0dd77a39-edfa-4363-b392-0fcb41ce4e8b', 'TRAGEDY');
insert into public.movie_genres (movie_id, genres) values ('83674366-f708-417d-ac08-4bf334ae2b15', 'ACTION');
insert into public.movie_genres (movie_id, genres) values ('83674366-f708-417d-ac08-4bf334ae2b15', 'COMEDY');
insert into public.movie_genres (movie_id, genres) values ('83674366-f708-417d-ac08-4bf334ae2b15', 'SCIFI');
insert into public.movie_genres (movie_id, genres) values ('79358670-1308-45e2-8e69-6935544f3479', 'HORROR');

insert into public.auditorium (id, name, total_seats, cinema_id) values ('68e06cc0-0ef7-416d-aeef-e7845d47d8bc', 'C1Auditorium1', 35, '6f6e141e-7e31-4203-be6f-dfdef0edc2bf');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('9b11dede-83c0-465f-a336-98901de2bcdb', 'C1Auditorium2', 30, '6f6e141e-7e31-4203-be6f-dfdef0edc2bf');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('76038310-e39b-4ca6-ac4e-c02514c3c8f0', 'C1Auditorium3', 25, '6f6e141e-7e31-4203-be6f-dfdef0edc2bf');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('93e4dd4c-eed0-47e5-84d1-47323b929379', 'C2Auditorium1', 40, '90c920e1-721b-4ea2-8f85-eda5742dafc0');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('083f2da7-ed5f-4ba3-ae3c-6834d9ad395e', 'C2Auditorium2', 48, '90c920e1-721b-4ea2-8f85-eda5742dafc0');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('3853f524-7ea0-4fd2-960e-bc58680add26', 'C3Auditorium1', 22, '3d53d24d-2572-44ae-9d97-a199d116e1bd');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('9cb20a87-dd56-4987-8e0b-7c670a0e558b', 'C3Auditorium2', 28, '3d53d24d-2572-44ae-9d97-a199d116e1bd');
insert into public.auditorium (id, name, total_seats, cinema_id) values ('82b9c04f-1581-4a7a-b201-ab48824a9b2f', 'C3Auditorium3', 30, '3d53d24d-2572-44ae-9d97-a199d116e1bd');

-- C1Auditorium1
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '68e06cc0-0ef7-416d-aeef-e7845d47d8bc', '2025-10-20 15:00:00', '2025-10-20 17:03:00', 450.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '68e06cc0-0ef7-416d-aeef-e7845d47d8bc', '2025-10-21 18:00:00', '2025-10-21 20:14:00', 620.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '68e06cc0-0ef7-416d-aeef-e7845d47d8bc', '2025-10-22 20:30:00', '2025-10-22 22:19:00', 550.00, 'RSD');

-- C1Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '9b11dede-83c0-465f-a336-98901de2bcdb', '2025-11-01 14:00:00', '2025-11-01 16:03:00', 500.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '9b11dede-83c0-465f-a336-98901de2bcdb', '2025-11-02 17:30:00', '2025-11-02 19:44:00', 890.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '9b11dede-83c0-465f-a336-98901de2bcdb', '2025-11-03 20:00:00', '2025-11-03 21:49:00', 600.00, 'RSD');

-- C1Auditorium3
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '76038310-e39b-4ca6-ac4e-c02514c3c8f0', '2025-10-25 13:30:00', '2025-10-25 15:33:00', 750.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '76038310-e39b-4ca6-ac4e-c02514c3c8f0', '2025-10-26 17:00:00', '2025-10-26 19:14:00', 940.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '76038310-e39b-4ca6-ac4e-c02514c3c8f0', '2025-10-27 19:00:00', '2025-10-27 20:49:00', 580.00, 'RSD');

-- C2Auditorium1
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '93e4dd4c-eed0-47e5-84d1-47323b929379', '2025-11-05 15:00:00', '2025-11-05 17:03:00', 400.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '93e4dd4c-eed0-47e5-84d1-47323b929379', '2025-11-06 18:00:00', '2025-11-06 20:14:00', 700.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '93e4dd4c-eed0-47e5-84d1-47323b929379', '2025-11-07 20:30:00', '2025-11-07 22:19:00', 670.00, 'RSD');

-- C2Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e', '2025-12-03 15:00:00', '2025-12-03 17:03:00', 400.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e', '2025-12-04 18:00:00', '2025-12-04 20:14:00', 820.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e', '2025-12-05 21:00:00', '2025-12-05 22:49:00', 560.00, 'RSD');

-- C3Auditorium1
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '3853f524-7ea0-4fd2-960e-bc58680add26', '2025-10-29 14:00:00', '2025-10-29 16:03:00', 480.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '3853f524-7ea0-4fd2-960e-bc58680add26', '2025-10-30 17:30:00', '2025-10-30 19:44:00', 790.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '3853f524-7ea0-4fd2-960e-bc58680add26', '2025-10-31 20:00:00', '2025-10-31 21:49:00', 910.00, 'RSD');

-- C3Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '9cb20a87-dd56-4987-8e0b-7c670a0e558b', '2025-11-10 15:00:00', '2025-11-10 17:03:00', 650.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '9cb20a87-dd56-4987-8e0b-7c670a0e558b', '2025-11-11 18:00:00', '2025-11-11 20:14:00', 990.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '9cb20a87-dd56-4987-8e0b-7c670a0e558b', '2025-11-12 21:00:00', '2025-11-12 22:49:00', 740.00, 'RSD');

-- C3Auditorium3
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '82b9c04f-1581-4a7a-b201-ab48824a9b2f', '2025-11-15 13:00:00', '2025-11-15 15:03:00', 890.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '82b9c04f-1581-4a7a-b201-ab48824a9b2f', '2025-11-16 16:00:00', '2025-11-16 18:14:00', 870.00, 'RSD');
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '82b9c04f-1581-4a7a-b201-ab48824a9b2f', '2025-11-17 19:00:00', '2025-11-17 20:49:00', 560.00, 'RSD');

-- Movie1 (123 min), Movie2 (134 min), Movie3 (109 min)
-- Existing first entry already provided, so continuing from there

-- C1Auditorium1 (Movie2 & Movie3)
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '68e06cc0-0ef7-416d-aeef-e7845d47d8bc',
        '2025-12-03 18:00:00', '2025-12-03 20:14:00', 750.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '68e06cc0-0ef7-416d-aeef-e7845d47d8bc',
        '2025-12-03 21:00:00', '2025-12-03 22:49:00', 600.00, 'RSD');


-- C1Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '9b11dede-83c0-465f-a336-98901de2bcdb',
        '2025-12-04 14:00:00', '2025-12-04 16:03:00', 450.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '9b11dede-83c0-465f-a336-98901de2bcdb',
        '2025-12-04 17:00:00', '2025-12-04 19:14:00', 920.00, 'RSD');


-- C1Auditorium3
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '76038310-e39b-4ca6-ac4e-c02514c3c8f0',
        '2025-12-05 13:30:00', '2025-12-05 15:19:00', 480.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '76038310-e39b-4ca6-ac4e-c02514c3c8f0',
        '2025-12-05 16:00:00', '2025-12-05 18:03:00', 870.00, 'RSD');


-- C2Auditorium1
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '93e4dd4c-eed0-47e5-84d1-47323b929379',
        '2025-12-06 14:00:00', '2025-12-06 16:14:00', 980.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '93e4dd4c-eed0-47e5-84d1-47323b929379',
        '2025-12-06 17:00:00', '2025-12-06 18:49:00', 630.00, 'RSD');


-- C2Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e',
        '2025-12-07 13:00:00', '2025-12-07 15:03:00', 780.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e',
        '2025-12-07 16:00:00', '2025-12-07 18:14:00', 990.00, 'RSD');


-- C3Auditorium1
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '3853f524-7ea0-4fd2-960e-bc58680add26',
        '2025-12-08 13:00:00', '2025-12-08 14:49:00', 540.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '3853f524-7ea0-4fd2-960e-bc58680add26',
        '2025-12-08 15:00:00', '2025-12-08 17:03:00', 700.00, 'RSD');


-- C3Auditorium2
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '9cb20a87-dd56-4987-8e0b-7c670a0e558b',
        '2025-12-09 14:00:00', '2025-12-09 16:14:00', 890.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '79358670-1308-45e2-8e69-6935544f3479', '9cb20a87-dd56-4987-8e0b-7c670a0e558b',
        '2025-12-09 17:00:00', '2025-12-09 18:49:00', 420.00, 'RSD');


-- C3Auditorium3
insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '0dd77a39-edfa-4363-b392-0fcb41ce4e8b', '82b9c04f-1581-4a7a-b201-ab48824a9b2f',
        '2025-12-10 14:00:00', '2025-12-10 16:03:00', 830.00, 'RSD');

insert into public.showtime (id, movie_id, auditorium_id, start_time, end_time, price, currency)
values (gen_random_uuid(), '83674366-f708-417d-ac08-4bf334ae2b15', '82b9c04f-1581-4a7a-b201-ab48824a9b2f',
        '2025-12-10 17:00:00', '2025-12-10 19:14:00', 470.00, 'RSD');



-- Auditorium: C1Auditorium1 (35 seats)
-- 4 rows: A-D, last with 5 seats
DO $$
DECLARE
    auditorium_id UUID := '68e06cc0-0ef7-416d-aeef-e7845d47d8bc';
    total_seats INT := 35;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C1Auditorium2 (30 seats)
DO $$
DECLARE
    auditorium_id UUID := '9b11dede-83c0-465f-a336-98901de2bcdb';
    total_seats INT := 30;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C1Auditorium3 (25 seats)
DO $$
DECLARE
    auditorium_id UUID := '76038310-e39b-4ca6-ac4e-c02514c3c8f0';
    total_seats INT := 25;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C2Auditorium1 (40 seats)
DO $$
DECLARE
    auditorium_id UUID := '93e4dd4c-eed0-47e5-84d1-47323b929379';
    total_seats INT := 40;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
BEGIN
    FOR row_index IN 0..3 LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C2Auditorium2 (48 seats)
DO $$
DECLARE
    auditorium_id UUID := '083f2da7-ed5f-4ba3-ae3c-6834d9ad395e';
    total_seats INT := 48;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C3Auditorium1 (22 seats)
DO $$
DECLARE
    auditorium_id UUID := '3853f524-7ea0-4fd2-960e-bc58680add26';
    total_seats INT := 22;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C3Auditorium2 (28 seats)
DO $$
DECLARE
    auditorium_id UUID := '9cb20a87-dd56-4987-8e0b-7c670a0e558b';
    total_seats INT := 28;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;

-- Auditorium: C3Auditorium3 (30 seats)
DO $$
DECLARE
    auditorium_id UUID := '82b9c04f-1581-4a7a-b201-ab48824a9b2f';
    total_seats INT := 30;
    seat_per_row INT := 10;
    row_label CHAR;
    seat_number INT;
    seat_counter INT := 0;
BEGIN
    FOR row_index IN 0..(CEIL(total_seats::DECIMAL / seat_per_row) - 1) LOOP
        row_label := CHR(65 + row_index);
        FOR seat_number IN 1..seat_per_row LOOP
            seat_counter := seat_counter + 1;
            EXIT WHEN seat_counter > total_seats;
            INSERT INTO public.seat (id, row_label, seat_type, seat_number, auditorium_id)
            VALUES (gen_random_uuid(), row_label, 'REGULAR', seat_number, auditorium_id);
        END LOOP;
    END LOOP;
END $$;
