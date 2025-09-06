/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.ejercicio1;

/**
 *
 * @author hassa
 */
public class PuzzleFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new PuzzleGame();
    }
}
