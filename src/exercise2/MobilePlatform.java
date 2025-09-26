package exercise2;

/** Móvil: mismo comportamiento, distinto "branding" en el título. */
public class MobilePlatform extends BasePlatform {
    @Override
    public void mostrar(String titulo, String cuerpo, NotificationLevel nivel) {
        popup("[Móvil] " + titulo, cuerpo, map(nivel));
    }
}
