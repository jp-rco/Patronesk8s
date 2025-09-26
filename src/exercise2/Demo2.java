package exercise2;

/**
 * Demostración del Bridge: combino sin explotar subclases.
 * Mantengo la "interfaz" de usuario como un simple popup/consola.
 */
public class Demo2 {
    public static void main(String[] args) {
        Platform web = new WebPlatform();
        Platform movil = new MobilePlatform();
        Platform desktop = new DesktopPlatform();

        // Envío algunas combinaciones de prueba para ver que todo esté cableado.
        new MessageNotification(web, "Bienvenido", "Tu sesión inició correctamente").enviar();
        new AlertNotification(movil, "Error", "No se pudo procesar el pago").enviar();
        new WarningNotification(desktop, "Ojo", "Te estás quedando sin espacio").enviar();
        new ConfirmNotification(web, "¿Continuar?", "¿Deseas borrar el archivo?").enviar();
    }
}
