package ulima.ejercicio3;

public class GameConfig {
    // Única instancia (volatile para thread-safety en entornos multihilo)
    private static volatile GameConfig instance;

    // Atributos de configuración
    private String databaseUrl;
    private boolean debugMode;
    private int maxPlayers;

    // Constructor privado (no se puede hacer new desde fuera)
    private GameConfig() {
        this.databaseUrl = "jdbc:mysql://localhost:3306/game";
        this.debugMode = false;
        this.maxPlayers = 100;
    }

    // Método estático para obtener la instancia (Singleton thread-safe)
    public static GameConfig getInstance() {
        if (instance == null) {  // 1ª comprobación
            synchronized (GameConfig.class) {
                if (instance == null) {  // 2ª comprobación
                    instance = new GameConfig();
                }
            }
        }
        return instance;
    }

    // Getters y Setters
    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public void setDatabaseUrl(String databaseUrl) {
        this.databaseUrl = databaseUrl;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }
}
