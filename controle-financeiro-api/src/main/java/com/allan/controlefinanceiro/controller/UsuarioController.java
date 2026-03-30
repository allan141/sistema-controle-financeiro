package com.allan.controlefinanceiro.controller;

import com.allan.controlefinanceiro.dto.UsuarioRequestDTO;
import com.allan.controlefinanceiro.dto.UsuarioResponseDTO;
import com.allan.controlefinanceiro.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public UsuarioResponseDTO cadastrar(@RequestBody @Valid UsuarioRequestDTO usuarioRequestDTO) {
        return usuarioService.salvar(usuarioRequestDTO);
    }

    @GetMapping
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    } 

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        usuarioService.deletar(id);
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO atualizar(@PathVariable Long id,
                                        @RequestBody @Valid UsuarioRequestDTO usuarioRequestDTO) {
        return usuarioService.atualizar(id, usuarioRequestDTO);
    }

}