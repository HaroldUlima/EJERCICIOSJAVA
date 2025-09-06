/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.ejercicio1;

/**
 *
 * @author hassa
 */
public class Main {
    public static void main(String[] args) {
        GameFactory rpgFactory = new RPGFactory();
        rpgFactory.playGame();

        GameFactory fpsFactory = new FPSFactory();
        fpsFactory.playGame();

        GameFactory puzzleFactory = new PuzzleFactory();
        puzzleFactory.playGame();
    }
}
