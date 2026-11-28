import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.interpreter.*;

class ContribuinteTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Contribuinte contribuinte = new Contribuinte();
        contribuinte.setValorOperacao(1000.0);
        contribuinte.setAliquota(15.0);
        contribuinte.setTaxaAdicional(20.0);

        assertEquals(170.0, contribuinte.calcularImposto());
    }

}