package model;

public class Messager extends  Joueur {

    public Messager( ) {
        super("messager");
    }


    @Override
    public boolean deplacerJoueur(int newX, int newY) {
        Case ancienCase = getCurrentCase();
        Case nouvelleCase = getCurrentCase().getPlateau().getCase(newX, newY);
        if (ancienCase.isVoisine(nouvelleCase) && !(nouvelleCase.getEtat() == etatCase.COULEE)
                && (ancienCase.getX() != newX ^ ancienCase.getY() != newY) && nouvelleCase.getJoueur() == null) {
            ancienCase.setJoueur(null);
            setCurrentCase(nouvelleCase);
            nouvelleCase.setJoueur(this);
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean donneCarte(int newX, int newY, Case copain) {
        Case joueur = getCurrentCase();
        if (!(copain.getEtat() == etatCase.COULEE)) {
            for (TypeCle cle : joueur.getJoueur().getCles()) {
                if (!copain.getJoueur().getCles().contains(cle)) {
                    joueur.getJoueur().getCles().remove(cle);
                    copain.getJoueur().getCles().add(cle);
                    return true;
                }
            }
        }
        return false;
    }
}