
package view;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class vueFinPartie extends JPanel {
    private Font font;

    public vueFinPartie() {
        setPreferredSize(new Dimension(600, 800));
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        try {
            font = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("Data/PlateauImages/pirate.ttf"));

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
        } catch (IOException | FontFormatException e) {
            System.err.println("Erreur chargement police : " + e.getMessage());
            font = new Font("Arial", Font.BOLD, 48);
        }

        JLabel gameOverLabel = new JLabel("GAME OVER", SwingConstants.CENTER);
        gameOverLabel.setFont(font.deriveFont(Font.BOLD, 48));
        gameOverLabel.setForeground(Color.RED);
        gameOverLabel.setOpaque(false);

        add(gameOverLabel, BorderLayout.CENTER);
    }
}
