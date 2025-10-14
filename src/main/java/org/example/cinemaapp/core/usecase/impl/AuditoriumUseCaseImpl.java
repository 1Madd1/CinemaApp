package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.repository.AuditoriumRepository;
import org.example.cinemaapp.core.usecase.AuditoriumUseCase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class AuditoriumUseCaseImpl implements AuditoriumUseCase {
    private final AuditoriumRepository auditoriumRepository;

    @Override
    public Auditorium createAuditorium(Auditorium auditorium) {
        return auditoriumRepository.saveAuditorium(auditorium);
    }

    @Override
    public Auditorium updateAuditorium(Auditorium auditorium) {
        return auditoriumRepository.saveAuditorium(auditorium);
    }

    @Override
    public List<Auditorium> findAllAuditoriums() {
        return auditoriumRepository.findAllAuditoriums();
    }

    @Override
    public Optional<Auditorium> findAuditoriumById(UUID auditoriumId) {
        return auditoriumRepository.findById(auditoriumId);
    }

    @Override
    public void deleteAuditorium(UUID id) {
        auditoriumRepository.deleteAuditorium(id);
    }
}
