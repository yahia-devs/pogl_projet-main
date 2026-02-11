package view;

import controller.GameController;
import inter.Observer;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.List;

public class vueAth extends JPanel implements Observer {
    private Plateau plateau;
    private GameController controller;
    private Font font;
    private JLabel modeLabel;

    public vueAth(Plateau plateau, GameController controller) {
        this.controller = controller;
        this.plateau = plateau;
        plateau.addObserver(this);

        setLayout(new GridBagLayout());
        setOpaque(false);

        try {
            font = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("Data/PlateauImages/pirate.ttf"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
        } catch (IOException | FontFormatException e) {
            System.err.println("Erreur chargement police : " + e.getMessage());
            font = new Font("Arial", Font.PLAIN, 12);
        }

        GridBagConstraints gbc = new GridBagConstraints();

        modeLabel = new JLabel(controller.getCurrentMode().toString());
        modeLabel.setFont(font.deriveFont(Font.BOLD, 20));
        modeLabel.setForeground(Color.WHITE);
        modeLabel.setOpaque(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NORTH;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(-110, 0, 0, 0);
        add(modeLabel, gbc);

        JPanel buttonContainer = new JPanel(new GridBagLayout());
        buttonContainer.setOpaque(false);
        buttonContainer.setPreferredSize(new Dimension(110, 80));

        JButton bouton = new JButton("Fin de tour");
        bouton.setPreferredSize(new Dimension(100, 30));
        bouton.setOpaque(false);
        bouton.setBackground(Color.BLACK);
        bouton.setForeground(Color.WHITE);
       bouton.setFocusPainted(true);
        bouton.setBorderPainted(true);
        bouton.addActionListener((ActionEvent e) -> {
            System.out.println("Fin de tour : "+Plateau.NB_TOURS);
           plateau.finTour();
        });

        buttonContainer.add(bouton);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(-110, 0, 0, 0);
        add(buttonContainer, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Image fond = ImageCharge.getInstance().getImage(ImageCharge.FOND);
        if (fond != null) {
            g.drawImage(fond, 0, 0, getWidth(), getHeight(), this);
            g.setColor(new Color(0, 0, 0, 120));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        paintJoueurs(g);
    }


    private void paintJoueurs(Graphics g) {
        List<Joueur> joueurs = plateau.getJoueurs();
        int acc = 0;

        int imageJoueurSize = 130;
        int imageJoueurHeight = imageJoueurSize - 20;
        int imageArtefactSize = 25;
        int imageCleSize = 25;
        int gap = 5;

        int x1 = 85;
        int x2 = 728; 
        int espace = imageJoueurSize + 170; 
        int y = 115;

        for (Joueur joueur : joueurs) {
            String nom = getNomJoueur(joueur);
            Image imageJoueur = getImageJoueur(joueur);

            int currentX;
            if (acc < 2) {
                currentX = x1 + (acc * espace);
            } else {
                currentX = x2 + ((acc - 2) * espace);
            }

            g.drawImage(imageJoueur, currentX, y, imageJoueurSize, imageJoueurHeight, null);

            int xArtefact = currentX + imageJoueurSize + 10; 
            int yArtefact = y;
            int artefactCount = 0;

            for (TypeArtefact artefact : joueur.getArtefacts()) {
                Image imageArtefact = getImageArtefact(artefact);
                int colonne = artefactCount * (imageArtefactSize + 5);
                g.drawImage(imageArtefact, xArtefact + colonne, yArtefact, imageArtefactSize, imageArtefactSize, null);
                artefactCount++;
            }
            
            int xCle = xArtefact;
            int yCle = yArtefact + imageArtefactSize + 50;
            int cleCount = 0;

            for (TypeCle cle : joueur.getCles()) {
                //g.setColor(Color.GREEN);
                Image imageCle = getImageCle(cle);
                int colonne = cleCount * (imageCleSize + 5);
                g.drawImage(imageCle,xCle + colonne, yCle, imageCleSize, imageCleSize,null);
                cleCount++;
            }

            acc++;
        }
    }





    public void paintArtefact(Graphics g) {
    }

    private String getNomJoueur(Joueur joueur) {
        if (joueur instanceof Explorateur) return "explorateur";
        if (joueur instanceof Plongeur) return "plongeur";
        if (joueur instanceof Pilote) return "pilote";
        if (joueur instanceof Messager) return "messager";
        return "";
    }

    private Image getImageJoueur(Joueur joueur) {
        if (joueur instanceof Explorateur) return ImageCharge.getInstance().getImage(ImageCharge.EXPLORATEUR);
        if (joueur instanceof Plongeur) return ImageCharge.getInstance().getImage(ImageCharge.PLONGEUR);
        if (joueur instanceof Pilote) return ImageCharge.getInstance().getImage(ImageCharge.PILOTE);
        if (joueur instanceof Messager) return ImageCharge.getInstance().getImage(ImageCharge.MESSAGER);
        return null;
    }

    private Image getImageArtefact(TypeArtefact artefact) {
        return switch (artefact) {
            case CALICE_DE_L_EAU -> ImageCharge.getInstance().getImage(ImageCharge.CALICE);
            case PIERRE_SACREE -> ImageCharge.getInstance().getImage(ImageCharge.PIERRE);
            case CRISTAL_DU_FEU -> ImageCharge.getInstance().getImage(ImageCharge.CRISTAL);
            case STATUE_DU_VENT -> ImageCharge.getInstance().getImage(ImageCharge.STATUE);
            default -> null;
        };
    }

    private Image getImageCle(TypeCle cle) {
        return switch (cle) {
            case TERRE -> ImageCharge.getInstance().getImage(ImageCharge.CLE_TERRE);
            case FEU -> ImageCharge.getInstance().getImage(ImageCharge.CLE_FEU);
            case AIR -> ImageCharge.getInstance().getImage(ImageCharge.CLE_AIR);
            case EAU -> ImageCharge.getInstance().getImage(ImageCharge.CLE_EAU);
            default -> null;
        };
    }

    private Color getCouleurArtefact(TypeArtefact artefact) {
        switch (artefact) {
            case CALICE_DE_L_EAU: return Color.BLUE;
            case PIERRE_SACREE: return Color.MAGENTA;
            case CRISTAL_DU_FEU: return Color.RED;
            case STATUE_DU_VENT: return Color.PINK;
            default: return Color.BLACK;
        }
    }

    @Override
    public void update() {
        modeLabel.setText(controller.getCurrentMode().toString());
        repaint();
    }
}