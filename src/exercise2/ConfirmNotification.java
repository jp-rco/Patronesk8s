package exercise2;

/** Notificación de CONFIRMACIÓN. */
public class ConfirmNotification extends Notification {
    public ConfirmNotification(Platform p, String titulo, String cuerpo) {
        super(p, titulo, cuerpo);
    }

    @Override
    protected NotificationLevel nivel() {
        return NotificationLevel.CONFIRMACION;
    }
}
