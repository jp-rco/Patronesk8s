package exercise2;

/**
 * Abstracción del puente: la "Notificación" delega en la "Plataforma".
 * Así evito crear combinaciones infinitas de subclases.
 */
public abstract class Notification {
    protected final Platform plataforma;
    protected final String titulo;
    protected final String cuerpo;

    protected Notification(Platform plataforma, String titulo, String cuerpo) {
        this.plataforma = plataforma;
        this.titulo = titulo;
        this.cuerpo = cuerpo;
    }

    /** Expongo un método directo para enviar, manteniéndolo muy simple. */
    public void enviar() {
        plataforma.mostrar(titulo, cuerpo, nivel());
    }

    /** Cada subtipo define su nivel/semántica. */
    protected abstract NotificationLevel nivel();
}
