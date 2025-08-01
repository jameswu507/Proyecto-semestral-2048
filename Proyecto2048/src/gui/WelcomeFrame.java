package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Pantalla de bienvenida del proyecto 2048.
 * Muestra título, logotipos, información de la asignatura, lista completa de estudiantes,
 * botón para iniciar el juego y la fecha de entrega.
 */
public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {
        setTitle("Presentación - Proyecto Final 2048");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ─────────────────────────────────────────────────────────────
        // 1. Panel de título con logotipos izquierda / derecha
        // ─────────────────────────────────────────────────────────────
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180)); // SteelBlue
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        titlePanel.setLayout(new BorderLayout());

        ImageIcon leftIcon  = loadIcon("/recursos/logo_left.png",  60, 60);
        ImageIcon rightIcon = loadIcon("/recursos/logo_right.png", 60, 60);

        titlePanel.add(new JLabel(leftIcon),  BorderLayout.WEST);

        JLabel titleLabel = new JLabel("UNIVERSIDAD TECNOLÓGICA DE PANAMÁ", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel, BorderLayout.CENTER);

        titlePanel.add(new JLabel(rightIcon), BorderLayout.EAST);
        add(titlePanel, BorderLayout.NORTH);

        // ─────────────────────────────────────────────────────────────
        // 2. Panel principal con info y estudiantes (usa BoxLayout para mostrar todo)
        // ─────────────────────────────────────────────────────────────
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Añade componentes con margen uniforme
        addCenteredLabel(mainPanel, "FACULTAD DE INGENIERÍA DE SISTEMAS COMPUTACIONALES", 18, true);
        addCenteredLabel(mainPanel, "LICENCIATURA EN INGENIERÍA DEL SOFTWARE", 16, false);
        addCenteredLabel(mainPanel, "Grupo: 1SF122", 16, false);

        // Separador visual
        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        separator.setForeground(new Color(70, 130, 180));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        separator.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(separator);

        addCenteredLabel(mainPanel, "PROYECTO FINAL: JUEGO 2048", 20, true);
        addCenteredLabel(mainPanel, "PROFESOR: Rodrigo Yángüez  ", 20, true);
        addCenteredLabel(mainPanel, "ESTUDIANTES:", 16, true);

        String[] students = {
                "1. Andrés Wu    -- 8-1027-2259",
                "2. Jaime Wu     -- 8-1024-2485",
                "3. Yongsheng Du -- E-8-199982",
                "4. Michael Chen -- 8-1034-732"
        };
        for (String student : students) {
            addCenteredLabel(mainPanel, student, 14, false);
        }

        add(mainPanel, BorderLayout.CENTER);

        // ─────────────────────────────────────────────────────────────
        // 3. Panel inferior con botón y fecha de entrega
        // ─────────────────────────────────────────────────────────────
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JButton startButton = new JButton("INICIAR JUEGO");
        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setBackground(new Color(70, 130, 180));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setMaximumSize(new Dimension(200, 40));

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new GameFrame().setVisible(true);
                dispose();
            }
        });

        JLabel dateLabel = new JLabel("Fecha de entrega: 1 de agosto de 2025");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        dateLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        footerPanel.add(startButton);
        footerPanel.add(dateLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    /**
     * Carga y escala un icono desde el classpath.
     */
    private ImageIcon loadIcon(String path, int width, int height) {
        java.net.URL url = getClass().getResource(path);
        if (url == null) {
            System.err.println("[WARNING] No se encontró la imagen: " + path);
            return new ImageIcon();
        }
        Image img = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    /**
     * Método de ayuda para crear y añadir etiquetas centradas con margen.
     */
    private void addCenteredLabel(JPanel parent, String text, int fontSize, boolean bold) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial", bold ? Font.BOLD : Font.PLAIN, fontSize));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        parent.add(label);
    }
}