import { Component, OnInit, inject } from '@angular/core';
import { CommonModule, CurrencyPipe, DatePipe, NgFor, NgIf } from '@angular/common';
import { RouterLink } from '@angular/router';

import { LancamentoService } from '../../../../core/services/lancamento.service';
import { Lancamento } from '../../../../models/lancamento.model';

@Component({
  selector: 'app-lancamentos-list',
  standalone: true,
  imports: [CommonModule, NgIf, NgFor, CurrencyPipe, DatePipe, RouterLink],
  templateUrl: './lancamentos-list.html',
  styleUrl: './lancamentos-list.css'
})
export class LancamentosListComponent implements OnInit {
  private lancamentoService = inject(LancamentoService);

  lancamentos: Lancamento[] = [];
  carregando = false;
  erro = '';

  usuarioId = 2;

  ngOnInit(): void {
    this.carregarLancamentos();
  }

  carregarLancamentos(): void {
    this.carregando = true;
    this.erro = '';

    this.lancamentoService.listarPorUsuario(this.usuarioId).subscribe({
      next: (resposta) => {
        console.log('Lançamentos recebidos:', resposta);
        this.lancamentos = resposta;
        this.carregando = false;
      },
      error: (erro) => {
        console.error('Erro ao carregar lançamentos:', erro);
        this.erro = 'Erro ao carregar os lançamentos.';
        this.carregando = false;
      }
    });
  }

  excluir(id: number): void {
    const confirmou = window.confirm('Deseja realmente excluir este lançamento?');

    if (!confirmou) {
      return;
    }

    this.lancamentoService.excluir(id).subscribe({
      next: () => {
        this.carregarLancamentos();
      },
      error: () => {
        this.erro = 'Erro ao excluir lançamento.';
      }
    });
  }

  getClasseTipo(tipo: string): string {
    if (tipo === 'RECEITA') {
      return 'tipo-receita';
    }

    if (tipo === 'DESPESA') {
      return 'tipo-despesa';
    }

    return 'tipo-neutro';
  }
}