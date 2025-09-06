
package ulima.ejercicio1;


public class RPGFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new RPGGame();
    }
}

