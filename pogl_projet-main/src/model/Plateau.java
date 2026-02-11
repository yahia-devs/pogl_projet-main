
package model;

import java.util.*;

import inter.Observable;

public class Plateau extends Observable {
    public static final int WIDTH = 6;
    public static final int HEIGHT = 6;
    public static final int CASE_WIDTH = 80;
    public static final int CASE_HEIGHT = 80;
    public static final int ACTIONS_PAR_TOUR = 3;
    public static boolean GAGNER = false;
    public static int NB_ARTEFACT = 0;
    private Set<Temple> temples;
    private Set<Case> tuiles;
    private Heliport[]  heliports;
    public static int NB_TOURS = 0;
    private Case[][] grid;
    private List<Joueur> joueurs;
    private Joueur joueurCourant;
    private Iterator<Joueur> ordreJoueurs;
    private int actionRestante;
    private boolean partieEnCours;
    private boolean win ;

    public Plateau() {
        joueurs = new ArrayList<>();
        temples = new HashSet<>();
        tuiles = new HashSet<>();
        heliports = new Heliport[2];
        grid = new Case[WIDTH][HEIGHT];

        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                grid[i][j] = new Case(this, i, j, etatCase.NON_INONDEE);
            }
        }
        grid[0][0].coulee();
        grid[0][1].coulee();
        grid[0][4].coulee();
        grid[0][5].coulee();

        grid[1][0].coulee();
        grid[1][5].coulee();

        grid[4][0].coulee();
        grid[4][5].coulee();

        grid[5][0].coulee();
        grid[5][1].coulee();
        grid[5][4].coulee();
        grid[5][5].coulee();

        partieEnCours = true;
        win = false;
        actionRestante = 3;
        //randomInnondation();
        initTemple();
        initHeliport();
        getTuiles();
        getTemples();
        randomInnondation();
        notifyObservers();
       /* for (Joueur joueur : joueurs) {
            System.out.println("Jouer test :" +joueur);
            joueur.addCle(TypeCle.TERRE);
            joueur.addCle(TypeCle.EAU);
        }*/
    }

    public List<int[]> getCaseNonCoule(){
        List<int[]> casesNonCoulees = new ArrayList<>();

        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                if (grid[i][j].getEtat() == etatCase.NON_INONDEE || grid[i][j].getEtat() == etatCase.INONDEE) {
                    casesNonCoulees.add(new int[]{i, j});
                }
            }
        }
        return casesNonCoulees;
    }


    public void initTemple() {
        TypeArtefact[] t = TypeArtefact.values();
        Random random = new Random();
        List<int[]> casesNonCoulees = getCaseNonCoule();
        Collections.shuffle(casesNonCoulees, random);
        for (int i = 0; i < 8 ; i++) {
            int[] pos = casesNonCoulees.get(i);
            int x = pos[0];
            int y = pos[1];
            Temple temple = new Temple(this, x, y, etatCase.NON_INONDEE, t[i%4]);
            setCase(x, y, temple);
            temples.add(temple);
        }
        notifyObservers();
    }

    public void initHeliport() {
        Random random = new Random();
        List<int[]> casesNonCoulees = getCaseNonCoule();
        List<int[]> casesValides = new ArrayList<>();
        for (int[] pos : casesNonCoulees) {
            int x = pos[0];
            int y = pos[1];
            if (!getCase(x, y).isTemple()) {
                casesValides.add(pos);
            }
        }
        Collections.shuffle(casesValides, random);
        for (int i = 0; i < 2; i++) {
            int[] pos = casesValides.get(i);
            int x = pos[0];
            int y = pos[1];
            Heliport heliport = new Heliport(this, x, y, etatCase.NON_INONDEE);
            setCase(x, y, heliport);
            heliports[i] = heliport;
        }
        notifyObservers();
    }


    public Case[][] getGrid() {
        return grid;
    }

    public void setJoueurCourant(Joueur joueurCourant) {
        this.joueurCourant = joueurCourant;
        notifyObservers();
    }

    public Case getCase(int x, int y) {
        if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
            return grid[x][y];
        }
        return null;
    }

    /*public int getNbArtefact(){
        return NB_ARTEFACT;
    }*/

    public void setCase(int x, int y, Case newCase) {
        if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
            grid[x][y] = newCase;
            notifyObservers();
        }
    }

    public void randomInnondation() {
        Random random = new Random();
        if (NB_TOURS == 0) {
            System.out.println("toursssss : "+NB_TOURS);
            int acc = 0;
            while (acc < 6) {
                int x = random.nextInt(WIDTH);
                int y = random.nextInt(HEIGHT);
                Case c = getCase(x, y);
                if(c.getEtat() == etatCase.INONDEE || c.getEtat() == etatCase.COULEE ||c.isTemple()|| c instanceof Heliport) {
                    continue;
                }else {
                    c.inonder();
                    acc++;
                }
                   // acc++;

            }
            NB_TOURS++;
            notifyObservers();
        } else {
            List<int[]> casesNonCoulees = getCaseNonCoule();
            Collections.shuffle(casesNonCoulees, random);
            int casesInondees = 0;
            for (int[] pos : casesNonCoulees) {
                if (casesInondees >= 2) {
                    break;
                }
                int x = pos[0];
                int y = pos[1];
                Case c = getCase(x, y);

                if (c.getEtat() == etatCase.INONDEE) {
                    c.coulee();
                } else if (c.getEtat() == etatCase.NON_INONDEE) {
                    c.inonder();
                }
                casesInondees++;
            }
        }
            NB_TOURS++;
            notifyObservers();
        }




    public void getTemples() {
        temples = new HashSet<>();
        for (Case[] row : grid) {
            for (Case c : row) {
                if (c.isTemple()) {
                    temples.add((Temple) c);
                }
            }
        }
    }

    public void getTuiles() {
        tuiles = new HashSet<>();
        for (Case[] row : grid) {
            for (Case c : row) {
                if (!c.isTemple()) {
                    tuiles.add(c);
                }
            }
        }
    }

    public void ajouterJoueur(Joueur joueur) {
        Case spawnCase = spawnJoueur();
        joueur.setCurrentCase(spawnCase);
        spawnCase.setJoueur(joueur);
        joueurs.add(joueur);
        notifyObservers();
    }

    public Joueur getJoueur() {
        return joueurCourant;
    }

    public List<Joueur> getJoueurs() {
        return joueurs;
    }

   /* public Joueur getAutreJoueur() {
        for (Joueur joueur : joueurs) {
            if (joueur.getId() == 6) {
                return joueur;
            }
        }
        return joueurCourant;
    }*/

    public void finTour() {
        if (partieEnCours) {
            randomInnondation();
            NB_TOURS++;
            if (ordreJoueurs == null || !ordreJoueurs.hasNext()) {
                if (joueurs.isEmpty()) {
                    throw new IllegalStateException("aucun joueur disponible pour continuer le jeu.");
                }
                ordreJoueurs = joueurs.iterator();
            }
            joueurCourant = ordreJoueurs.next();

            actionRestante = 3;
            System.out.println("avantDrop  Tour  :" + NB_TOURS);
            afficheCles();
            System.out.println("apres drop Tour  :" + NB_TOURS);
           // afficheCles();
            randomDrop();
            System.out.println("Nombres Atefacts : "+NB_ARTEFACT);
           afficheCles();
           verifierFinPartie();
            notifyObservers();
        }
    }


    public void afficheCles (){
        for(Joueur joueur: joueurs) {
            System.out.println("Joueur " + joueur.getNom() + " : " + joueur.getCles());
        }
    }

    public boolean allTempleSub() {
        for (Temple t : temples) {
            if (t.getEtat() == etatCase.COULEE && t.getArtefact() != TypeArtefact.RIEN) {
                return true;
            }
        }
        return false;
    }

    public boolean heliportSub() {
        for(int i = 0 ; i < heliports.length ;i ++ ){
            if(heliports[i].getEtat() == etatCase.COULEE){
                return true;

            }
        }
        return false;
    }

    public boolean isPartie() {
        return partieEnCours;
    }

    public void aGagner (){
        System.out.println("Gagner !!!");
        win = true;
        notifyObservers();
    }

    public int getActionRestante() {
        return actionRestante;
    }



    public void setActionRestante(int actionRestante) {
        this.actionRestante = actionRestante;
        notifyObservers();
    }

    public void demarrerJeu() {
        if (joueurs.isEmpty()) {
            for (Joueur joueur : joueurs) {
                System.out.println("Joueur test 2  " + joueur.getNom() + " : " + joueur.getCles());
            }
            throw new IllegalStateException("sans joueurs.");
        }
        actionRestante = ACTIONS_PAR_TOUR;
        partieEnCours = true;
        ordreJoueurs = joueurs.iterator();
        joueurCourant = ordreJoueurs.next();
        System.out.println("deb du jeu joueur courant : " + joueurCourant);
        notifyObservers();
    }

    public void arreterJeu() {
        partieEnCours = false;
        notifyObservers();
    }

    public boolean joueurCoince() {
        boolean joueurCoince = true;
        int x = joueurCourant.getX();
        int y = joueurCourant.getY();

        if (x > 0 && getCase(x - 1, y).getEtat() != etatCase.COULEE) joueurCoince = false;
        if (x < Plateau.WIDTH - 1 && getCase(x + 1, y).getEtat() != etatCase.COULEE) joueurCoince = false;
        if (y > 0 && getCase(x, y - 1).getEtat() != etatCase.COULEE) joueurCoince = false;
        if (y < Plateau.HEIGHT - 1 && getCase(x, y + 1).getEtat() != etatCase.COULEE) joueurCoince = false;

        return joueurCoince;
    }

    public boolean allJouerAlive (){
        for (Joueur joueur : joueurs){
            if(joueur.getCurrentCase().getEtat() == etatCase.COULEE){
                System.out.println(((Joueur)joueur).getCurrentCase().getEtat());
                return false;
            }
        }
        return true;
    }

    private void verifierFinPartie() {
        if (allTempleSub() || joueurCoince() || heliportSub() || !(allJouerAlive())  ) {
            arreterJeu();
        }
    }

    public boolean getWin(){
        return this.win;
    }


    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int y = 0; y < grid[0].length; y++) {
            for (int x = 0; x < grid.length; x++) {
                if (getCase(x, y).isTemple()) {
                    s.append(" temple ");
                } else {
                    s.append("Case");
                }
            }
            s.append("\n");
        }
        return s.toString();
    }


    public void fr (){
        for(int i = 0 ; i < WIDTH ; i++){
            for (int j = 0 ; j < HEIGHT ; j++){
                if (getCase(i, j).isTemple()){
                    System.out.println("temple");

                }else if (getCase(i,j) instanceof Heliport) {
                    System.out.println("heliport");
                }else {
                    System.out.println("case ");

                }

            }
            System.out.println("\n");
        }
    }


    public void initJouer(){
        for (Joueur joueur : joueurs) {
            Case a = spawnJoueur();
            joueur.setCurrentCase(a);
            a.setJoueur(joueur);
            joueurs.add(joueur);
        }
        notifyObservers();
    }


    public Case spawnJoueur() {
        Random r = new Random();
        List<int[]> tab = getCaseNonCoule();
        List<int[]> casesValides = new ArrayList<>();
        for (int[] pos : tab) {
            int x = pos[0];
            int y = pos[1];
            if (!getCase(x, y).isTemple() && !(getCase(x, y) instanceof Heliport) && getCase(x,y).getEtat() == etatCase.NON_INONDEE) {
                casesValides.add(pos);
            }
        }
        Collections.shuffle(casesValides, r);
        int[] pos = casesValides.get(0);
        int x = pos[0];
        int y = pos[1];
        System.out.println("Joueur X : " + x + ", Y : " + y);
        return getCase(x, y);
    }


    public void randomDrop() {
        TypeCle[] t = TypeCle.values();
        List<TypeCle> melangeCle = new ArrayList<>(Arrays.asList(t));
        Random r = new Random();
        List<Joueur> melangeJouer = new ArrayList<>(joueurs);
        Collections.shuffle(melangeJouer, r);
        Collections.shuffle(melangeCle, r);
        int nbJoueur = r.nextInt(melangeJouer.size() + 1);

        for (int i = 0; i < nbJoueur; i++) {
            Joueur joueur = melangeJouer.get(i);
            int nbCle = r.nextInt(3); // De 0 à 2 clés

            List<TypeCle> clesDisponibles = new ArrayList<>(melangeCle);
            clesDisponibles.removeAll(joueur.getCles());
            for (int j = 0; j < nbCle && !clesDisponibles.isEmpty(); j++) {
                TypeCle cle = clesDisponibles.remove(0);
                joueur.addCle(cle);
            }
        }
    }


    public enum ActionMode {
        DEPLACEMENT,
        ASSECHER,
        RECUPERER_ARTEFACT,
        PRENDRE_HELICO,
        DONNER_CLEF
    }
}
