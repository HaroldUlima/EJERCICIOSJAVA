package ulima.ejercicio3;

public class GameSession {
    public void startSession() {
        GameConfig config = GameConfig.getInstance(); // Usar Singleton
        System.out.println("Iniciando sesión con máximo de jugadores: " + config.getMaxPlayers());
    }
}
