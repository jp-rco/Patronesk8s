package exercise3;

/**
 * Demostración del Mediator.
 * La sala enruta sin que los usuarios se conozcan entre sí.
 */
public class Demo3 {
    public static void main(String[] args) {
        ChatMediator sala = new ChatRoom();

        User ana = new User("Ana", sala);
        User luis = new User("Luis", sala);
        User sofia = new User("Sofía", sala);

        ana.join();
        luis.join();
        sofia.join();

        ana.send("Hola a todos");
        luis.sendTo("Ana", "¿Listo el informe?");

        // Sale Sofía y pruebo un privado a alguien que ya no está
        sofia.leave();
        ana.sendTo("Sofía", "Te perdiste la reunión :(");

        // Mensaje público final
        luis.send("Nos vemos.");
    }
}
