import java.util.ArrayList;
import java.util.List;

public class Atendimento {

    private EstadoAtendimento estado;
    private List<Observador> observadores = new ArrayList<>();

    public Atendimento() {
        this.estado = new Agendado();
    }

    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void notificar(String mensagem) {
        observadores.forEach(o -> o.atualizar(mensagem));
    }

    public void iniciar() {
        estado.iniciar(this);
        notificar("Atendimento iniciado");
    }

    public void finalizar() {
        estado.finalizar(this);
        notificar("Atendimento finalizado");
    }

    public void cancelar() {
        estado.cancelar(this);
        notificar("Atendimento cancelado");
    }

    public void setEstado(EstadoAtendimento estado) {
        this.estado = estado;
    }

    public EstadoAtendimento getEstado() {
        return estado;
    }
}