import model.Plateau;
import view.GameWindow;

public class Main {
    public static void main(String[] args) {
        Plateau plateau = new Plateau();
        plateau.fr();
        GameWindow window = new GameWindow(plateau);
        //plateau.demarrerJeu();
    }
}
