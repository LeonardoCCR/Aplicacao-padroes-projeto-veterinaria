public class Finalizado implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento finalizado");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento finalizado");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Não pode cancelar");
    }

    @Override
    public String getNome() {
        return "Finalizado";
    }
}