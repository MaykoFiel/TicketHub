package com.tickethub.vendas.dto;

import com.tickethub.vendas.model.Evento;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class EventoRequestDTO {

    private Evento evento;
    private int quantidadePista;
    private int quantidadeVip;
    private BigDecimal precoVip;
    private BigDecimal precoPista;



}
