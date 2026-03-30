package com.allan.controlefinanceiro.controller;

import com.allan.controlefinanceiro.dto.DashboardResumoDTO;
import com.allan.controlefinanceiro.dto.ResumoCategoriaDTO;
import com.allan.controlefinanceiro.service.LancamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final LancamentoService lancamentoService;

    public DashboardController(LancamentoService lancamentoService) {
        this.lancamentoService = lancamentoService;
    }

    @GetMapping("/usuario/{usuarioId}")
    public DashboardResumoDTO resumoPorUsuario(@PathVariable Long usuarioId) {
        return lancamentoService.resumoPorUsuario(usuarioId);
    }

    @GetMapping("/usuario/{usuarioId}/resumo")
    public DashboardResumoDTO resumoPorUsuarioEMesEAno(
            @PathVariable Long usuarioId,
            @RequestParam int mes,
            @RequestParam int ano
    ) {
        return lancamentoService.resumoPorUsuarioEMesEAno(usuarioId, mes, ano);
    }

    @GetMapping("/usuario/{usuarioId}/categorias")
    public List<ResumoCategoriaDTO> resumoPorCategoria(
            @PathVariable Long usuarioId,
            @RequestParam int mes,
            @RequestParam int ano
    ) {
        return lancamentoService.resumoPorCategoria(usuarioId, mes, ano);
    }
}