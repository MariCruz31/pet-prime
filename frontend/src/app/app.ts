import { HttpErrorResponse } from '@angular/common/http';
import { ChangeDetectorRef, Component, OnDestroy, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Subscription } from 'rxjs';

import {
  AgendamentoRequest,
  AgendamentoResponse,
  Cortesia,
  ErroResponse,
  Especie,
  HorarioResponse,
  Porte,
  TipoServico,
  TutorRequest,
} from './models/agendamento.model';

import { AgendamentoService } from './services/agendamento.service';

type Etapa = 1 | 2 | 3;

const nomesServicos: Record<TipoServico, string> = {
  BANHO: 'Banho simples',
  BANHO_PELE_SENSIVEL: 'Banho para pele sensível',
  TOSA: 'Tosa',
};

const nomesCortesias: Record<Cortesia, string> = {
  LACO: 'Laço',
  BANDANA_FEMININA: 'Bandana feminina',
  BANDANA_MASCULINA: 'Bandana masculina',
  NENHUMA: 'Sem cortesia',
};

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App implements OnDestroy {
  private readonly api = inject(AgendamentoService);
  private readonly cdr = inject(ChangeDetectorRef);
  private consultaEmAndamento?: Subscription;
  private cadastroEmAndamento?: Subscription;

  readonly portes: { valor: Porte; texto: string }[] = [
    { valor: 'PEQUENO', texto: 'Pequeno' },
    { valor: 'MEDIO', texto: 'Médio' },
    { valor: 'GRANDE', texto: 'Grande' },
  ];

  readonly cortesias: { valor: Cortesia; texto: string }[] = [
    { valor: 'LACO', texto: 'Laço' },
    { valor: 'BANDANA_FEMININA', texto: 'Bandana feminina' },
    { valor: 'BANDANA_MASCULINA', texto: 'Bandana masculina' },
    { valor: 'NENHUMA', texto: 'Sem cortesia' },
  ];

  etapa: Etapa = 1;
  tutor: TutorRequest = { nome: '', whatsapp: '' };

  pet: { nome: string; especie: Especie | ''; raca: string; porte: Porte | '' } = {
    nome: '',
    especie: '',
    raca: '',
    porte: '',
  };

  servico: TipoServico | '' = '';
  cortesia: Cortesia = 'NENHUMA';
  observacoes = '';
  data = '';
  horarioSelecionado = '';
  horarios: HorarioResponse[] = [];

  consultandoHorarios = false;
  confirmando = false;
  tentouTutor = false;
  tentouPet = false;
  tentouAgendamento = false;
  erro = '';
  sucesso: AgendamentoResponse | null = null;

  readonly dataMinima = this.obterDataLocal();

  get nomeTutorValido(): boolean {
    const nome = this.tutor.nome.trim();
    return nome.length >= 3 && nome.length <= 100 && /^\p{L}+(?:[ '-]\p{L}+)*$/u.test(nome);
  }

  get whatsappValido(): boolean {
    return /^[1-9]{2}9[0-9]{8}$/.test(this.tutor.whatsapp);
  }

  get tutorValido(): boolean {
    return this.nomeTutorValido && this.whatsappValido;
  }

  get nomePetValido(): boolean {
    const nome = this.pet.nome.trim();
    return nome.length >= 2 && nome.length <= 120;
  }

  get racaValida(): boolean {
    const raca = this.pet.raca.trim();
    return raca.length > 0 && raca.length <= 100;
  }

  get petValido(): boolean {
    return this.nomePetValido && !!this.pet.especie && this.racaValida && !!this.pet.porte;
  }

  get observacoesValidas(): boolean {
    return this.observacoes.length <= 300;
  }

  get domingoSelecionado(): boolean {
    return !!this.data && new Date(`${this.data}T12:00:00`).getDay() === 0;
  }

  get dataValida(): boolean {
    return (
      /^\d{4}-\d{2}-\d{2}$/.test(this.data) &&
      this.data >= this.obterDataLocal() &&
      !this.domingoSelecionado
    );
  }

  get horarioValido(): boolean {
    return this.horarios.some((h) => h.horario === this.horarioSelecionado && h.disponivel);
  }

  get agendamentoValido(): boolean {
    return !!this.servico && this.dataValida && this.horarioValido && this.observacoesValidas;
  }

  get horariosLivres(): number {
    return this.horarios.filter((h) => h.disponivel).length;
  }

  get dataFormatada(): string {
    return this.formatarData(this.data);
  }

  get nomeServico(): string {
    return this.formatarServico(this.servico);
  }

  get nomeCortesia(): string {
    return this.formatarCortesia(this.cortesia);
  }

  normalizarWhatsapp(): void {
    this.tutor.whatsapp = this.tutor.whatsapp.replace(/\D/g, '').slice(0, 11);
  }

  avancarTutor(): void {
    this.tentouTutor = true;
    if (!this.tutorValido) return;
    this.erro = '';
    this.etapa = 2;
  }

  avancarPet(): void {
    this.tentouPet = true;
    if (!this.petValido) return;
    this.erro = '';
    this.etapa = 3;
  }

  voltar(): void {
    if (this.etapa > 1 && !this.confirmando) {
      this.etapa = (this.etapa - 1) as Etapa;
      this.erro = '';
    }
  }

  selecionarEspecie(valor: Especie): void {
    this.pet.especie = valor;
  }

  selecionarServico(valor: TipoServico): void {
    this.servico = valor;
    this.erro = '';
  }

  selecionarCortesia(valor: Cortesia): void {
    this.cortesia = valor;
    this.erro = '';
  }

  alterarData(novaData: string): void {
    this.consultaEmAndamento?.unsubscribe();
    this.data = novaData;
    this.horarioSelecionado = '';
    this.horarios = [];
    this.erro = '';
    this.consultandoHorarios = false;

    if (this.dataValida) this.carregarHorarios();
  }

  selecionarHorario(horario: string): void {
    if (!this.confirmando && this.horarios.some((h) => h.horario === horario && h.disponivel)) {
      this.horarioSelecionado = horario;
      this.erro = '';
    }
  }

  carregarHorarios(limparErro = true): void {
    if (!this.dataValida) return;

    this.consultaEmAndamento?.unsubscribe();
    const dataConsultada = this.data;
    this.consultandoHorarios = true;
    if (limparErro) this.erro = '';

    this.consultaEmAndamento = this.api.consultarHorarios(dataConsultada).subscribe({
      next: (resposta) => {
        if (dataConsultada !== this.data) return;
        this.horarios = resposta.horarios;
        this.consultandoHorarios = false;
        this.cdr.markForCheck();
      },
      error: (falha: HttpErrorResponse) => {
        if (dataConsultada !== this.data) return;
        this.horarios = [];
        this.consultandoHorarios = false;
        this.erro = this.mensagemErro(falha, 'Não foi possível consultar os horários.');
        this.cdr.markForCheck();
      },
    });
  }

  confirmar(): void {
    this.tentouAgendamento = true;
    if (!this.tutorValido || !this.petValido || !this.agendamentoValido || this.confirmando) return;

    const pedido: AgendamentoRequest = {
      tutor: { nome: this.tutor.nome.trim(), whatsapp: this.tutor.whatsapp },
      pet: {
        nome: this.pet.nome.trim(),
        especie: this.pet.especie as Especie,
        raca: this.pet.raca.trim(),
        porte: this.pet.porte as Porte,
      },
      servico: this.servico as TipoServico,
      cortesia: this.cortesia,
      data: this.data,
      horario: this.horarioSelecionado,
      observacoes: this.observacoes.trim() || undefined,
    };

    this.erro = '';
    this.confirmando = true;

    this.cadastroEmAndamento = this.api.cadastrar(pedido).subscribe({
      next: (resposta) => {
        this.sucesso = resposta;
        this.confirmando = false;
        this.cdr.markForCheck();
      },
      error: (falha: HttpErrorResponse) => {
        this.confirmando = false;
        this.erro = this.mensagemErro(falha, 'Não foi possível confirmar o agendamento.');

        if (falha.status === 409) {
          this.horarioSelecionado = '';
          this.carregarHorarios(false);
        }
        this.cdr.markForCheck();
      },
    });
  }

  novoAgendamento(): void {
    this.consultaEmAndamento?.unsubscribe();
    this.cadastroEmAndamento?.unsubscribe();

    this.tutor = { nome: '', whatsapp: '' };
    this.pet = { nome: '', especie: '', raca: '', porte: '' };
    this.servico = '';
    this.cortesia = 'NENHUMA';
    this.observacoes = '';
    this.data = '';
    this.horarioSelecionado = '';
    this.horarios = [];

    this.etapa = 1;
    this.sucesso = null;
    this.tentouTutor = false;
    this.tentouPet = false;
    this.tentouAgendamento = false;
    this.consultandoHorarios = false;
    this.confirmando = false;
    this.erro = '';
    this.cdr.markForCheck();
  }

  formatarServico(servico: TipoServico | ''): string {
    return servico ? nomesServicos[servico] : 'Não selecionado';
  }

  formatarCortesia(cortesia: Cortesia | null | undefined): string {
    return nomesCortesias[cortesia ?? 'NENHUMA'];
  }

  formatarData(data: string): string {
    if (!/^\d{4}-\d{2}-\d{2}$/.test(data)) return '—';
    const [ano, mes, dia] = data.split('-');
    return `${dia}/${mes}/${ano}`;
  }

  formatarHorario(horario: string): string {
    return horario?.slice(0, 5) ?? '';
  }

  private obterDataLocal(): string {
    const agora = new Date();
    const ano = agora.getFullYear();
    const mes = String(agora.getMonth() + 1).padStart(2, '0');
    const dia = String(agora.getDate()).padStart(2, '0');
    return `${ano}-${mes}-${dia}`;
  }

  private mensagemErro(falha: HttpErrorResponse, padrao: string): string {
    if (falha.status === 0) {
      return 'Não foi possível conectar ao backend. Verifique se o Spring Boot está ligado na porta 8080.';
    }

    const resposta = falha.error as ErroResponse | null;
    const mensagens = Object.values(resposta?.campos ?? {}).filter(
      (mensagem) => typeof mensagem === 'string' && mensagem.trim(),
    );

    return mensagens.length ? mensagens.join(' ') : resposta?.mensagem?.trim() || padrao;
  }

  ngOnDestroy(): void {
    this.consultaEmAndamento?.unsubscribe();
    this.cadastroEmAndamento?.unsubscribe();
  }
}
