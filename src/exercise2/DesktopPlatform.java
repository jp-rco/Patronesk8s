package exercise2;

/** Escritorio: idéntico enfoque, cambiando el prefijo del título. */
public class DesktopPlatform extends BasePlatform {
    @Override
    public void mostrar(String titulo, String cuerpo, NotificationLevel nivel) {
        popup("[Escritorio] " + titulo, cuerpo, map(nivel));
    }
}
