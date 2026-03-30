package com.allan.controlefinanceiro.service;

import com.allan.controlefinanceiro.dto.DashboardResumoDTO;
import com.allan.controlefinanceiro.dto.LancamentoRequestDTO;
import com.allan.controlefinanceiro.dto.LancamentoResponseDTO;
import com.allan.controlefinanceiro.dto.ResumoCategoriaDTO;
import com.allan.controlefinanceiro.entity.Categoria;
import com.allan.controlefinanceiro.entity.Lancamento;
import com.allan.controlefinanceiro.entity.Usuario;
import com.allan.controlefinanceiro.exception.ResourceNotFoundException;
import com.allan.controlefinanceiro.repository.CategoriaRepository;
import com.allan.controlefinanceiro.repository.LancamentoRepository;
import com.allan.controlefinanceiro.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;

    public LancamentoService(LancamentoRepository lancamentoRepository,
                             CategoriaRepository categoriaRepository,
                             UsuarioRepository usuarioRepository) {
        this.lancamentoRepository = lancamentoRepository;
        this.categoriaRepository = categoriaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public LancamentoResponseDTO criarLancamento(LancamentoRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + dto.getCategoriaId()));

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + dto.getUsuarioId()));

        Lancamento lancamento = new Lancamento();
        lancamento.setDescricao(dto.getDescricao());
        lancamento.setValor(dto.getValor());
        lancamento.setData(dto.getData());
        lancamento.setTipo(dto.getTipo());
        lancamento.setCategoria(categoria);
        lancamento.setUsuario(usuario);

        Lancamento lancamentoSalvo = lancamentoRepository.save(lancamento);

        return toResponseDTO(lancamentoSalvo);
    }

    public List<LancamentoResponseDTO> listarLancamentos() {
        return lancamentoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public LancamentoResponseDTO buscarLancamentoPorId(Long id) {
        Lancamento lancamento = lancamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lançamento não encontrado com id: " + id));

        return toResponseDTO(lancamento);
    }

    public LancamentoResponseDTO atualizarLancamento(Long id, LancamentoRequestDTO dto) {
        Lancamento lancamento = lancamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lançamento não encontrado com id: " + id));

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id: " + dto.getCategoriaId()));

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + dto.getUsuarioId()));

        lancamento.setDescricao(dto.getDescricao());
        lancamento.setValor(dto.getValor());
        lancamento.setData(dto.getData());
        lancamento.setTipo(dto.getTipo());
        lancamento.setCategoria(categoria);
        lancamento.setUsuario(usuario);

        Lancamento atualizado = lancamentoRepository.save(lancamento);

        return toResponseDTO(atualizado);
    }

    public void deletarLancamento(Long id) {
        Lancamento lancamento = lancamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lançamento não encontrado com id: " + id));

        lancamentoRepository.delete(lancamento);
    }

    // ✅ MÉTODO CORRETO (mantido apenas UM)
    public List<LancamentoResponseDTO> listarPorUsuario(Long usuarioId) {
        return lancamentoRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private LancamentoResponseDTO toResponseDTO(Lancamento lancamento) {
        return new LancamentoResponseDTO(
                lancamento.getId(),
                lancamento.getDescricao(),
                lancamento.getValor(),
                lancamento.getData(),
                lancamento.getTipo(),
                lancamento.getCategoria().getId(),
                lancamento.getCategoria().getNome(),
                lancamento.getUsuario().getId(),
                lancamento.getUsuario().getNome()
        );
    }

    public DashboardResumoDTO resumoPorUsuario(Long usuarioId) {
        List<Lancamento> lancamentos = lancamentoRepository.findByUsuarioId(usuarioId);

        BigDecimal receitas = BigDecimal.ZERO;
        BigDecimal despesas = BigDecimal.ZERO;

        for (Lancamento l : lancamentos) {
            if (l.getTipo().name().equals("RECEITA")) {
                receitas = receitas.add(l.getValor());
            } else {
                despesas = despesas.add(l.getValor());
            }
        }

        BigDecimal saldo = receitas.subtract(despesas);

        return new DashboardResumoDTO(receitas, despesas, saldo);
    }

    public DashboardResumoDTO resumoPorUsuarioEMesEAno(Long usuarioId, int mes, int ano) {
        List<Lancamento> lancamentos = lancamentoRepository.buscarPorUsuarioEMesEAno(usuarioId, mes, ano);

        BigDecimal receitas = BigDecimal.ZERO;
        BigDecimal despesas = BigDecimal.ZERO;

        for (Lancamento l : lancamentos) {
            if (l.getTipo().name().equals("RECEITA")) {
                receitas = receitas.add(l.getValor());
            } else {
                despesas = despesas.add(l.getValor());
            }
        }

        BigDecimal saldo = receitas.subtract(despesas);

        return new DashboardResumoDTO(receitas, despesas, saldo);
    }

    public List<ResumoCategoriaDTO> resumoPorCategoria(Long usuarioId, int mes, int ano) {
        List<Lancamento> lancamentos = lancamentoRepository.buscarPorUsuarioEMesEAno(usuarioId, mes, ano);

        Map<String, BigDecimal> totais = new HashMap<>();

        for (Lancamento l : lancamentos) {
            if (l.getTipo().name().equals("DESPESA")) {
                String categoria = l.getCategoria().getNome();
                BigDecimal atual = totais.getOrDefault(categoria, BigDecimal.ZERO);
                totais.put(categoria, atual.add(l.getValor()));
            }
        }

        List<ResumoCategoriaDTO> resumo = new ArrayList<>();

        for (Map.Entry<String, BigDecimal> entry : totais.entrySet()) {
            resumo.add(new ResumoCategoriaDTO(entry.getKey(), entry.getValue()));
        }

        return resumo;
    }
}