package model;

public class Heliport extends Case {


    public Heliport(Plateau p , int x , int y, etatCase etat) {
        super(p,x,y,etat);
    }


    public boolean haveAllartefact (){
        if (Plateau.NB_ARTEFACT == 4) {
            return true;
        }
        else{
            return false;
        }
    }


}
