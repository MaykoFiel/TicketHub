package com.tickethub.vendas.repository;

import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByNomeContainingIgnoreCase(String nome);

    List<Evento> findByDataHoraAfterOrderByDataHoraAsc(LocalDateTime data);

}
