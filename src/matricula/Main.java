package matricula;

import java.util.List;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Estudiante estudiante = Estudiante.builder()
                .codigo("20260001")
                .nombre("Ana Torres")
                .correo("ana.torres@uni.edu.pe")
                .tipo("Becado")
                .build();

        SolicitudMatricula solicitud = SolicitudMatricula.builder()
                .estudiante(estudiante)
                .cursos(List.of("Programacion II", "Base de Datos", "Patrones de Diseno"))
                .costoBase(1200)
                .canalNotificacion("EMAIL")
                .build();

        EstrategiaDescuento descuento = new DescuentoBecado();
        Notificador notificador = new NotificadorEmail();
        ServicioMatricula servicio = new ServicioMatricula(descuento, notificador);
        servicio.registrar(solicitud);

        System.out.println("\nLa misma solicitud puede cambiar de estrategia y canal:");
        ServicioMatricula demostracion = new ServicioMatricula(
                new DescuentoConvenio(),
                new NotificadorSms());
        demostracion.registrar(solicitud);
    }
}
