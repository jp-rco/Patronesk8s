package exercise2;

/** Web: solo le cambio el "sabor" del título para distinguirla. */
public class WebPlatform extends BasePlatform {
    @Override
    public void mostrar(String titulo, String cuerpo, NotificationLevel nivel) {
        popup("[Web] " + titulo, cuerpo, map(nivel));
    }
}
