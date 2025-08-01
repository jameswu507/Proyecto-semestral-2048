package gui;

import game.GameEngine;
import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        GameEngine gameEngine = new GameEngine();
        GamePanel gamePanel = new GamePanel(gameEngine);

        setTitle("Juego 2048");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(gamePanel);
        pack();
        setLocationRelativeTo(null);

        showInstructions();
    }

    private void showInstructions() {
        String instructions = "<html><div style='text-align:center; width:350px; padding:10px;'>"
                + "<h2 style='color:#8f7a66;'>Instrucciones del 2048</h2>"
                + "<p>Usa las <b>FLECHAS DEL TECLADO</b> para mover las fichas</p>"
                + "<p>Combina fichas con el mismo número para crear una nueva ficha con la suma de ambas</p>"
                + "<p>El objetivo es crear una ficha con el número <b>2048</b>!</p>"
                + "<br>"
                + "<p style='background-color:#eee4da; padding:5px; border-radius:5px;'><b>Controles:</b></p>"
                + "<p>↑ → ↓ ← - Mover fichas</p>"
                + "<p><b>S</b> - Guardar juego</p>"
                + "<p><b>L</b> - Cargar juego guardado</p>"
                + "<p><b>R</b> - Reiniciar juego</p>"
                + "</div></html>";

        JOptionPane.showMessageDialog(this,
                instructions,
                "Cómo jugar",
                JOptionPane.INFORMATION_MESSAGE);
    }
}