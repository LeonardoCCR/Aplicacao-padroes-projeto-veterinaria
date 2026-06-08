public class TaxaDomiciliar extends DecoradorValor {

    public TaxaDomiciliar(CalculadoraValor componente) {
        super(componente);
    }

    @Override
    public double getValor() {
        return componente.getValor() + 50;
    }
}