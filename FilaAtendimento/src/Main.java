import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main(String[] args) {

        Atendimento atendimento = new Atendimento();

        Paciente paciente1 = new Paciente("Michael", LocalDate.of(2000, 5, 10), "900.309.459-02");
        atendimento.adicionarAFila(paciente1);

        Paciente paciente2 = new Paciente("Juliana", LocalDate.of(2002, 7, 18), "456.789.123-55");
        atendimento.adicionarAFila(paciente2);

        Paciente paciente3 = new Paciente("Ricardo", LocalDate.of(1962, 1, 30), "321.654.987-88");
        atendimento.adicionarAFila(paciente3);

        while (atendimento.temPacientes()) {

            Paciente triagem = atendimento.chamarParaTriagem();

            if (triagem != null) {
                atendimento.encaminharParaMedico();
            }

            Paciente consulta = atendimento.chamarParaConsulta();

            if (consulta != null) {
                atendimento.finalizarAtendimento(consulta);
            }
        }


    }
}
