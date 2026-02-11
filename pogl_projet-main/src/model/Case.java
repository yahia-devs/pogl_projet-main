package model;

import inter.Observable;
import view.ZoneCliquable;

import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public  class Case extends Observable {

    private int x ,y;
    private etatCase etat;
    private Plateau plateau;
    private Joueur joueur;

    public Case(Plateau p ,int x , int y,etatCase e ) {

        //super(x,y);
        this.x = x;
        this.y = y;
        this.etat = e;
        this.plateau = p;
        this.joueur = null;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }



    public etatCase getEtat() {
        return etat;
    }

    public Plateau getPlateau() {
        return plateau;
    }






    public void assecher (){
        this.etat = etatCase.NON_INONDEE;
        notifyObservers();
    }

    public void inonder(){
        this.etat = etatCase.INONDEE;
        notifyObservers();
    }

    public void coulee (){
        this.etat = etatCase.COULEE;
        notifyObservers();
    }


    public Set<Case> caseVoisine() {
        Set<Case> voisine = new HashSet<>();

        // gauche
        if (getX() > 0) voisine.add(plateau.getCase(getX() - 1, getY()));
        // droite
        if (getX() < Plateau.WIDTH - 1) voisine.add(plateau.getCase(getX() + 1, getY()));
        // haut
        if (getY() > 0) voisine.add(plateau.getCase(getX(), getY() - 1));
        // bas
        if (getY() < Plateau.HEIGHT - 1) voisine.add(plateau.getCase(getX(), getY() + 1));

        // hautgauche
        if (getX() > 0 && getY() > 0) voisine.add(plateau.getCase(getX() - 1, getY() - 1));
        //hautdroite
        if (getX() < Plateau.WIDTH - 1 && getY() > 0) voisine.add(plateau.getCase(getX() + 1, getY() - 1));
        //basgauche
        if (getX() > 0 && getY() < Plateau.HEIGHT - 1) voisine.add(plateau.getCase(getX() - 1, getY() + 1));
        // bas droite
        if (getX() < Plateau.WIDTH - 1 && getY() < Plateau.HEIGHT - 1) voisine.add(plateau.getCase(getX() + 1, getY() + 1));
        return voisine;
    }



    public boolean isVoisine(Case c) {
        for (Case c1 : caseVoisine()) {
            if (c1 == c) return true;
        }
        return false;
    }

    public boolean isTemple() {
        return this instanceof Temple;
    }




    public void setX(int x) {

        this.x = x;
        notifyObservers();
    }
    public void setY(int y) {
        this.y = y;
        notifyObservers();
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Case{" + "x=" + x + ", y=" + y + ", etat=" + etat + '}';
    }


    public Joueur getJoueur() {
        return this.joueur;
    }
}
