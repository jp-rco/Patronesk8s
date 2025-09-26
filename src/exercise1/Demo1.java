package exercise1;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * Demo interactivo: dejo que el usuario cree su Car
 * ya sea por consola o con cuadros de diálogo (JOptionPane).
 *
 * Nota: mantengo esto simple para la entrega. No me enredo con validaciones
 * raras; si no ponen algo, uso valores por defecto razonables.
 */
public class Demo1 {

    public static void main(String[] args) {
        // Pregunto de una si quiere GUI (JOptionPane) o consola.
        // Si falla el entorno gráfico, caigo a consola.
        boolean usarGUI = preguntarModo();

        // Pido datos mínimos
        String motor   = pedir("Motor (ej: 1.6 Turbo)", "1.6 Turbo", usarGUI);
        String color   = pedir("Color (ej: Rojo)", "Rojo", usarGUI);

        // Builder con los requeridos
        Car.Builder builder = new Car.Builder(motor, color);

        // Campos opcionales. Si dejan vacío, sigo con default del Builder.
        String llantas = pedir("Llantas (enter para 'estándar')", "", usarGUI);
        if (!llantas.trim().isEmpty()) builder.llantas(llantas.trim());

        String sonido = pedir("Sistema de sonido (enter para 'básico')", "", usarGUI);
        if (!sonido.trim().isEmpty()) builder.sistemaSonido(sonido.trim());

        String interiores = pedir("Interiores (enter para 'tela')", "", usarGUI);
        if (!interiores.trim().isEmpty()) builder.interiores(interiores.trim());

        boolean techo = pedirBooleano("¿Techo solar? (sí/no)", false, usarGUI);
        builder.techoSolar(techo);

        boolean gps = pedirBooleano("¿GPS? (sí/no)", false, usarGUI);
        builder.gps(gps);

        // Construyo el carro
        Car miCarro = builder.build();

        // Muestro el resultado de la forma más directa
        mostrar("Resultado", "Carro creado:\n" + miCarro, usarGUI);
    }

    // ------ Helpers “sin misterio” ------

    // Pregunto si quiere GUI; si no se puede abrir GUI, uso consola.
    private static boolean preguntarModo() {
        try {
            int r = JOptionPane.showConfirmDialog(
                null,
                "¿Quieres ingresar los datos con cuadros de diálogo?\n(Si eliges No, usaré la consola)",
                "Modo de entrada",
                JOptionPane.YES_NO_OPTION
            );
            return r == JOptionPane.YES_OPTION;
        } catch (Throwable t) {
            // Si aquí truena (por ejemplo en headless), me voy por consola.
            System.out.println("[Aviso] No pude abrir GUI, usaré consola.");
            return false;
        }
    }

    // Pide un texto. Si usan GUI, uso JOptionPane; si no, consola.
    private static String pedir(String etiqueta, String porDefecto, boolean gui) {
        if (gui) {
            try {
                String v = JOptionPane.showInputDialog(null, etiqueta, porDefecto);
                return v == null ? porDefecto : v; // si cancelan, dejo el por defecto
            } catch (Throwable t) {
                // Si falla GUI en caliente, me paso a consola.
                System.out.println("[Aviso] Falló GUI, sigo en consola.");
                return pedirConsola(etiqueta, porDefecto);
            }
        } else {
            return pedirConsola(etiqueta, porDefecto);
        }
    }

    private static String pedirConsola(String etiqueta, String porDefecto) {
        System.out.print(etiqueta + (porDefecto != null && !porDefecto.isEmpty() ? " [" + porDefecto + "]" : "") + ": ");
        Scanner sc = new Scanner(System.in);
        String v = sc.nextLine();
        if (v == null || v.trim().isEmpty()) return porDefecto == null ? "" : porDefecto;
        return v.trim();
    }

    // Pide booleano simple con “sí/no”. Si ponen otra cosa, uso el valor por defecto.
    private static boolean pedirBooleano(String etiqueta, boolean porDefecto, boolean gui) {
        String hint = etiqueta + " (" + (porDefecto ? "por defecto: sí" : "por defecto: no") + ")";
        String v = pedir(hint, porDefecto ? "sí" : "no", gui).toLowerCase().trim();
        if (v.startsWith("s")) return true;     // sí / si
        if (v.startsWith("y")) return true;     // yes (por si acaso)
        if (v.startsWith("n")) return false;    // no
        return porDefecto;                      // cualquier otra cosa, me quedo con el default
    }

    private static void mostrar(String titulo, String cuerpo, boolean gui) {
        if (gui) {
            try {
                JOptionPane.showMessageDialog(null, cuerpo, titulo, JOptionPane.INFORMATION_MESSAGE);
                return;
            } catch (Throwable ignored) {
                // si no se puede, imprimo y ya.
            }
        }
        System.out.println("[" + titulo + "]\n" + cuerpo);
    }
}
