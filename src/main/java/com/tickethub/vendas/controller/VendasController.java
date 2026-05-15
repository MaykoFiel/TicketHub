package com.tickethub.vendas.controller;


import com.tickethub.vendas.model.Assento;
import com.tickethub.vendas.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vendas")
public class VendasController {

    @Autowired
    private VendaService vendaService;

    @PostMapping("/reservar/{id}")
    public Assento reservarAssento(@PathVariable("id")Long idAssento ){
        return vendaService.reservarAssento(idAssento);

    }

    @DeleteMapping("/cancelar/{idAssento}")
    public ResponseEntity<String> cancelarAssento(@PathVariable("idAssento")Long idAssento){

        Assento assento = vendaService.cancelarReserva(idAssento);
        String mensagem = "Reserva cancelado com sucesso! O assento " + assento.getCodigoAssento() + " está livre novamente.";

        return ResponseEntity.ok(mensagem);

    }
}
