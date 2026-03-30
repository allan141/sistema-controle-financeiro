import { Component, OnInit, inject } from '@angular/core';
import { CommonModule, CurrencyPipe, NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { DashboardService } from '../../../../core/services/dashboard.service';
import { DashboardResumo } from '../../../../models/dashboard-resumo.model';
import { ResumoCategoria } from '../../../../models/resumo-categoria.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, NgIf, NgFor, CurrencyPipe, FormsModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {
  private dashboardService = inject(DashboardService);

  resumo: DashboardResumo = {
    totalReceitas: 0,
    totalDespesas: 0,
    saldo: 0
  };

  categorias: ResumoCategoria[] = [];

  carregando = false;
  erro = '';

  usuarioId = 2;
  mes = 3;
  ano = 2026;

  meses = [
    { valor: 1, nome: 'Janeiro' },
    { valor: 2, nome: 'Fevereiro' },
    { valor: 3, nome: 'Março' },
    { valor: 4, nome: 'Abril' },
    { valor: 5, nome: 'Maio' },
    { valor: 6, nome: 'Junho' },
    { valor: 7, nome: 'Julho' },
    { valor: 8, nome: 'Agosto' },
    { valor: 9, nome: 'Setembro' },
    { valor: 10, nome: 'Outubro' },
    { valor: 11, nome: 'Novembro' },
    { valor: 12, nome: 'Dezembro' }
  ];

  anos = [2024, 2025, 2026, 2027];

  ngOnInit(): void {
    this.carregarDashboard();
  }

  carregarDashboard(): void {
    this.carregando = true;
    this.erro = '';

    this.dashboardService.getResumoMensal(this.usuarioId, this.mes, this.ano).subscribe({
      next: (resposta) => {
        this.resumo = resposta;
      },
      error: () => {
        this.erro = 'Erro ao carregar o resumo financeiro.';
        this.carregando = false;
      }
    });

    this.dashboardService.getResumoPorCategoria(this.usuarioId, this.mes, this.ano).subscribe({
      next: (resposta) => {
        this.categorias = resposta;
        this.carregando = false;
      },
      error: () => {
        this.erro = 'Erro ao carregar o resumo por categoria.';
        this.carregando = false;
      }
    });
  }

  aplicarFiltro(): void {
    this.carregarDashboard();
  }
}