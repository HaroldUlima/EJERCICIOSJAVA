
package ulima.ejercicio1;


public abstract class Game {
    protected String name;

    public abstract void start();

    public String getInfo() {
        return "Game: " + name;
    }
}

