package exercise3;

/**
 * Participante del chat.
 * Mantengo esto simple: nombre + referencia al mediador.
 */
public class User {
    private final String name;
    private final ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void join() {
        mediator.register(this);
    }

    public void leave() {
        mediator.remove(name);
    }

    public void send(String message) {
        mediator.sendPublic(name, message);
    }

    public void sendTo(String to, String message) {
        mediator.sendPrivate(name, to, message);
    }

    public void receive(String message) {
        // Lo dejo en consola para que sea fácil de revisar en clase.
        System.out.println(name + " <- " + message);
    }
}
