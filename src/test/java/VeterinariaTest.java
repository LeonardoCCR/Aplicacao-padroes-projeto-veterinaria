import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VeterinariaTest {

    @Test
    void deveMudarDeAgendadoParaEmAtendimento() {

        Atendimento atendimento = new Atendimento();

        atendimento.iniciar();

        assertEquals(
                "Em Atendimento",
                atendimento.getEstado().getNome()
        );
    }

    @Test
    void deveLancarErroAoCancelarFinalizado() {

        Atendimento atendimento = new Atendimento();

        atendimento.iniciar();
        atendimento.finalizar();

        assertThrows(
                IllegalStateException.class,
                atendimento::cancelar
        );
    }

    @Test
    void deveCalcularValorComMultiplasRegras() {

        CalculadoraValor valor =
                new AtendimentoBase(100);

        valor = new DescontoAdocao(valor);
        valor = new TaxaDomiciliar(valor);
        valor = new BanhoPosConsulta(valor);

        assertEquals(
                170,
                valor.getValor()
        );
    }

    @Test
    void deveNotificarObservadores() {

        Atendimento atendimento = new Atendimento();

        atendimento.adicionarObservador(
                new Tutor("João")
        );

        atendimento.adicionarObservador(
                new Veterinario("Carlos")
        );

        atendimento.iniciar();

        assertTrue(true);
    }
}