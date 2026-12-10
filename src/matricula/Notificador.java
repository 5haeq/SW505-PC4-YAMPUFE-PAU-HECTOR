package matricula;

public abstract class Notificador {
    protected abstract Notificacion crearNotificacion();

    public void notificar(String destinatario, String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(destinatario, mensaje);
    }
}
