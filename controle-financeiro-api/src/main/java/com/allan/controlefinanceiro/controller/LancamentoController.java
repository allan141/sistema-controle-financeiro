package com.allan.controlefinanceiro.controller;

import com.allan.controlefinanceiro.dto.LancamentoRequestDTO;
import com.allan.controlefinanceiro.dto.LancamentoResponseDTO;
import com.allan.controlefinanceiro.service.LancamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {

    private final LancamentoService lancamentoService;

    public LancamentoController(LancamentoService lancamentoService) {
        this.lancamentoService = lancamentoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LancamentoResponseDTO criarLancamento(@RequestBody @Valid LancamentoRequestDTO dto) {
        return lancamentoService.criarLancamento(dto);
    }

    @GetMapping
    public List<LancamentoResponseDTO> listarLancamentos() {
        return lancamentoService.listarLancamentos();
    }

    @GetMapping("/{id}")
    public LancamentoResponseDTO buscarLancamentoPorId(@PathVariable Long id) {
        return lancamentoService.buscarLancamentoPorId(id);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<LancamentoResponseDTO> listarLancamentosPorUsuario(@PathVariable Long usuarioId) {
        return lancamentoService.listarPorUsuario(usuarioId);
    }

    @PutMapping("/{id}")
    public LancamentoResponseDTO atualizarLancamento(@PathVariable Long id,
                                                     @RequestBody @Valid LancamentoRequestDTO dto) {
        return lancamentoService.atualizarLancamento(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarLancamento(@PathVariable Long id) {
        lancamentoService.deletarLancamento(id);
    }
}