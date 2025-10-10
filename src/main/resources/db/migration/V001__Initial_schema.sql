create table if not exists public.user(
    id UUID not null,
    email text not null,
    first_name VARCHAR(60) not null,
    last_name VARCHAR(60) not null,
    password text not null,
    primary key (id)
);

create table if not exists public.movie(
    id UUID not null,
    movie_name VARCHAR(50) not null,
    movie_description text not null,
    movie_release_date DATE not null,
    movie_duration_in_min INTEGER not null,
    primary key (id)
);

CREATE TABLE IF NOT EXISTS public.movie_genres (
    movie_id UUID not null,
    genre VARCHAR(50) not null,
    primary key (movie_id, genre),
    constraint fk_movie_genres_movie foreign key (movie_id) references movie (id) on delete cascade
);