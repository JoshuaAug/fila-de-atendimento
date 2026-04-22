import java.time.LocalDateTime;

public class RegistroEtapa {

    private Etapa etapa;
    private LocalDateTime inicio;
    private LocalDateTime fim;

    public RegistroEtapa(Etapa etapa) {
        this.etapa = etapa;
        this.inicio = LocalDateTime.now();
    }

    public void finalizar() {
        this.fim = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return etapa + " | Início: " + inicio + " | Fim: " + fim;
    }
}