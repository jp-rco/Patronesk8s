package exercise3;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Sala de chat que orquesta todo.
 * Aquí centralizo la lógica, así los usuarios no se apuntan entre sí.
 */
public class ChatRoom implements ChatMediator {
    private final Map<String, User> usuarios = new ConcurrentHashMap<>();

    @Override
    public void register(User user) {
        // Evito duplicados por nombre.
        usuarios.put(user.getName(), user);
    }

    @Override
    public void remove(String username) {
        usuarios.remove(username);
    }

    @Override
    public void sendPublic(String from, String message) {
        usuarios.values().forEach(u -> {
            if (!u.getName().equals(from)) {
                u.receive("[" + from + "] " + message);
            }
        });
    }

    @Override
    public void sendPrivate(String from, String to, String message) {
        User target = usuarios.get(to);
        if (target != null) {
            target.receive("(privado de " + from + ") " + message);
        } else {
            User origen = usuarios.get(from);
            if (origen != null) {
                origen.receive("[sistema] Usuario '" + to + "' no está en la sala.");
            }
        }
    }
}
