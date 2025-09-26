package exercise1;

/**
 * Clase inmutable que representa un automóvil con varias opciones.
 * Usé Builder para evitar el constructor telescópico.
 */
public class Car {
    // Campos finales: una vez creado, no cambia (mejor para evitar estados raros).
    private final String motor;
    private final String color;
    private final String llantas;
    private final String sistemaSonido;
    private final String interiores;
    private final boolean techoSolar;
    private final boolean gps;

    private Car(Builder b) {
        this.motor = b.motor;
        this.color = b.color;
        this.llantas = b.llantas;
        this.sistemaSonido = b.sistemaSonido;
        this.interiores = b.interiores;
        this.techoSolar = b.techoSolar;
        this.gps = b.gps;
    }

    public static class Builder {
        // Requeridos mínimos (siempre arranco por algo básico).
        private final String motor;
        private final String color;

        // Opcionales con valores por defecto "vacíos" (si no los seteo, no pasa nada).
        private String llantas = "estándar";
        private String sistemaSonido = "básico";
        private String interiores = "tela";
        private boolean techoSolar = false;
        private boolean gps = false;

        public Builder(String motor, String color) {
            this.motor = motor;
            this.color = color;
        }

        public Builder llantas(String llantas) {
            this.llantas = llantas;
            return this; // encadenamiento cómodo
        }

        public Builder sistemaSonido(String sistemaSonido) {
            this.sistemaSonido = sistemaSonido;
            return this;
        }

        public Builder interiores(String interiores) {
            this.interiores = interiores;
            return this;
        }

        public Builder techoSolar(boolean techoSolar) {
            this.techoSolar = techoSolar;
            return this;
        }

        public Builder gps(boolean gps) {
            this.gps = gps;
            return this;
        }

        public Car build() {
            // Aquí podría validar combinaciones (si aplicara).
            return new Car(this);
        }
    }

    @Override
    public String toString() {
        return "Car{" +
                "motor='" + motor + '\'' +
                ", color='" + color + '\'' +
                ", llantas='" + llantas + '\'' +
                ", sistemaSonido='" + sistemaSonido + '\'' +
                ", interiores='" + interiores + '\'' +
                ", techoSolar=" + techoSolar +
                ", gps=" + gps +
                '}';
    }
}
