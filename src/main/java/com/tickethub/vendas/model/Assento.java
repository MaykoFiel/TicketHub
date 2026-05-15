package com.tickethub.vendas.model;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class Assento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String codigoAssento;
    private boolean reservado = false;

    @Enumerated(EnumType.STRING)
    private CategoriaAssento categoria;

    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Evento evento;
}
