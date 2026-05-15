package com.tickethub.vendas.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EventoRelatorioDTO {

    private String nomeEvento;
    private int totalAssentos;
    private int assentosReservados;
    private double porcentagemOcupacao;


}
