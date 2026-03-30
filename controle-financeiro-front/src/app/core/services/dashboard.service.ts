import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { DashboardResumo } from '../../models/dashboard-resumo.model';
import { ResumoCategoria } from '../../models/resumo-categoria.model';

@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  private http = inject(HttpClient);
  private apiUrl = environment.apiUrl;

  getResumoUsuario(usuarioId: number): Observable<DashboardResumo> {
    return this.http.get<DashboardResumo>(
      `${this.apiUrl}/dashboard/usuario/${usuarioId}`
    );
  }

  getResumoMensal(usuarioId: number, mes: number, ano: number): Observable<DashboardResumo> {
    return this.http.get<DashboardResumo>(
      `${this.apiUrl}/dashboard/usuario/${usuarioId}/resumo?mes=${mes}&ano=${ano}`
    );
  }

  getResumoPorCategoria(usuarioId: number, mes: number, ano: number): Observable<ResumoCategoria[]> {
    return this.http.get<ResumoCategoria[]>(
      `${this.apiUrl}/dashboard/usuario/${usuarioId}/categorias?mes=${mes}&ano=${ano}`
    );
  }
}