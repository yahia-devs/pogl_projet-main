package model;

public class Temple extends Case{
    private TypeArtefact artefact;

    public Temple(Plateau p,int x, int y, etatCase e , TypeArtefact a) {
        super(p,x, y, e);
        this.artefact = a;
    }


    public TypeArtefact getArtefact() {
        return artefact;
    }

    public void setArtefact(TypeArtefact artefact) {
        this.artefact = artefact;
        notifyObservers();
    }




    public TypeArtefact getTypeArtefact() {
        return this.artefact;
    }
}
