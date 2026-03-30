import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { Lancamento } from '../../models/lancamento.model';

@Injectable({
  providedIn: 'root'
})
export class LancamentoService {
  private http = inject(HttpClient);
  private apiUrl = environment.apiUrl;

  listarPorUsuario(usuarioId: number): Observable<Lancamento[]> {
    return this.http.get<Lancamento[]>(
      `${this.apiUrl}/lancamentos/usuario/${usuarioId}`
    );
  }

  buscarPorId(id: number): Observable<Lancamento> {
    return this.http.get<Lancamento>(`${this.apiUrl}/lancamentos/${id}`);
  }

  criar(lancamento: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/lancamentos`, lancamento);
  }

  atualizar(id: number, lancamento: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/lancamentos/${id}`, lancamento);
  }

  excluir(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/lancamentos/${id}`);
  }
}