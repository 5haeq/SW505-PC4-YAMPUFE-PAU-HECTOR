package matricula;

public final class DescuentoRegular implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double costoBase) {
        return 0;
    }

    @Override
    public String nombre() {
        return "Estudiante regular";
    }
}
