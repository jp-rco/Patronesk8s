package exercise2;

/** Notificación de MENSAJE. */
public class MessageNotification extends Notification {
    public MessageNotification(Platform p, String titulo, String cuerpo) {
        super(p, titulo, cuerpo);
    }

    @Override
    protected NotificationLevel nivel() {
        return NotificationLevel.MENSAJE;
    }
}
