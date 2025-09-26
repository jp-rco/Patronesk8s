package exercise3;

/** Contrato del mediador. */
public interface ChatMediator {
    void register(User user);
    void remove(String username);
    void sendPublic(String from, String message);
    void sendPrivate(String from, String to, String message);
}
