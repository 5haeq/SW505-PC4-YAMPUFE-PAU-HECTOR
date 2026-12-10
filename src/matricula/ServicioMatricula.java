package matricula;

import java.util.Locale;

public final class ServicioMatricula {
    private final EstrategiaDescuento estrategiaDescuento;
    private final Notificador notificador;

    public ServicioMatricula(EstrategiaDescuento estrategiaDescuento, Notificador notificador) {
        this.estrategiaDescuento = estrategiaDescuento;
        this.notificador = notificador;
    }

    public void registrar(SolicitudMatricula solicitud) {
        double descuento = estrategiaDescuento.calcularDescuento(solicitud.getCostoBase());
        double total = solicitud.getCostoBase() - descuento;
        Estudiante estudiante = solicitud.getEstudiante();

        System.out.printf("%nMatricula registrada: %s - %s%n", estudiante.getCodigo(), estudiante.getNombre());
        System.out.printf("Cursos: %s%n", String.join(", ", solicitud.getCursos()));
        System.out.printf("Regla aplicada: %s%n", estrategiaDescuento.nombre());
        System.out.printf(Locale.US, "Costo base: S/ %.2f | Descuento: S/ %.2f | Total: S/ %.2f%n", solicitud.getCostoBase(), descuento, total);

        String mensaje = String.format(Locale.US, "Matricula confirmada. Total a pagar: S/ %.2f", total);
        notificador.notificar(estudiante.getCorreo(), mensaje);
    }
}
