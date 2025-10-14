package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.mapper.AuditoriumMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.AuditoriumJpaRepository;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.repository.AuditoriumRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Builder
public class AuditoriumRepositoryImpl implements AuditoriumRepository {
    private AuditoriumJpaRepository auditoriumJpaRepository;

    @Override
    public List<Auditorium> findAllAuditoriums() {
        return AuditoriumMapperDB.INSTANCE.auditoriumDaoListToAuditoriumList(auditoriumJpaRepository.findAll());
    }

    @Override
    public Optional<Auditorium> findById(UUID auditoriumId) {
        Auditorium auditorium = AuditoriumMapperDB.INSTANCE.auditoriumDaoToAuditorium(auditoriumJpaRepository.findById(auditoriumId).orElse(null));
        return Optional.ofNullable(auditorium);
    }

    @Override
    public Auditorium saveAuditorium(Auditorium auditorium) {
        AuditoriumDao auditoriumDao = AuditoriumMapperDB.INSTANCE.auditoriumToAuditoriumDao(auditorium);
        return AuditoriumMapperDB.INSTANCE.auditoriumDaoToAuditorium(auditoriumJpaRepository.save(auditoriumDao));
    }

    @Override
    public void deleteAuditorium(UUID id) {
        auditoriumJpaRepository.deleteById(id);
    }
}
