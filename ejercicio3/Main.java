package ulima.ejercicio3;

public class Main {
    public static void main(String[] args) {
        // Modificamos la configuración global
        GameConfig config = GameConfig.getInstance();
        config.setDatabaseUrl("jdbc:mysql://localhost:3306/ulima_game");
        config.setDebugMode(true);
        config.setMaxPlayers(50);

        // Usamos las clases que dependen de GameConfig
        GameSession session = new GameSession();
        session.startSession();

        NetworkManager.INSTANCE.connect();

        Database db = Database.getInstance();
        db.saveData();
        
        
    }
}
