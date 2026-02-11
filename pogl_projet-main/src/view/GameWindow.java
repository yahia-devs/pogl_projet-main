
package view;

import model.Plateau;
import inter.Observer;

import javax.swing.*;
import java.awt.*;

public class GameWindow implements Observer {
    private JFrame fenetre;
    private vuePlateau vuePlateau;
    private vueSelectionPersonnage vueSelectionPersonnage;
    private vueAth vueAth;
    private vueFinPartie vueFinPartie;
    private vueWinPartie vueWinPartie;
    private JPanel panneau;
    private CardLayout cardLayout;
    private Plateau plateau;

    public GameWindow(Plateau p) {
        this.plateau = p;
        plateau.addObserver(this);

        fenetre = new JFrame();
        fenetre.setTitle("Ile Interdite");

        cardLayout = new CardLayout();
        panneau = new JPanel(cardLayout);
        panneau.setBackground(Color.RED);

        vuePlateau = new vuePlateau(p);
        vueSelectionPersonnage = new vueSelectionPersonnage(p, vuePlateau, this);
        vueAth = new vueAth(p, vuePlateau.getController());
        vueFinPartie = new vueFinPartie();
        vueWinPartie = new vueWinPartie();

        Image backgroundImagePlateau = ImageCharge.getInstance().getImage(ImageCharge.FOND_SELECTION);
        JPanel interne = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImagePlateau != null) {
                    g.drawImage(backgroundImagePlateau, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        interne.setOpaque(false);

        JPanel plateauContainer = new JPanel(new GridBagLayout());
        plateauContainer.setOpaque(false);
        plateauContainer.setBackground(Color.RED);
        plateauContainer.add(vuePlateau);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.BOTH;

        interne.add(plateauContainer, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        interne.add(vueAth, gbc);

        Image backgroundImageSelection = ImageCharge.getInstance().getImage(ImageCharge.FOND_SELECTION);
        JPanel selectionPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImageSelection != null) {
                    g.drawImage(backgroundImageSelection, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        selectionPanel.setOpaque(false);
        selectionPanel.add(vueSelectionPersonnage, BorderLayout.CENTER);

        panneau.add(selectionPanel, "selection");
        panneau.add(interne, "interne");
        panneau.add(vueFinPartie, "fin");
        panneau.add(vueWinPartie, "win");

        fenetre.setContentPane(panneau);
        cardLayout.show(panneau, "selection");

        fenetre.setExtendedState(JFrame.MAXIMIZED_BOTH);
        fenetre.setUndecorated(true);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setVisible(true);
    }

    public void switchPlateau() {
        cardLayout.show(panneau, "interne");
    }

    public void switchFin() {
        cardLayout.show(panneau, "fin");
    }

    public void switchWin() {
        cardLayout.show(panneau, "win");
    }

    public void afficherMessage(String titre, String message) {
        JOptionPane.showMessageDialog(fenetre, message, titre, JOptionPane.INFORMATION_MESSAGE);
    }

    public JFrame getFenetre() {
        return fenetre;
    }

    @Override
    public void update() {
        if (!plateau.isPartie()) {
            System.out.println("GameWindow: partie terminée, affichage de l'écran de fin");
            switchFin();
        }else if (plateau.getWin()){
            System.out.println("GameWindow: gagner");
            switchWin();
        }
    }
}