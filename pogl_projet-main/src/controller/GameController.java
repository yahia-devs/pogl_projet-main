package controller;

import model.*;
import view.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class GameController {
    private Plateau plateau;
    private vuePlateau vuePlateau;
    private Plateau.ActionMode currentMode;


    public GameController(Plateau plateau, vuePlateau vuePlateau) {
        this.plateau = plateau;
        this.vuePlateau = vuePlateau;
        this.currentMode = Plateau.ActionMode.DEPLACEMENT;
    }


    public void setJoueurActif(Joueur joueur) {
        this.plateau.setJoueurCourant(joueur);
    }


    public Plateau.ActionMode getCurrentMode() {
        return currentMode;
    }

    public void traiterClicCase(int x, int y, boolean clicDroit ) {
        if (!plateau.isPartie() || plateau.getActionRestante() <= 0) {
            System.out.println("pas action dispon "+ plateau.getActionRestante());
            System.out.println("partie termine"+ plateau.isPartie());
            System.out.println("partie termine"+ Plateau.NB_ARTEFACT);


            System.out.println(" partie termie , ou plus ctions  disponibles");
            return;
        }

        Case caseCliquee = plateau.getCase(x, y);

        Joueur joueur = plateau.getJoueur();

        if (!clicDroit) {
            switch (currentMode) {
                case DEPLACEMENT:
                    //if (estCaseAdjacente(joueur.getX(), joueur.getY(), x, y) &&
                            //caseCliquee.getEtat() != etatCase.COULEE) {
                        if(joueur.deplacerJoueur(x, y)) {
                           // System.out.println("Action " + plateau.getActionRestante());
                           // System.out.println("dep " + joueur.getCurrentCase());
                            plateau.setActionRestante(plateau.getActionRestante() - 1);

                            System.out.println(" apres Action " + plateau.getActionRestante());
                        }else {
                           // vuePlateau.getCase(x,y).setBorder(BorderFactory.createLineBorder(Color.RED,2));
                            vuePlateau.afficherDeplacementImpossible(x,y);
                        }

                    //System.out.println("Joueur déplacé en (" + x + "," + y + "). Actions restantes: " + plateau.getActionRestante());
                    //} else {
                        //System.out.println("Déplacement impossible vers (" + x + "," + y + ")");
                   // }
                    break;

                case ASSECHER:
                    if ((estCaseAdjacente(joueur.getX(), joueur.getY(), x, y) ||
                            (joueur.getX() == x && joueur.getY() == y)) &&
                            caseCliquee.getEtat() == etatCase.INONDEE) {
                        caseCliquee.assecher();
                       // System.out.println("Action "+ plateau.getActionRestante());

                        plateau.setActionRestante(plateau.getActionRestante() - 1);
                        System.out.println("action  apres "+ plateau.getActionRestante());

                        //System.out.println("Case (" + x + "," + y + ") asséchée. Actions restantes: " + plateau.getActionRestante());
                    } else {
                        vuePlateau.afficherDeplacementImpossible(x,y);
                        System.out.println("impossible assecher la case (" + x + "," + y + ")");
                    }
                    break;

                case RECUPERER_ARTEFACT:
                    if (joueur.getX() == x && joueur.getY() == y && caseCliquee.isTemple()) {
                        Temple temple = (Temple) caseCliquee;
                        if (joueur.prendreArtefact()) {
                            System.out.println("action "+ plateau.getActionRestante());

                            plateau.setActionRestante(plateau.getActionRestante() - 1);
                            System.out.println("artefact recuperer en (" + x + "," + y + "). action restantes: " + plateau.getActionRestante());
                        } else {
                            vuePlateau.afficherDeplacementImpossible(x,y);
                            System.out.println("impossible de recuperer  l'artefact : clé incompatible");
                        }
                    } else {
                        System.out.println("impossible de recuperer l'artefact en (" + x + "," + y + ")");
                    }
                    break;

                case PRENDRE_HELICO:
                    if(joueur.getCurrentCase() instanceof Heliport && Plateau.NB_ARTEFACT == 4) {
                        System.out.println("platau dans controller a gagner ");
                        plateau.aGagner();

                    }else {
                    System.out.println("platau ne passe pas la conditions  ");
                        vuePlateau.afficherDeplacementImpossible(x,y);
                    }
                    break;
                case DONNER_CLEF:
                    System.out.println("Jouers Courant :  "+joueur +" et jouer sur autre case :"+caseCliquee.getJoueur());
                    if (caseCliquee.getJoueur() != null) {
                        System.out.println("Jouer sur autre case :"+caseCliquee.getJoueur());
                        if (joueur.donneCarte(x,y,caseCliquee)) {
                            System.out.println("action "+ plateau.getActionRestante());
                            System.out.println("liste du jouer actuelle" + joueur.getCles().toString());
                            System.out.println("liste du jouer receveur" + caseCliquee.getJoueur().getCles().toString());
                            plateau.setActionRestante(plateau.getActionRestante() - 1);
                            vuePlateau.afficherDeplacementPossible(x,y);
                        }
                        else {
                            //vuePlateau.getCase(x,y).setBorder(BorderFactory.createLineBorder(Color.RED,2));
                            vuePlateau.afficherDeplacementImpossible(x,y);
                        }
                    }
            }
        } else {
            changerMode();
        }
        if (plateau.getActionRestante() == 0) {
            System.out.println("action "+ plateau.getActionRestante());

            System.out.println(" ftttt: " + plateau.getActionRestante());
            plateau.finTour();
            plateau.setActionRestante(3);
        }
    }

    private boolean estCaseAdjacente(int x1, int y1, int x2, int y2) {
        return (Math.abs(x1 - x2) + Math.abs(y1 - y2)) == 1;
    }


    private void changerMode() {
        switch (currentMode) {
            case DEPLACEMENT:
                currentMode = Plateau.ActionMode.ASSECHER;
                plateau.notifyObservers();
                break;
            case ASSECHER:
                currentMode = Plateau.ActionMode.RECUPERER_ARTEFACT;
                plateau.notifyObservers();
                break;
            case RECUPERER_ARTEFACT:
                currentMode = Plateau.ActionMode.PRENDRE_HELICO;
                plateau.notifyObservers();
                break;
            case PRENDRE_HELICO:
                currentMode = Plateau.ActionMode.DONNER_CLEF;
                plateau.notifyObservers();
                break;
            case DONNER_CLEF:
                currentMode = Plateau.ActionMode.DEPLACEMENT;
                plateau.notifyObservers();
                break;
        }
        System.out.println("mode actuel: " + currentMode);
    }



    /*public void setActionMode (Plateau.ActionMode actionMode) {
        currentMode = actionMode;
        plateau.notifyObservers();

    }*/
}