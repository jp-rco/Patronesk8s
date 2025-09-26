package exercise2;

/** Notificación de ALERTA. */
public class AlertNotification extends Notification {
    public AlertNotification(Platform p, String titulo, String cuerpo) {
        super(p, titulo, cuerpo);
    }

    @Override
    protected NotificationLevel nivel() {
        return NotificationLevel.ALERTA;
    }
}
