create table if not exists public.user(
    id UUID not null,
    email text not null,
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

CREATE TABLE IF NOT EXISTS public.movie_genres (
    movie_id UUID not null,
    genre VARCHAR(50) not null,
    primary key (movie_id, genre),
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