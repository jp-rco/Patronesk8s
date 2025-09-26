package exercise2;

/**
 * Implementador del puente: cada "plataforma" sabe cómo mostrar el mensaje.
 * Para mantenerlo simple, uso JOptionPane; si estoy en headless, imprimo en consola.
 */
public interface Platform {
    void mostrar(String titulo, String cuerpo, NotificationLevel nivel);
}
