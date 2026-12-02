/** Tipos compatíveis com os records e enums do backend Pet Prime. */

export type Especie = 'CACHORRO' | 'GATO';

export type Porte = 'PEQUENO' | 'MEDIO' | 'GRANDE';

export type TipoServico = 'BANHO' | 'BANHO_PELE_SENSIVEL' | 'TOSA';

export type Cortesia = 'LACO' | 'BANDANA_FEMININA' | 'BANDANA_MASCULINA' | 'NENHUMA';

export interface TutorRequest {
  nome: string;
  whatsapp: string;
}

export interface PetRequest {
  nome: string;
  especie: Especie;
  raca: string;
  porte: Porte;
}

export interface AgendamentoRequest {
  tutor: TutorRequest;
  pet: PetRequest;
  servico: TipoServico;
  cortesia: Cortesia;
  data: string; // AAAA-MM-DD
  horario: string; // HH:mm:ss
  observacoes?: string;
}

export interface AgendamentoResponse {
  id: number;
  nomeTutor: string;
  nomePet: string;
  servico: TipoServico;
  cortesia: Cortesia;
  data: string;
  horario: string;
  observacoes: string | null;
  mensagem: string;
}

export interface HorarioResponse {
  horario: string;
  disponivel: boolean;
}

export interface HorariosDisponiveisResponse {
  data: string;
  horarios: HorarioResponse[];
}

export interface ErroResponse {
  mensagem?: string;
  campos?: Record<string, string>;
}
