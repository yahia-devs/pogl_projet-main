package model;

public class Explorateur extends Joueur {

    public Explorateur( ) {
        super("explorateur");

    }


    @Override
    public boolean deplacerJoueur(int newX, int newY) {

        int oldX = getCurrentCase().getX();
        int oldY = getCurrentCase().getY();
        Case ancienCase = getCurrentCase();
        Case nouvelleCase = getCurrentCase().getPlateau().getCase(newX, newY);


        if (ancienCase.isVoisine(nouvelleCase) && !(nouvelleCase.getEtat() == etatCase.COULEE)) {
            ancienCase.setJoueur(null);
            setCurrentCase(nouvelleCase);
            nouvelleCase.setJoueur(this);
            notifyObservers();
            return true;


        }
        return false;

        //notifyObservers();

        //System.out.println("x "+this.getX()+" "+this.getY());
        //deplacerJoueur(newX, newY);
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
