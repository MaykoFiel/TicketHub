package com.tickethub.vendas.controller;

import com.tickethub.vendas.dto.EventoRelatorioDTO;
import com.tickethub.vendas.dto.EventoRequestDTO;
import com.tickethub.vendas.model.Evento;
import com.tickethub.vendas.repository.EventoRepository;
import com.tickethub.vendas.service.EventoService;
import com.tickethub.vendas.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventosController {


    @Autowired
    private EventoService eventoService;

    @Autowired
    private VendaService vendaService;

    @GetMapping("/proximos/lista")
    public ResponseEntity<List<EventoRelatorioDTO>> listarFuturos() {
        return ResponseEntity.ok(eventoService.listarEventosFuturos());
    }

    @PostMapping
    public ResponseEntity<Evento> criar(@RequestBody EventoRequestDTO request) {
        Evento novoEvento = eventoService.salvarEventoComAssentos(
             request.getEvento(),
             request.getQuantidadePista(),
             request.getPrecoPista(),
             request.getQuantidadeVip(),
             request.getPrecoVip()
        );

        return ResponseEntity.ok(novoEvento);
    }

    @GetMapping
    public ResponseEntity<List<Evento>> listar() {
        List<Evento> eventos = eventoService.listarTodos();
        return ResponseEntity.ok(eventos);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscar(@PathVariable ("id") Long id) {
        Evento evento = eventoService.buscarPorId(id);
        return ResponseEntity.ok(evento);

    }

@GetMapping("/relatorio/{id}")
    public ResponseEntity<EventoRelatorioDTO> obterRelatorio(@PathVariable ("id") Long id){
        EventoRelatorioDTO relatorio = eventoService.gerarRelatorioOcupacao(id);
        return ResponseEntity.ok(relatorio);
 }

 @GetMapping("/buscar")
    public ResponseEntity<List<EventoRelatorioDTO>> buscarPorNome(@RequestParam ("nome") String nome) {
        List<EventoRelatorioDTO> resultados = eventoService.buscarPorNome(nome);
        return ResponseEntity.ok(resultados);
 }

 @GetMapping("/proximos")
    public ResponseEntity<List<EventoRelatorioDTO>> listarproximos() {
      List<EventoRelatorioDTO> proximos = eventoService.listarEventosFuturos();
      return ResponseEntity.ok(proximos);
 }

    @PutMapping("/reservas/cancelar/{idAssento}")
    public ResponseEntity<String> cancelarReserva(@PathVariable Long idAssento) {
        vendaService.cancelarReserva(idAssento);
        return ResponseEntity.ok("Reserva cancelada com sucesso! O assento está livre novamente.");
    }

}
