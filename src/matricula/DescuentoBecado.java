package matricula;

public final class DescuentoBecado implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double costoBase) {
        return costoBase * 0.50;
    }

    @Override
    public String nombre() {
        return "Estudiante becado";
    }
}
