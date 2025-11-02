package com.manus.oddsanalyzer.repository;

import com.manus.oddsanalyzer.model.Analise;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnaliseRepository extends JpaRepository<Analise, Long> {
    List<Analise> findByUsuarioId(Long usuarioId);
    List<Analise> findByUsuarioIdAndFavoritoTrue(Long usuarioId);
}
