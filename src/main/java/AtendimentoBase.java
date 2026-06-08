public class AtendimentoBase implements CalculadoraValor {

    private double valor;

    public AtendimentoBase(double valor) {
        this.valor = valor;
    }

    @Override
    public double getValor() {
        return valor;
    }
}