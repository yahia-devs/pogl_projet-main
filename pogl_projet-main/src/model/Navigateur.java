package model;

public class Navigateur extends  Joueur {

    public  Navigateur ( ) {
        super( "navigateur");
    }


    @Override
    public boolean deplacerJoueur(int newX, int newY) {
        Case ancienneCase = getCurrentCase();
        Case nouvelleCase = getCurrentCase().getPlateau().getCase(newX, newY);
        if(!(nouvelleCase.getEtat() == etatCase.COULEE)) {
            getCurrentCase().setJoueur(null);
            setCurrentCase(nouvelleCase);
            nouvelleCase.setJoueur(this);
            notifyObservers();
            return true;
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
