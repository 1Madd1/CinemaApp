package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.ShowtimeDao;
import org.example.cinemaapp.adapters.persistance.mapper.ShowtimeMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.ShowtimeJpaRepository;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.repository.ShowtimeRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Builder
public class ShowtimeRepositoryImpl implements ShowtimeRepository {
    private ShowtimeJpaRepository showtimeJpaRepository;

    @Override
    public List<Showtime> findAllShowtimes() {
        return ShowtimeMapperDB.INSTANCE.showtimeDaoListToShowtimeList(showtimeJpaRepository.findAll());
    }

    @Override
    public Optional<Showtime> findById(UUID showtimeId) {
        Showtime showtime = ShowtimeMapperDB.INSTANCE.showtimeDaoToShowtime(showtimeJpaRepository.findById(showtimeId).orElse(null));
        return Optional.ofNullable(showtime);
    }

    @Override
    public Showtime saveShowtime(Showtime showtime) {
        ShowtimeDao showtimeDao = ShowtimeMapperDB.INSTANCE.showtimeToShowtimeDao(showtime);
        return ShowtimeMapperDB.INSTANCE.showtimeDaoToShowtime(showtimeJpaRepository.save(showtimeDao));
    }

    @Override
    public void deleteShowtime(UUID id) {
        showtimeJpaRepository.deleteById(id);
    }
}
