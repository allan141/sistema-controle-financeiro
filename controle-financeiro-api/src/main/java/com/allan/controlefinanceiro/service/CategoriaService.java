package com.allan.controlefinanceiro.service;

import com.allan.controlefinanceiro.dto.CategoriaRequestDTO;
import com.allan.controlefinanceiro.dto.CategoriaResponseDTO;
import com.allan.controlefinanceiro.entity.Categoria;
import com.allan.controlefinanceiro.exception.ResourceNotFoundException;
import com.allan.controlefinanceiro.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponseDTO criarCategoria(CategoriaRequestDTO dto) {
        if (categoriaRepository.existsByNome(dto.getNome())) {
            throw new RuntimeException("Categoria já cadastrada.");
        }

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        Categoria categoriaSalva = categoriaRepository.save(categoria);

        return new CategoriaResponseDTO(
                categoriaSalva.getId(),
                categoriaSalva.getNome(),
                categoriaSalva.getDescricao()
        );
    }

    public List<CategoriaResponseDTO> listarCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoria -> new CategoriaResponseDTO(
                        categoria.getId(),
                        categoria.getNome(),
                        categoria.getDescricao()
                ))
                .toList();
    }

    public CategoriaResponseDTO buscarCategoriaPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));

        return new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }

    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));

        if (!categoria.getNome().equals(dto.getNome()) && categoriaRepository.existsByNome(dto.getNome())) {
            throw new RuntimeException("Categoria já cadastrada.");
        }

        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        Categoria categoriaAtualizada = categoriaRepository.save(categoria);

        return new CategoriaResponseDTO(
                categoriaAtualizada.getId(),
                categoriaAtualizada.getNome(),
                categoriaAtualizada.getDescricao()
        );
    }

    public void deletarCategoria(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + id));

        categoriaRepository.delete(categoria);
    }
}