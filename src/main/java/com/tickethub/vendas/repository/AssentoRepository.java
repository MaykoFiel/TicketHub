package com.tickethub.vendas.repository;

import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssentoRepository extends JpaRepository<Assento, Long> {

    List<Assento> findByEventoId(Long eventoId);
}
