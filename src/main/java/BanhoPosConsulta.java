public class BanhoPosConsulta extends DecoradorValor {

    public BanhoPosConsulta(CalculadoraValor componente) {
        super(componente);
    }

    @Override
    public double getValor() {
        return componente.getValor() + 30;
    }
}   