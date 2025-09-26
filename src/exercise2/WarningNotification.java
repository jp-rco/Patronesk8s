package exercise2;

/** Notificación de ADVERTENCIA. */
public class WarningNotification extends Notification {
    public WarningNotification(Platform p, String titulo, String cuerpo) {
        super(p, titulo, cuerpo);
    }

    @Override
    protected NotificationLevel nivel() {
        return NotificationLevel.ADVERTENCIA;
    }
}
