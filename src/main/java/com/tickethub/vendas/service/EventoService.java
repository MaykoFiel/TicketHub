package com.tickethub.vendas.service;

import com.tickethub.vendas.dto.EventoRelatorioDTO;
import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.model.CategoriaAssento;
import com.tickethub.vendas.model.Evento;
import com.tickethub.vendas.repository.AssentoRepository;
import com.tickethub.vendas.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime; // Usando LocalDateTime para precisão
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private AssentoRepository assentoRepository;

    @Transactional
    public Evento salvarEventoComAssentos(Evento evento, int quantidadePista, BigDecimal precoPista, int quantidadeVip, BigDecimal precoVip) {

        if (evento.getDataHora() == null) {
            throw new RuntimeException("A data do evento é obrigatória!");
        }

        if (evento.getDataHora().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Não é possível cadastrar um evento em uma data que já passou!");
        }

        Evento eventoSalvo = eventoRepository.save(evento);
        List<Assento> assentos = new ArrayList<>();


        for (int i = 1; i <= quantidadePista; i++) {
            assentos.add(criarAssento(eventoSalvo, "P-" + i, CategoriaAssento.PISTA, precoPista));
        }


        for (int i = 1; i <= quantidadeVip; i++) {
            assentos.add(criarAssento(eventoSalvo, "V-" + i, CategoriaAssento.VIP, precoVip));
        }

        assentoRepository.saveAll(assentos);
        return eventoSalvo;
    }

    private Assento criarAssento(Evento evento, String codigo, CategoriaAssento categoria, BigDecimal preco) {
        Assento assento = new Assento();
        assento.setCodigoAssento(codigo);
        assento.setReservado(false);
        assento.setCategoria(categoria);
        assento.setPreco(preco);
        assento.setEvento(evento);
        return assento;
    }

    public List<EventoRelatorioDTO> listarEventosFuturos() {

        List<Evento> futuros = eventoRepository.findByDataHoraAfterOrderByDataHoraAsc(LocalDateTime.now());

        return futuros.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    private EventoRelatorioDTO converterParaDTO(Evento evento) {
        List<Assento> assentos = evento.getAssentos();
        int total = assentos.size();

        long reservados = assentos.stream()
                .filter(Assento::isReservado)
                .count();

        BigDecimal faturamentoReal = assentos.stream()
                .filter(Assento::isReservado)
                .map(Assento::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        BigDecimal faturamentoPotencial = assentos.stream()
                .map(Assento::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        double porcentagem = total > 0 ? (double) reservados / total * 100 : 0.0;

        return new EventoRelatorioDTO(
                evento.getNome(),
                total,
                (int) reservados,
                porcentagem
        );
    }

    public EventoRelatorioDTO gerarRelatorioOcupacao(Long id) {
        Evento evento = buscarPorId(id);
        return converterParaDTO(evento);
    }

    public List<EventoRelatorioDTO> buscarPorNome(String nome) {
        List<Evento> eventosEncontrados = eventoRepository.findByNomeContainingIgnoreCase(nome);

        return eventosEncontrados.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
}