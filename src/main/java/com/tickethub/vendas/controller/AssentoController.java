package com.tickethub.vendas.controller;

import com.tickethub.vendas.dto.AssentoDTO;
import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.repository.AssentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/assentos")
public class AssentoController {

    @Autowired
    private AssentoRepository assentoRepository;

    @GetMapping("/evento/{eventoId}")
    public List<AssentoDTO> listarPorEvento (@PathVariable("eventoId") Long eventoId) {

        List<Assento> assentos = assentoRepository.findByEventoId(eventoId);

        return assentos.stream()
                .map(assento -> new AssentoDTO(
                        assento.getId(),
                        assento.getCodigoAssento(),
                        assento.isReservado()
                ))
                .collect(Collectors.toList());
    }
}
