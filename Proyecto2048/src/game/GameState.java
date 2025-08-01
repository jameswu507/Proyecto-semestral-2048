package game;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class GameState {
    private int[][] grid;
    private int score;
    private boolean gameOver;
    private boolean won;

    public GameState() {
        grid = new int[4][4];
        score = 0;
        gameOver = false;
        won = false;
        addRandomTile();
        addRandomTile();
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWon() {
        return won;
    }

    public void addRandomTile() {
        int emptyCount = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 0) emptyCount++;
            }
        }

        if (emptyCount == 0) return;

        int value = Math.random() < 0.9 ? 2 : 4;
        int position = (int) (Math.random() * emptyCount);
        int count = 0;

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (grid[row][col] == 0) {
                    if (count == position) {
                        grid[row][col] = value;
                        return;
                    }
                    count++;
                }
            }
        }
    }

    public boolean move(Direction direction) {
        int[][] previous = new int[4][4];
        for (int i = 0; i < 4; i++) {
            previous[i] = Arrays.copyOf(grid[i], grid[i].length);
        }

        switch (direction) {
            case UP:
                moveUp();
                break;
            case DOWN:
                moveDown();
                break;
            case LEFT:
                moveLeft();
                break;
            case RIGHT:
                moveRight();
                break;
        }

        boolean moved = !Arrays.deepEquals(previous, grid);

        if (moved) {
            addRandomTile();
            checkGameStatus();
        }

        return moved;
    }

    private void moveUp() {
        for (int col = 0; col < 4; col++) {
            int index = 0;
            for (int row = 0; row < 4; row++) {
                if (grid[row][col] != 0) {
                    if (index != row) {
                        grid[index][col] = grid[row][col];
                        grid[row][col] = 0;
                    }
                    index++;
                }
            }

            for (int row = 0; row < 3; row++) {
                if (grid[row][col] != 0 && grid[row][col] == grid[row + 1][col]) {
                    grid[row][col] *= 2;
                    score += grid[row][col];
                    grid[row + 1][col] = 0;

                    for (int k = row + 1; k < 3; k++) {
                        grid[k][col] = grid[k + 1][col];
                        grid[k + 1][col] = 0;
                    }
                }
            }
        }
    }

    private void moveDown() {
        for (int col = 0; col < 4; col++) {
            int index = 3;
            for (int row = 3; row >= 0; row--) {
                if (grid[row][col] != 0) {
                    if (index != row) {
                        grid[index][col] = grid[row][col];
                        grid[row][col] = 0;
                    }
                    index--;
                }
            }

            for (int row = 3; row > 0; row--) {
                if (grid[row][col] != 0 && grid[row][col] == grid[row - 1][col]) {
                    grid[row][col] *= 2;
                    score += grid[row][col];
                    grid[row - 1][col] = 0;

                    for (int k = row - 1; k > 0; k--) {
                        grid[k][col] = grid[k - 1][col];
                        grid[k - 1][col] = 0;
                    }
                }
            }
        }
    }

    private void moveLeft() {
        for (int row = 0; row < 4; row++) {
            int index = 0;
            for (int col = 0; col < 4; col++) {
                if (grid[row][col] != 0) {
                    if (index != col) {
                        grid[row][index] = grid[row][col];
                        grid[row][col] = 0;
                    }
                    index++;
                }
            }

            for (int col = 0; col < 3; col++) {
                if (grid[row][col] != 0 && grid[row][col] == grid[row][col + 1]) {
                    grid[row][col] *= 2;
                    score += grid[row][col];
                    grid[row][col + 1] = 0;

                    for (int k = col + 1; k < 3; k++) {
                        grid[row][k] = grid[row][k + 1];
                        grid[row][k + 1] = 0;
                    }
                }
            }
        }
    }

    private void moveRight() {
        for (int row = 0; row < 4; row++) {
            int index = 3;
            for (int col = 3; col >= 0; col--) {
                if (grid[row][col] != 0) {
                    if (index != col) {
                        grid[row][index] = grid[row][col];
                        grid[row][col] = 0;
                    }
                    index--;
                }
            }

            for (int col = 3; col > 0; col--) {
                if (grid[row][col] != 0 && grid[row][col] == grid[row][col - 1]) {
                    grid[row][col] *= 2;
                    score += grid[row][col];
                    grid[row][col - 1] = 0;

                    for (int k = col - 1; k > 0; k--) {
                        grid[row][k] = grid[row][k - 1];
                        grid[row][k - 1] = 0;
                    }
                }
            }
        }
    }

    private void checkGameStatus() {
        for (int[] row : grid) {
            for (int value : row) {
                if (value == 2048) {
                    won = true;
                    return;
                }
            }
        }

        gameOver = true;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (grid[i][j] == 0) {
                    gameOver = false;
                    return;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == grid[i][j + 1]) {
                    gameOver = false;
                    return;
                }
            }
        }

        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 3; i++) {
                if (grid[i][j] == grid[i + 1][j]) {
                    gameOver = false;
                    return;
                }
            }
        }
    }

    public void saveGame(Path filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            writer.write(score + "\n");
            for (int[] row : grid) {
                for (int i = 0; i < row.length; i++) {
                    writer.write(String.valueOf(row[i]));
                    if (i < row.length - 1) writer.write(" ");
                }
                writer.write("\n");
            }
        } catch (IOException | SecurityException e) {
            throw new IOException("Error guardando el juego: " + e.getMessage(), e);
        }
    }

    public void loadGame(Path filePath) throws IOException, NumberFormatException {
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String scoreLine = reader.readLine();
            if (scoreLine == null) {
                throw new IOException("Archivo de guardado vacío");
            }

            score = Integer.parseInt(scoreLine.trim());
            grid = new int[4][4];

            for (int i = 0; i < 4; i++) {
                String line = reader.readLine();
                if (line == null) {
                    throw new IOException("Archivo de guardado incompleto");
                }

                String[] values = line.trim().split("\\s+");
                if (values.length != 4) {
                    throw new IOException("Formato de cuadrícula inválido en el archivo de guardado");
                }

                for (int j = 0; j < 4; j++) {
                    try {
                        grid[i][j] = Integer.parseInt(values[j]);
                    } catch (NumberFormatException e) {
                        throw new NumberFormatException("Número inválido en la posición [" + i + "," + j + "]: " + values[j]);
                    }
                }
            }

            won = false;
            gameOver = false;
            checkGameStatus();
        } catch (IOException | SecurityException e) {
            throw new IOException("Error cargando el juego: " + e.getMessage(), e);
        }
    }
}