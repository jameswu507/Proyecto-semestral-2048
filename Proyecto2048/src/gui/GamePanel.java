package gui;

import game.GameEngine;
import game.Direction;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Panel principal del juego que maneja la interfaz gráfica y la interacción del usuario
 */
public class GamePanel extends JPanel {
    private final GameEngine gameEngine;
    private static final int TILE_SIZE = 100;
    private static final int PADDING = 10;
    private static final int ARC = 15;

    /**
     * Constructor que inicializa el panel del juego
     * @param gameEngine Motor del juego
     */
    public GamePanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setPreferredSize(new Dimension(4 * TILE_SIZE + 5 * PADDING, 4 * TILE_SIZE + 5 * PADDING + 40));
        setBackground(new Color(0xbbada0));
        setFocusable(true);

        // Manejar eventos de teclado
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });
    }

    /**
     * Maneja las pulsaciones de teclas
     * @param e Evento de teclado
     */
    private void handleKeyPress(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                gameEngine.move(Direction.UP);
                break;
            case KeyEvent.VK_DOWN:
                gameEngine.move(Direction.DOWN);
                break;
            case KeyEvent.VK_LEFT:
                gameEngine.move(Direction.LEFT);
                break;
            case KeyEvent.VK_RIGHT:
                gameEngine.move(Direction.RIGHT);
                break;
            case KeyEvent.VK_S:
                saveGame();
                break;
            case KeyEvent.VK_L:
                loadGame();
                break;
            case KeyEvent.VK_R:
                resetGame();
                break;
        }
        repaint();
    }

    /**
     * Guarda el juego actual
     */
    private void saveGame() {
        try {
            gameEngine.saveGame("2048_save.txt");
            JOptionPane.showMessageDialog(this,
                    "¡Juego guardado exitosamente!",
                    "Guardar",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error guardando juego: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Carga un juego guardado
     */
    private void loadGame() {
        try {
            gameEngine.loadGame("2048_save.txt");
            JOptionPane.showMessageDialog(this,
                    "¡Juego cargado exitosamente!",
                    "Cargar",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error cargando juego: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reinicia el juego
     */
    private void resetGame() {
        gameEngine.resetGame();
        JOptionPane.showMessageDialog(this,
                "¡Juego reiniciado!",
                "Nuevo juego",
                JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar puntuación
        drawScore(g2d);

        // Dibujar tablero
        int[][] grid = gameEngine.getGrid();
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                drawTile(g2d, grid[row][col], col, row);
            }
        }

        // Dibujar mensajes de estado
        if (gameEngine.isGameOver()) {
            drawGameOver(g2d);
        } else if (gameEngine.isWon()) {
            drawWinMessage(g2d);
        }
    }

    /**
     * Dibuja la puntuación actual
     * @param g2d Contexto gráfico
     */
    private void drawScore(Graphics2D g2d) {
        g2d.setColor(new Color(0x8f7a66));
        g2d.setFont(new Font("SansSerif", Font.BOLD, 20));

        String scoreText = "Puntuación: " + gameEngine.getScore();
        FontMetrics fm = g2d.getFontMetrics();
        int x = PADDING;
        int y = PADDING + fm.getAscent();

        g2d.drawString(scoreText, x, y);
    }

    /**
     * Dibuja una ficha del juego
     * @param g Contexto gráfico
     * @param value Valor de la ficha
     * @param x Posición x en el tablero
     * @param y Posición y en el tablero
     */
    private void drawTile(Graphics2D g, int value, int x, int y) {
        int xOffset = x * TILE_SIZE + (x + 1) * PADDING;
        int yOffset = y * TILE_SIZE + (y + 1) * PADDING + 30; // Ajuste para la puntuación

        g.setColor(TileColors.getBackground(value));
        g.fillRoundRect(xOffset, yOffset, TILE_SIZE, TILE_SIZE, ARC, ARC);

        if (value != 0) {
            g.setColor(TileColors.getForeground(value));

            // Seleccionar tamaño de fuente basado en el valor
            Font font;
            if (value > 1000) {
                font = new Font("SansSerif", Font.BOLD, 24);
            } else if (value > 64) {
                font = new Font("SansSerif", Font.BOLD, 32);
            } else {
                font = new Font("SansSerif", Font.BOLD, 36);
            }
            g.setFont(font);

            String s = String.valueOf(value);
            FontMetrics fm = g.getFontMetrics();
            int sx = xOffset + (TILE_SIZE - fm.stringWidth(s)) / 2;
            int sy = yOffset + (TILE_SIZE - fm.getHeight()) / 2 + fm.getAscent();

            g.drawString(s, sx, sy);
        }
    }

    /**
     * Dibuja el mensaje de juego terminado
     * @param g Contexto gráfico
     */
    private void drawGameOver(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        String text = "¡Juego Terminado!";
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(text, x, y);

        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        String restart = "Presiona 'R' para reiniciar";
        fm = g.getFontMetrics();
        x = (getWidth() - fm.stringWidth(restart)) / 2;
        y += fm.getHeight() + 10;
        g.drawString(restart, x, y);
    }

    /**
     * Dibuja el mensaje de victoria
     * @param g Contexto gráfico
     */
    private void drawWinMessage(Graphics2D g) {
        g.setColor(new Color(255, 215, 0, 150));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        String text = "¡Ganaste!";
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(text, x, y);

        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        String continueText = "Continúa jugando...";
        fm = g.getFontMetrics();
        x = (getWidth() - fm.stringWidth(continueText)) / 2;
        y += fm.getHeight() + 10;
        g.drawString(continueText, x, y);
    }
}