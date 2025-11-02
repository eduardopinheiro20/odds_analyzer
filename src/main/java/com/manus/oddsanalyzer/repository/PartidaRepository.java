package com.manus.oddsanalyzer.repository;

import com.manus.oddsanalyzer.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
}
