public class DescontoAdocao extends DecoradorValor {

    public DescontoAdocao(CalculadoraValor componente) {
        super(componente);
    }

    @Override
    public double getValor() {
        return componente.getValor() * 0.90;
    }
}