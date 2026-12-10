package matricula;

public final class NotificadorEmail extends Notificador {
    @Override
    protected Notificacion crearNotificacion() {
        return (destinatario, mensaje) -> System.out.printf("[EMAIL para %s] %s%n", destinatario, mensaje);
    }
}
