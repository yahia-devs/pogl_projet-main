package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import inter.Observable;

public abstract class Joueur extends Observable {
    private Case currentCase;
    private List<TypeCle> cles;
    private String nom;
    private List<TypeArtefact> artefacts;
    //private Plateau plateau;

    public Joueur(String nom ) {
      //  this.cle = cle;
        this.nom = nom;
        cles = new ArrayList<>();
        artefacts = new ArrayList<>();
    }


    public String getNom() {
        return nom;
    }

    /*public int  getNbArtefact() {
        return nbArtefact;
    }*/

    public int getX() {
        return currentCase.getX();
    }

    public List<TypeCle> getCles() {
                return cles;
    }

    public int getY() {
        return currentCase.getY();
    }

   /* public int getId (){
        return id;
    }*/


    public Case getCurrentCase() {
        return currentCase;
    }

    public void setCurrentCase(Case currentCase) {
        this.currentCase = currentCase;
        notifyObservers();
    }




    public   abstract  boolean deplacerJoueur(int newX, int newY);
    public abstract  boolean donneCarte(int newX, int newY, Case suivant);


    public TypeCle getTypeCle(int i) {
        return cles.get(i);
    }


    public boolean prendreArtefact() {
        Temple temple = (Temple) currentCase;

        for(TypeCle cle : cles) {

        switch (cle) {
            case AIR:
                if (temple.getTypeArtefact() == TypeArtefact.STATUE_DU_VENT) {
                    temple.setArtefact(TypeArtefact.RIEN);
                    artefacts.add(TypeArtefact.STATUE_DU_VENT);
                    //nbArtefact++;
                    Plateau.NB_ARTEFACT++;
                    return true;
                }
                break;
            case EAU:
                if (temple.getTypeArtefact() == TypeArtefact.CALICE_DE_L_EAU) {
                    temple.setArtefact(TypeArtefact.RIEN);
                    artefacts.add(TypeArtefact.CALICE_DE_L_EAU);

                    //nbArtefact++;
                    Plateau.NB_ARTEFACT++;
                    return true;
                }
                break;
            case FEU:
                if (temple.getTypeArtefact() == TypeArtefact.CRISTAL_DU_FEU) {
                    temple.setArtefact(TypeArtefact.RIEN);
                    artefacts.add(TypeArtefact.CRISTAL_DU_FEU);

                    // nbArtefact++;
                    Plateau.NB_ARTEFACT++;
                    return true;
                }
                break;
            case TERRE:
                if (temple.getTypeArtefact() == TypeArtefact.PIERRE_SACREE) {
                    temple.setArtefact(TypeArtefact.RIEN);
                    artefacts.add(TypeArtefact.PIERRE_SACREE);
                    //nbArtefact++;
                    Plateau.NB_ARTEFACT++;
                    return true;
                }
        }
        }
        return false;
        //break;
         }


    public List<TypeArtefact> getArtefacts() {
        return artefacts;
    }


    public void addArtefact(TypeArtefact artefact) {
        artefacts.add(artefact);
    }
    public void addCle(TypeCle cle) {
        cles.add(cle);
    }



    @Override
    public String toString() {
       return "Joueur test 3 , nom : " + nom + " cles : " + cles;

    }
    }





