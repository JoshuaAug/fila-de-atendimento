import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Paciente {

    private String nome;
    private LocalDate dataDeNascimento;
    private String CPF;
    private String plano;
    private Prioridade prioridade;
    private Senha senha;
    private List<RegistroEtapa> historico = new ArrayList<>();
    private Etapa etapaAtual;

    public Paciente(String nome, LocalDate dataDeNascimento, String CPF) {
        this.nome = nome;
        this.dataDeNascimento = dataDeNascimento;
        this.CPF = CPF;
        this.plano = plano;
    }

    @Override
    public String toString() {
        /*DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");*/

        return nome;
    }

    public Prioridade verificarPrioridade() {
        int idade = Period.between(this.dataDeNascimento, LocalDate.now()).getYears();

        this.prioridade = (idade >= 40) ? Prioridade.ALTA : Prioridade.NORMAL;

        return this.prioridade;
    }

    public void iniciarEtapa(Etapa etapa) {
        this.etapaAtual = etapa;
        historico.add(new RegistroEtapa(etapa));
    }

    public void finalizarEtapa() {
        if (!historico.isEmpty()) {
            historico.get(historico.size() - 1).finalizar();
        }
    }
    public void mostrarHistorico() {
        System.out.println("Histórico do paciente " + nome);
        for (RegistroEtapa r : historico) {
            System.out.println(r);
        }
    }


    public String getNome() {
        return nome;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }

    public String getCPF() {
        return CPF;
    }

    public String getPlano() {
        return plano;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public Senha getSenha() {
        return senha;
    }

    public void setSenha(Senha senha) {
        this.senha = senha;
    }
}

