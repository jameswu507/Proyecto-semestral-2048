package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Pantalla de bienvenida que muestra la información del proyecto
 */
public class WelcomeFrame extends JFrame {
    public WelcomeFrame() {
        setTitle("Presentación - Proyecto Final 2048");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 240, 240));

        // Panel de título
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel titleLabel = new JLabel("UNIVERSIDAD TECNOLÓGICA DE PANAMÁ");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);

        add(titlePanel, BorderLayout.NORTH);

        // Panel principal con GridBagLayout para mejor control
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 50, 15, 50);

        // Facultad
        JLabel facultyLabel = new JLabel("FACULTAD DE INGENIERÍA EN SISTEMAS COMPUTACIONALES");
        facultyLabel.setFont(new Font("Arial", Font.BOLD, 18));
        facultyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(facultyLabel, gbc);

        // Carrera
        JLabel careerLabel = new JLabel("LICENCIATURA EN INGENIERÍA DEL SOFTWARE");
        careerLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        careerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(careerLabel, gbc);

        // Grupo
        JLabel groupLabel = new JLabel("Grupo: 1SF122");
        groupLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        groupLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(groupLabel, gbc);

        // Separador
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(70, 130, 180));
        gbc.insets = new Insets(30, 50, 30, 50);
        mainPanel.add(separator, gbc);

        // Título del proyecto
        JLabel projectTitle = new JLabel("PROYECTO FINAL: JUEGO 2048");
        projectTitle.setFont(new Font("Arial", Font.BOLD, 20));
        projectTitle.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(projectTitle, gbc);

        // Estudiantes
        JLabel studentsTitle = new JLabel("ESTUDIANTES:");
        studentsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        studentsTitle.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(studentsTitle, gbc);

        // Lista de estudiantes
        String[] students = {
                "1. Andrés Wu    -- 8-1027-2259",
                "2. Jaime Wu     -- 8-1024-2485",
                "3. Yongsheng Du -- E-8-199982",
                "4. Michael Chen -- 8-1034-732"
        };

        for (String student : students) {
            JLabel studentLabel = new JLabel(student);
            studentLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            studentLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mainPanel.add(studentLabel, gbc);
        }

        // Profesor
        JLabel teacherLabel = new JLabel("PROFESOR: Rodrigo Yángüez");
        teacherLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        teacherLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(teacherLabel, gbc);

        // Fecha
        JLabel dateLabel = new JLabel("I SEMESTRE 2025");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(dateLabel, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Botón para iniciar el juego
        JButton startButton = new JButton("INICIAR JUEGO");
        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.setBackground(new Color(70, 130, 180));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Abrir el juego y cerrar la presentación
                new GameFrame().setVisible(true);
                dispose();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        buttonPanel.add(startButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}