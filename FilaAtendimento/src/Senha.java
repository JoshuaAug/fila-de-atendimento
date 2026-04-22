import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Senha {

    private static int contadorPrioridade = 1;
    private static int contadorNormal = 1;

    private String codigo;
    private String chegada;

    private Senha(String codigo, String chegada) {
        this.codigo = codigo;
        this.chegada = chegada;
    }

    public static Senha gerarSenha(Prioridade prioridade) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
        String chegada = LocalTime.now().format(formato);

        String codigo;

        if (prioridade == Prioridade.ALTA) {
            codigo = String.format("P%03d", contadorPrioridade++);
        } else {
            codigo = String.format("N%03d", contadorNormal++);
        }

        return new Senha(codigo, chegada);
    }

    @Override
    public String toString() {
        return codigo;
    }
}