package com.allan.controlefinanceiro.repository;

import com.allan.controlefinanceiro.entity.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

    List<Lancamento> findByUsuarioId(Long usuarioId);

    @Query("SELECT l FROM Lancamento l WHERE l.usuario.id = :usuarioId AND MONTH(l.data) = :mes AND YEAR(l.data) = :ano")
    List<Lancamento> buscarPorUsuarioEMesEAno(@Param("usuarioId") Long usuarioId,
                                              @Param("mes") int mes,
                                              @Param("ano") int ano);
}