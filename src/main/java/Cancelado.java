public class Cancelado implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Já cancelado");
    }

    @Override
    public String getNome() {
        return "Cancelado";
    }
}