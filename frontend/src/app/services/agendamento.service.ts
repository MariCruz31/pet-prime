import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import {
  AgendamentoRequest,
  AgendamentoResponse,
  HorariosDisponiveisResponse
} from '../models/agendamento.model';

@Injectable({ providedIn: 'root' })
export class AgendamentoService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = 'http://localhost:8080/api/agendamentos';

  consultarHorarios(data: string): Observable<HorariosDisponiveisResponse> {
    const params = new HttpParams().set('data', data);
    return this.http.get<HorariosDisponiveisResponse>(`${this.apiUrl}/horarios`, { params });
  }

  cadastrar(dados: AgendamentoRequest): Observable<AgendamentoResponse> {
    return this.http.post<AgendamentoResponse>(this.apiUrl, dados);
  }
}
