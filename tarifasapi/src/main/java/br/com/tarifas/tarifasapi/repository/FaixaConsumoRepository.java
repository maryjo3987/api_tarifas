package br.com.tarifas.tarifasapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.tarifas.tarifasapi.domain.entity.FaixaConsumo;

@Repository
public interface FaixaConsumoRepository extends JpaRepository<FaixaConsumo, Long> {

    List<FaixaConsumo> findByTarifaCategoriaId(Long tarifaCategoriaId);
}

