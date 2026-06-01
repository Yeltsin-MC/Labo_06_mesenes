package pagos;

public class CalculadoraImpuestos {
    
    public double calcularImpuesto(double monto, double tasa) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        if (tasa < 0) {
            throw new IllegalArgumentException("La tasa no puede ser negativa");
        }
        if (tasa > 100) {
            throw new IllegalArgumentException("La tasa no puede superar 100%");
        }
        return monto * tasa / 100;
    }
}