package com.tickethub.vendas.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErroRespostaDTO {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private String caminho;
}
