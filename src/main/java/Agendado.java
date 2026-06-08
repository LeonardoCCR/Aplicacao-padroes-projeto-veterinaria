public class Agendado implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        atendimento.setEstado(new EmAtendimento());
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento ainda não iniciado");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        atendimento.setEstado(new Cancelado());
    }

    @Override
    public String getNome() {
        return "Agendado";
    }
}