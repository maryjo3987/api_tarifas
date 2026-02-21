package br.com.tarifas.tarifasapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.tarifas.tarifasapi.domain.entity.TabelaTarifaria;

public interface TabelaTarifariaRepository extends JpaRepository<TabelaTarifaria, Long> {

    Optional<TabelaTarifaria> findTopByOrderByDataVigenciaDesc();

}


