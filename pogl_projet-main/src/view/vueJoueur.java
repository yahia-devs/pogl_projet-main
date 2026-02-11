package view;

import inter.Observer;
import model.*;

import javax.swing.*;
import java.awt.*;

public class vueJoueur extends JPanel implements Observer {
    private Joueur joueur;
    private boolean estJoueurCourant;
    private static int compteurJoueurs = 0;

    public vueJoueur(Joueur joueur) {
        this.joueur = joueur;
        if (joueur != null) {
            joueur.addObserver(this);
            compteurJoueurs++;
        }
        this.estJoueurCourant = false;
        setOpaque(false);
        setPreferredSize(new Dimension(Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT));
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setEstJoueurCourant(boolean estJoueurCourant) {
        this.estJoueurCourant = estJoueurCourant;
        repaint();
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
        if (joueur != null) {
            joueur.addObserver(this);
        }
        update();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (joueur != null) {
            drawJoueur(g);
        }
    }

    private void drawJoueur(Graphics g) {
        int taille = Plateau.CASE_WIDTH / 2;
        int x = (getWidth() - taille) / 2;
        int y = (getHeight() - taille) / 2;

        Image img = null;
        if (joueur instanceof Pilote) {
            img = ImageCharge.getInstance().getImage(ImageCharge.PILOTE_PION);
        } else if (joueur instanceof Explorateur) {
            img = ImageCharge.getInstance().getImage(ImageCharge.EXPLORATEUR_PION);
        } else if (joueur instanceof Plongeur) {
            img = ImageCharge.getInstance().getImage(ImageCharge.PLONGEUR_PION);
        } else if (joueur instanceof Messager) {
            img = ImageCharge.getInstance().getImage(ImageCharge.MESSAGER_PION);
        }

        if (img != null) {
            g.drawImage(img, x, y, taille, taille, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(x, y, taille, taille);
        }

        if (estJoueurCourant) {
            g.setColor(Color.YELLOW);
            g.drawOval(x - 2, y - 2, taille + 4, taille + 4);
        }
    }

    @Override
    public void update() {
        repaint();
    }
}