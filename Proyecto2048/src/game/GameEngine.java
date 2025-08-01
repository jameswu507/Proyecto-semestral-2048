package game;

import java.io.IOException;
import java.nio.file.Path;

public class GameEngine {
    private GameState gameState;

    public GameEngine() {
        gameState = new GameState();
    }

    public void move(Direction direction) {
        if (!gameState.isGameOver() && !gameState.isWon()) {
            gameState.move(direction);
        }
    }

    public int[][] getGrid() {
        return gameState.getGrid();
    }

    public int getScore() {
        return gameState.getScore();
    }

    public boolean isGameOver() {
        return gameState.isGameOver();
    }

    public boolean isWon() {
        return gameState.isWon();
    }

    public void saveGame(String filePath) throws IOException {
        gameState.saveGame(Path.of(filePath));
    }

    public void loadGame(String filePath) throws IOException, NumberFormatException {
        gameState.loadGame(Path.of(filePath));
    }

    public void resetGame() {
        gameState = new GameState();
    }
}