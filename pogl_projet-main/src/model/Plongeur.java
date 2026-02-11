package model;

import view.CaseView;

public class Plongeur extends Joueur {

    public Plongeur( ) {
        super("plongeur");
    }

    @Override
    public boolean deplacerJoueur(int newX, int newY) {
        int oldX = getCurrentCase().getX();
        int oldY = getCurrentCase().getY();
        Case ancienCase = getCurrentCase();
        Case nouvelleCase = getCurrentCase().getPlateau().getCase(newX, newY);


        if (ancienCase.isVoisine(nouvelleCase) && (ancienCase.getX() != newX ^ ancienCase.getY() != newY)
                && nouvelleCase.getJoueur() == null) {
            if (nouvelleCase.getEtat() == etatCase.COULEE) {
                if (oldY - newY == 1) {
                    do nouvelleCase = getCurrentCase().getPlateau().getCase(nouvelleCase.getX(), nouvelleCase.getY() - 1);
                    while (nouvelleCase.getEtat() == etatCase.COULEE && (nouvelleCase.getY() >= 0));
                } else if (oldY - newY == -1) {
                    do nouvelleCase = getCurrentCase().getPlateau().getCase(nouvelleCase.getX(), nouvelleCase.getY() + 1);
                    while (nouvelleCase.getEtat() == etatCase.COULEE && (nouvelleCase.getY() <= getCurrentCase().getPlateau().WIDTH - 1));
                } else if (oldX - newX == 1) {
                    do nouvelleCase = getCurrentCase().getPlateau().getCase(nouvelleCase.getX() - 1, nouvelleCase.getY());
                    while (nouvelleCase.getEtat() == etatCase.COULEE && (nouvelleCase.getX() >= 0));
                } else if (oldX - newX == -1) {
                    do nouvelleCase = getCurrentCase().getPlateau().getCase(nouvelleCase.getX() + 1, nouvelleCase.getY());
                    while (nouvelleCase.getEtat() == etatCase.COULEE && (nouvelleCase.getX() <= getCurrentCase().getPlateau().WIDTH - 1));
                }
            }
            if (nouvelleCase.getEtat() == etatCase.COULEE) {
                return false;
            } else {
                ancienCase.setJoueur(null);
                setCurrentCase(nouvelleCase);
                nouvelleCase.setJoueur(this);
                notifyObservers();
                return true;
            }

        }
        return false;

    }

    public boolean donneCarte(int newX, int newY, Case copain) {
        Case joueur = getCurrentCase();
        if (joueur.isVoisine(copain) && !(copain.getEtat() == etatCase.COULEE)) {
            for (TypeCle cle : joueur.getJoueur().getCles()) {
                if (!copain.getJoueur().getCles().contains(cle)) {
                    joueur.getJoueur().getCles().remove(cle);
                    copain.getJoueur().getCles().add(cle);
                    notifyObservers();
                    return true;
                }
            }
        }
        notifyObservers();
        return false;
    }
}