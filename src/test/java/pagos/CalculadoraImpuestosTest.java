package pagos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraImpuestosTest {

    private CalculadoraImpuestos calculadora = new CalculadoraImpuestos();

    @Test
    public void testCalcularImpuestoTasa18Porciento() {
        double impuesto = calculadora.calcularImpuesto(100.0, 18.0);
        assertEquals(18.0, impuesto, 0.01);
    }

    @Test
    public void testCalcularImpuestoSinImpuestoTasaCero() {
        double impuesto = calculadora.calcularImpuesto(100.0, 0.0);
        assertEquals(0.0, impuesto, 0.01);
    }

    @Test
    public void testCalcularImpuestoTasa100Porciento() {
        double impuesto = calculadora.calcularImpuesto(100.0, 100.0);
        assertEquals(100.0, impuesto, 0.01);
    }

    @Test
    public void testCalcularImpuestoMontoNegativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularImpuesto(-100.0, 18.0);
        });
    }

    @Test
    public void testCalcularImpuestoTasaNegativaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularImpuesto(100.0, -5.0);
        });
    }

    @Test
    public void testCalcularImpuestoTasaMayor100LanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularImpuesto(100.0, 150.0);
        });
    }
}