
package ulima.ejercicio1;


public abstract class GameFactory {
    public abstract Game createGame();

    public void playGame() {
        Game game = createGame();
        System.out.println(game.getInfo());
        game.start();
    }
}


