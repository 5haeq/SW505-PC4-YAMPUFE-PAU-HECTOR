package matricula;

public final class DescuentoConvenio implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double costoBase) {
        return costoBase * 0.20;
    }

    @Override
    public String nombre() {
        return "Estudiante con convenio";
    }
}
