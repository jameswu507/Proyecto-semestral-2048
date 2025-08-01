package gui;

import java.awt.Color;

/**
 * Clase que proporciona los colores para las fichas del juego
 */
public class TileColors {
    private static final Color[] BACKGROUNDS = {
            new Color(0xcdc1b4), // 0
            new Color(0xDAE3EE), // 2
            new Color(0xC8EDED), // 4
            new Color(0x79F2F2), // 8
            new Color(0x63C9F5), // 16
            new Color(0x5F8FF6), // 32
            new Color(0x3B44F6), // 64
            new Color(0x7274ED), // 128
            new Color(0x7F61ED), // 256
            new Color(0xB350ED), // 512
            new Color(0xED3FEA), // 1024
            new Color(0xED2E94)  // 2048
    };

    private static final Color[] FOREGROUNDS = {
            new Color(0x776e65),
            new Color(0x776e65),
            new Color(0x776e65),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2),
            new Color(0xf9f6f2)
    };

    /**
     * Obtiene el color de fondo para una ficha con el valor especificado
     * @param value Valor de la ficha
     * @return Color de fondo correspondiente
     */
    public static Color getBackground(int value) {
        if (value == 0) return BACKGROUNDS[0];
        int index = (int) (Math.log(value) / Math.log(2));
        return index < BACKGROUNDS.length ? BACKGROUNDS[index] : BACKGROUNDS[BACKGROUNDS.length - 1];
    }

    /**
     * Obtiene el color de texto para una ficha con el valor especificado
     * @param value Valor de la ficha
     * @return Color de texto correspondiente
     */
    public static Color getForeground(int value) {
        if (value == 0) return FOREGROUNDS[0];
        int index = (int) (Math.log(value) / Math.log(2));
        return index < FOREGROUNDS.length ? FOREGROUNDS[index] : FOREGROUNDS[FOREGROUNDS.length - 1];
    }
}