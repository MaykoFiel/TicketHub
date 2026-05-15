package com.tickethub.vendas.service;

import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.repository.AssentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class VendaService {

    @Autowired
    private AssentoRepository assentoRepository;

    public Assento reservarAssento(Long assentoID) {

        Assento assento = assentoRepository.findById(assentoID)
                .orElseThrow(() -> new RuntimeException("Assento não encontardo!"));

        if (assento.getEvento().getDataHora().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Não é possível reservar assrntos para um evento que já aconteceu!");
        }

        if (assento.isReservado()) {
            throw new RuntimeException("Este assento já esta reservado");
        }

        assento.setReservado(true);
        return assentoRepository.save(assento);
    }

       @Transactional
    public Assento cancelarReserva(Long idAssento) {
         Assento assento = assentoRepository.findById(idAssento)
        .orElseThrow(() -> new RuntimeException("Assento não encontrado"));


       if (!assento.isReservado()) {
           throw new RuntimeException("Este assento já está livre!");
       }

       LocalDate agora = LocalDate.now();
       LocalDateTime dataEvento = assento.getEvento().getDataHora();

       Duration diferenca = Duration.between(agora, dataEvento);

       if (diferenca.toHours() < 24) {
           throw new RuntimeException("O cancelamento só é permitido com 24 horas de antecedência!");
       }

           assento.setReservado(false);
       return assentoRepository.save(assento);
    }
}
