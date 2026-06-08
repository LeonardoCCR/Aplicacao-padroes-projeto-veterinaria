public abstract class DecoradorValor implements CalculadoraValor {

    protected CalculadoraValor componente;

    public DecoradorValor(CalculadoraValor componente) {
        this.componente = componente;
    }
}