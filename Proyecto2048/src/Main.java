import gui.WelcomeFrame;
import javax.swing.SwingUtilities;

/**
 * Clase principal que inicia la aplicación
 */
public class Main {
    public static void main(String[] args) {
        // Usar SwingUtilities para asegurar la creación segura de componentes GUI
        SwingUtilities.invokeLater(() -> {
            WelcomeFrame welcomeFrame = new WelcomeFrame();
            welcomeFrame.setVisible(true);
        });
    }
}