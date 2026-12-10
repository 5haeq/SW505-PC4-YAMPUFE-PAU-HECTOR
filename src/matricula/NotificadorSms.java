package matricula;

public final class NotificadorSms extends Notificador {
    @Override
    protected Notificacion crearNotificacion() {
        return (destinatario, mensaje) -> System.out.printf("[SMS para %s] %s%n", destinatario, mensaje);
    }
}
