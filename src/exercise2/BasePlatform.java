package exercise2;

import javax.swing.*;

/** Utilidades compartidas para las plataformas (evito repetir el mismo código). */
abstract class BasePlatform implements Platform {

    protected void popup(String titulo, String cuerpo, int messageType) {
        try {
            JOptionPane.showMessageDialog(
                    null, cuerpo, titulo, messageType
            );
        } catch (Exception e) {
            // Si no hay entorno gráfico, no me complico: lo mando a consola.
            System.out.println("[" + titulo + "] " + cuerpo);
        }
    }

    protected int map(NotificationLevel nivel) {
        switch (nivel) {
            case ALERTA:
                return JOptionPane.ERROR_MESSAGE;
            case ADVERTENCIA:
                return JOptionPane.WARNING_MESSAGE;
            case CONFIRMACION:
                return JOptionPane.QUESTION_MESSAGE;
            case MENSAJE:
            default:
                return JOptionPane.INFORMATION_MESSAGE;
        }
    }
}
