package view;

import model.*;
import controller.GameController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.io.IOException;

public class vueSelectionPersonnage extends JPanel {

    private Plateau plateau;
    private vuePlateau vuePlateau;
    private GameWindow gameWindow;

    private int NB_JOUEUR = 0;
    private int joueurActuel = 0;
    private JLabel messageJoueur;
    private Font maFont;

    public vueSelectionPersonnage(Plateau plateau, vuePlateau vuePlateau, GameWindow gameWindow) {
        this.vuePlateau = vuePlateau;
        this.plateau = plateau;
        this.gameWindow = gameWindow;
        setOpaque(true);
        setBackground(Color.WHITE);

        try {
            maFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("Data/PlateauImages/pirate.ttf"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(maFont);
        } catch (IOException | FontFormatException e) {
            System.err.println("Erreur chargement police : " + e.getMessage());
            maFont = new Font("Arial", Font.PLAIN, 12); // Repli
        }




        afficherChoixNombreJoueurs();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Image fondImage = ImageCharge.getInstance().getImage(ImageCharge.FOND_SELECTION);
        if (fondImage != null) {
            g.drawImage(fondImage, 0, 0, getWidth(), getHeight(), this);
            g.setColor(new Color(0, 0, 0, 120));
            g.fillRect(0, 0, getWidth(), getHeight());
        } else {
            g.setColor(Color.DARK_GRAY);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    private void afficherChoixNombreJoueurs() {
        removeAll();
        JPanel contentPanel = new JPanel(new GridLayout(5,1,10,50));
        contentPanel.setPreferredSize(new Dimension(800, 800));
        contentPanel.setOpaque(false);
        contentPanel.setBackground(Color.RED);

        JLabel titre = new JLabel("L'ÎLE INTERDITE", SwingConstants.CENTER);
        titre.setFont(maFont.deriveFont(Font.BOLD, 24));
        titre.setForeground(Color.WHITE);
        contentPanel.add(titre);

        JLabel question = new JLabel("Combien de joueurs vont participer?", SwingConstants.CENTER);
        question.setBounds(10, 300, getWidth() - 20, getHeight() - 20);
        question.setFont(maFont.deriveFont(Font.BOLD, 16));
        question.setForeground(Color.WHITE);
        contentPanel.add(question);

        for (int i = 2; i <= 4; i++) {
            final int nbJoueurs = i;
            JButton boutonNbJoueurs = new JButton(nbJoueurs + " joueurs");
            boutonNbJoueurs.setFont(maFont.deriveFont(Font.BOLD, 14));
            boutonNbJoueurs.setBackground(new Color(0, 0, 0, 150));
            boutonNbJoueurs.setForeground(Color.WHITE);
            boutonNbJoueurs.setFocusPainted(false);
            boutonNbJoueurs.setOpaque(false);

            boutonNbJoueurs.addActionListener(e -> {
                NB_JOUEUR = nbJoueurs;
                joueurActuel = 0;
                afficherSelectionPersonnage();
            });
            contentPanel.add(boutonNbJoueurs);
        }

        add(contentPanel);
        revalidate();
        repaint();
    }

    private void afficherSelectionPersonnage() {
        removeAll();

        JPanel contentPanel = new JPanel(new GridLayout(5, 1, 0, 30));
        contentPanel.setOpaque(false);

      messageJoueur = new JLabel("Joueur " + (joueurActuel +1), SwingConstants.CENTER);
        messageJoueur.setFont(maFont.deriveFont(Font.BOLD, 18));
        messageJoueur.setForeground(Color.WHITE);
        contentPanel.add(messageJoueur);

        contentPanel.add(creerBoutonImage("Explorateur", ImageCharge.getInstance().getImage(ImageCharge.EXPLORATEUR), Color.GREEN));
        contentPanel.add(creerBoutonImage("Plongeur", ImageCharge.getInstance().getImage(ImageCharge.PLONGEUR), Color.BLUE));
        contentPanel.add(creerBoutonImage("Pilote", ImageCharge.getInstance().getImage(ImageCharge.PILOTE), Color.ORANGE));
        contentPanel.add(creerBoutonImage("Messager", ImageCharge.getInstance().getImage(ImageCharge.MESSAGER), Color.MAGENTA));

        add(contentPanel);
        revalidate();
        repaint();
    }

    private JButton creerBoutonImage(String nom, Image image, Color couleur) {
        JButton bouton;

        if (image != null) {
            ImageIcon icone = new ImageIcon(image);
            Image img = icone.getImage();
            Image newImg = img.getScaledInstance(200,150 , Image.SCALE_SMOOTH);
            icone = new ImageIcon(newImg);
            bouton = new JButton(icone);
            bouton.setOpaque(true);
        } else {
            bouton = new JButton(nom);
            bouton.setFont(maFont.deriveFont(Font.BOLD, 14));
            bouton.setBackground(Color.GRAY);
        }

        bouton.setPreferredSize(new Dimension(200,150 ));
        bouton.setBackground(couleur);
        bouton.setOpaque(false);
        bouton.setBorderPainted(false);
        bouton.setFocusPainted(true);

        bouton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        bouton.addActionListener((ActionEvent e) -> {
           // System.out.println("Joueur " + (joueurActuel + 1) + " a choisi : " + nom);
            Joueur joueurChoisi = null;

            switch (nom) {
                case "Explorateur":
                    joueurChoisi = new Explorateur();
                    break;
                case "Plongeur":
                    joueurChoisi = new Plongeur();
                    break;
                case "Pilote":
                    joueurChoisi = new Pilote();
                    break;
                case "Messager":
                    joueurChoisi = new Messager();
                    break;
            }

            if (joueurChoisi != null) {
                plateau.ajouterJoueur(joueurChoisi);
                System.out.println("joueur ajoute : " + joueurChoisi);
                vuePlateau.setJoueurActif(joueurChoisi);

                joueurActuel++;
                if (joueurActuel < NB_JOUEUR) {
                    messageJoueur.setText("Joueur " + (joueurActuel + 1) );
                } else {
                    plateau.demarrerJeu();
                    System.out.println("tous les joueur ont choisi debut de la partie.");
                    gameWindow.switchPlateau();
                }
            }
        });

        return bouton;
    }
}