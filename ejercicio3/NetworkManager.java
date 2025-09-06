package ulima.ejercicio3;

public enum NetworkManager {
    INSTANCE;

    public void connect() {
        GameConfig config = GameConfig.getInstance();
        System.out.println("Conectando a DB: " + config.getDatabaseUrl());
    }
}
