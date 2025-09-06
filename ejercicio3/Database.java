package ulima.ejercicio3;

public class Database {
    private static Database instance;

    private Database() {}

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void saveData() {
        GameConfig config = GameConfig.getInstance();
        System.out.println("Guardando datos en " + config.getDatabaseUrl());
    }
}
