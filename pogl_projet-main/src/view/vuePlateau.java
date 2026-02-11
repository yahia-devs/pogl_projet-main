package view;

import inter.Observer;
import model.*;
import controller.GameController;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class vuePlateau extends JPanel implements Observer {
    public static final int GAP = 25;
    public static final int LONGUEUR = Plateau.CASE_WIDTH * Plateau.WIDTH + (Plateau.WIDTH + 1) * GAP;
    public static final int LARGEUR = Plateau.CASE_HEIGHT * Plateau.HEIGHT + (Plateau.HEIGHT + 1) * GAP;

    private Plateau p;
    private CaseView[][] grille;
    private List<vueJoueur> vuesJoueurs;
    private JLayeredPane layeredPane;
    private GameController controller;

    public vuePlateau(Plateau p) {
        this.p = p;
        p.addObserver(this);

        setOpaque(false);
        setPreferredSize(new Dimension(LONGUEUR, LARGEUR));

        layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(LONGUEUR, LARGEUR));

        JPanel grillePanel = new JPanel();
        grillePanel.setOpaque(false);
        grillePanel.setLayout(new GridLayout(Plateau.WIDTH, Plateau.HEIGHT, GAP, GAP));
        grillePanel.setBounds(GAP, GAP, LONGUEUR - 2 * GAP, LARGEUR - 2 * GAP);

        this.controller = new GameController(p, this);
        grille = new CaseView[Plateau.WIDTH][Plateau.HEIGHT];
        for (int i = 0; i < Plateau.WIDTH; i++) {
            for (int j = 0; j < Plateau.HEIGHT; j++) {
                grille[j][i] = new CaseView(p.getCase(j, i), controller);
                grillePanel.add(grille[j][i]);
            }
        }
        layeredPane.add(grillePanel, JLayeredPane.DEFAULT_LAYER);

        vuesJoueurs = new ArrayList<>();
        add(layeredPane);
    }

    public Plateau getP() {
        return p;
    }

    public void setJoueurActif(Joueur joueurAjoute) {
        for (vueJoueur vue : vuesJoueurs) {
            if (vue.getJoueur() == joueurAjoute) {
                vue.setEstJoueurCourant(joueurAjoute == p.getJoueur());
                int x = GAP + joueurAjoute.getX() * (Plateau.CASE_WIDTH + GAP);
                int y = GAP + joueurAjoute.getY() * (Plateau.CASE_HEIGHT + GAP);
                vue.setBounds(x, y, Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT);
                return;
            }
        }
        vueJoueur vue = new vueJoueur(joueurAjoute);
        vue.setEstJoueurCourant(joueurAjoute == p.getJoueur());
        int x = GAP + joueurAjoute.getX() * (Plateau.CASE_WIDTH + GAP);
        int y = GAP + joueurAjoute.getY() * (Plateau.CASE_HEIGHT + GAP);
        vue.setBounds(x, y, Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT);
        vuesJoueurs.add(vue);
        layeredPane.add(vue, JLayeredPane.PALETTE_LAYER);
        update();
    }

    @Override
    public void update() {
        Joueur joueurCourant = p.getJoueur();
        for (vueJoueur vue : vuesJoueurs) {
            Joueur joueur = vue.getJoueur();
            if (joueur != null) {
                vue.setEstJoueurCourant(joueur == joueurCourant);
                int x = GAP + joueur.getX() * (Plateau.CASE_WIDTH + GAP);
                int y = GAP + joueur.getY() * (Plateau.CASE_HEIGHT + GAP);
                vue.setBounds(x, y, Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT);
                vue.repaint();
            } else {
                System.out.println("Joueur null dans vueJoueur");
            }
        }
        layeredPane.repaint();
    }

    public List<vueJoueur> getVuesJoueurs() {
        return vuesJoueurs;
    }

    public CaseView getCase(int x, int y) {
        return grille[x][y];
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
      //Image background = ImageCharge.getInstance().getImage(ImageCharge.FOND_SELECTION);
        //if (background != null) {
          // g.drawImage(background, 0, 0, LONGUEUR, LARGEUR, null);
            //} else {
            //g.setColor(CaseView.COULEE_COLOR);
            //g.fillRect(0, 0, LONGUEUR, LARGEUR);
            //}
       // }
    }

    public GameController getController() {
        return controller;
    }

    public JLayeredPane getLayeredPane() {
        return layeredPane;
    }

    public void afficherDeplacementPossible(int x, int y) {
        JPanel casePanel = getCase(x, y);
        casePanel.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        Timer timer = new Timer(1000, e -> {
            casePanel.setBorder(null);
            ((Timer)e.getSource()).stop();
        });
        timer.setRepeats(false);
        timer.start();
    }

    public void afficherDeplacementImpossible(int x, int y) {
        JPanel casePanel = getCase(x, y);
        casePanel.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        Timer timer = new Timer(1000, e -> {
            casePanel.setBorder(null);
            ((Timer)e.getSource()).stop();
        });
        timer.setRepeats(false);
        timer.start();
    }
}