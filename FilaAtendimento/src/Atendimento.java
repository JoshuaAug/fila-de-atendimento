import java.util.ArrayList;
import java.util.List;

public class Atendimento {

    private List<Paciente> filaDeAtendimento = new ArrayList<>();
    private List<Paciente> filaTriagem = new ArrayList<>();
    private List<Paciente> filaMedico = new ArrayList<>();

    public void adicionarAFila(Paciente paciente) {
        Prioridade prioridade = paciente.verificarPrioridade();

        Senha senha = Senha.gerarSenha(prioridade);
        paciente.setSenha(senha);

        if (prioridade == Prioridade.ALTA) {
            int i = 0;
            while (i < filaDeAtendimento.size() &&
                    filaDeAtendimento.get(i).verificarPrioridade() == Prioridade.ALTA) {
                i++;
            }
            filaDeAtendimento.add(i, paciente);
        } else {
            filaDeAtendimento.add(paciente);
        }

        paciente.iniciarEtapa(Etapa.ATENDIMENTO_INICIAL);
        IO.println("Paciente " + paciente + " foi para fila de atendimento inicial!");

    }

    public Paciente chamarParaTriagem() {
        if (filaDeAtendimento.isEmpty()) return null;

        Paciente p = filaDeAtendimento.remove(0);

        p.finalizarEtapa();
        p.iniciarEtapa(Etapa.TRIAGEM);

        IO.println("[" + agora() + "] Chamando " + p.getSenha() + " - " + p.getNome() + " para TRIAGEM");

        filaTriagem.add(p);

        return p;
    }

    private String agora() {
        return java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public void encaminharParaMedico() {
        if (filaTriagem.isEmpty()) return;

        Paciente p = filaTriagem.remove(0);

        p.finalizarEtapa();
        p.iniciarEtapa(Etapa.ESPERA_MEDICO);

        IO.println("[" + agora() + "] " + p.getSenha() + " - " + p.getNome() + " aguardando MÉDICO");

        filaMedico.add(p);
    }

    public Paciente chamarParaConsulta() {
        if (filaMedico.isEmpty()) return null;

        Paciente p = filaMedico.remove(0);

        p.finalizarEtapa();
        p.iniciarEtapa(Etapa.CONSULTA);

        IO.println("[" + agora() + "] Chamando " + p.getSenha() + " - " + p.getNome() + " para CONSULTA");

        return p;
    }

    public void finalizarAtendimento(Paciente p) {
        p.finalizarEtapa();
        p.iniciarEtapa(Etapa.FINALIZADO);

        IO.println("[" + agora() + "] Atendimento finalizado: " + p.getSenha() + " - " + p.getNome());
    }

    public void mostrarFilaDeAtendimento() {

        IO.println(" = = = = = = = = = = = FILA DE ATENDIMENTO = = = = = = = = = = = ");
        for (Paciente c : this.filaDeAtendimento) {
            System.out.println(
                    "Nome: " + c.getNome() +
                            " | Prioridade: " + c.getPrioridade() +
                            " | Senha: " + c.getSenha()
            );
        }
    }

    public boolean temPacientes() {
        return !filaDeAtendimento.isEmpty() ||
                !filaTriagem.isEmpty() ||
                !filaMedico.isEmpty();
    }
}
