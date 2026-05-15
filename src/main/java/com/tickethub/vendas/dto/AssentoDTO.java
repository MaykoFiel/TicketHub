package com.tickethub.vendas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssentoDTO {
    private Long id;
    private String codigoAcesso;
    private boolean reservado;
}
