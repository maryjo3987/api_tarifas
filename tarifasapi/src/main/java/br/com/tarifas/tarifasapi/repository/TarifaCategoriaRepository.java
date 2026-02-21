package br.com.tarifas.tarifasapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.tarifas.tarifasapi.domain.entity.TarifaCategoria;

@Repository
public interface TarifaCategoriaRepository extends JpaRepository<TarifaCategoria, Long> {

}


