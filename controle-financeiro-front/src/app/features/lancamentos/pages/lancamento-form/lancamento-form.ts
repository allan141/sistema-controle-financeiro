import { Component, OnInit, inject } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

import { LancamentoService } from '../../../../core/services/lancamento.service';
import { CategoriaService } from '../../../../core/services/categoria.service';
import { Categoria } from '../../../../models/categoria.model';

@Component({
  selector: 'app-lancamento-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, NgIf, NgFor, RouterLink],
  templateUrl: './lancamento-form.html',
  styleUrl: './lancamento-form.css'
})
export class LancamentoFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private lancamentoService = inject(LancamentoService);
  private categoriaService = inject(CategoriaService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  categorias: Categoria[] = [];
  carregando = false;
  carregandoCategorias = false;
  erro = '';

  modoEdicao = false;
  lancamentoId: number | null = null;

  form = this.fb.group({
    descricao: ['', [Validators.required, Validators.minLength(3)]],
    valor: [0, [Validators.required, Validators.min(0.01)]],
    tipo: ['RECEITA', Validators.required],
    data: ['', Validators.required],
    categoriaId: [0, [Validators.required, Validators.min(1)]],
    usuarioId: [2, Validators.required]
  });

  ngOnInit(): void {
    this.carregarCategorias();

    const idParam = this.route.snapshot.paramMap.get('id');

    if (idParam) {
      this.modoEdicao = true;
      this.lancamentoId = Number(idParam);
      this.carregarLancamento(this.lancamentoId);
    }
  }

  carregarCategorias(): void {
    this.carregandoCategorias = true;
    this.erro = '';

    this.categoriaService.listar().subscribe({
      next: (resposta) => {
        console.log('Categorias recebidas:', resposta);
        this.categorias = resposta;
        this.carregandoCategorias = false;
      },
      error: (erro) => {
        console.error('Erro ao carregar categorias:', erro);
        this.erro = 'Erro ao carregar categorias.';
        this.carregandoCategorias = false;
      }
    });
  }

  carregarLancamento(id: number): void {
    this.carregando = true;
    this.erro = '';

    this.lancamentoService.buscarPorId(id).subscribe({
      next: (lancamento) => {
        this.form.patchValue({
          descricao: lancamento.descricao,
          valor: lancamento.valor,
          tipo: lancamento.tipo,
          data: lancamento.data,
          categoriaId: lancamento.categoriaId,
          usuarioId: lancamento.usuarioId
        });

        this.carregando = false;
      },
      error: () => {
        this.erro = 'Erro ao carregar o lançamento para edição.';
        this.carregando = false;
      }
    });
  }

  salvar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.carregando = true;
    this.erro = '';

    const payload = {
      descricao: this.form.value.descricao,
      valor: this.form.value.valor,
      tipo: this.form.value.tipo,
      data: this.form.value.data,
      categoriaId: this.form.value.categoriaId,
      usuarioId: this.form.value.usuarioId
    };

    const requisicao = this.modoEdicao && this.lancamentoId
      ? this.lancamentoService.atualizar(this.lancamentoId, payload)
      : this.lancamentoService.criar(payload);

    requisicao.subscribe({
      next: () => {
        this.router.navigate(['/lancamentos']);
      },
      error: (erro) => {
        console.error('Erro ao salvar lançamento:', erro);
        this.erro = this.modoEdicao
          ? 'Erro ao atualizar lançamento.'
          : 'Erro ao salvar lançamento.';
        this.carregando = false;
      }
    });
  }

  campoInvalido(nomeCampo: string): boolean {
    const campo = this.form.get(nomeCampo);
    return !!campo && campo.invalid && campo.touched;
  }
}