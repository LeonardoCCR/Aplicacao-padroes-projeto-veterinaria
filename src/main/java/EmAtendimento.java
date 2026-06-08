public class EmAtendimento implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        throw new IllegalStateException("Já está em atendimento");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        atendimento.setEstado(new Finalizado());
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Não pode cancelar");
    }

    @Override
    public String getNome() {
        return "Em Atendimento";
    }
}