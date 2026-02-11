package view;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ImageCharge {
    // Singleton : instance unique
    private static final ImageCharge INSTANCE = new ImageCharge();

    private Map<String, Image> images;

    public static final String TEMPLE_FEU = "Data/CaseImages/templeFeu.png";
    public static final String TEMPLE_EAU = "Data/CaseImages/templeEau.jpg";
    public static final String TEMPLE_AIR = "Data/CaseImages/templeAir.jpg";
    public static final String TEMPLE_TERRE = "Data/CaseImages/templeTerre.jpg";
    public static final String HELIPORT = "Data/CaseImages/heliport.png";
    public static final String FALLEN = "Data/CaseImages/fallen.png";
    public static final String FETE = "Data/CaseImages/fete.png";
    public static final String DESERT = "Data/CaseImages/desert.png";
    public static final String FORET = "Data/CaseImages/foret.png";
    public static final String VILLE = "Data/CaseImages/ville.png";
    public static final String JUNGLE = "Data/CaseImages/jungle.png";
    public static final String TEMPLE_INNONDE = "Data/CaseImages/templeInnonde.png";








    public static final String PHARE = "Data/CaseImages/phare.png";
   /* public static final String NASSAU = "Data/nassau.jpg";
    public static final String MAYA = "Data/maya.jpg";
    public static final String MONSTRE = "Data/monstre.jpg";*/
    public static final String COULEE = "Data/CaseImages/coulee1.png";

    public static final String EXPLORATEUR_PION = "Data/PersonnageIcon/explorateurPion.png";
    public static final String PILOTE_PION = "Data/PersonnageIcon/pilotePion.png";
    public static final String MESSAGER_PION = "Data/PersonnageIcon/messagerPion.png";
    public static final String PLONGEUR_PION = "Data/PersonnageIcon/plongeurPion.png";

    public static final String EXPLORATEUR = "Data/explorateur.png";
    public static final String PLONGEUR = "Data/plongeur.png";
    public static final String PILOTE = "Data/pilote.png";
    public static final String MESSAGER = "Data/messager.png";

    public static final String STATUE = "Data/statue.png";
    public static final String CRISTAL = "Data/cristal.png";
    public static final String PIERRE = "Data/pierre.png";
    public static final String CALICE = "Data/calice.png";

    public static final String CLE_FEU = "Data/PlateauImages/cleFeu.png";
    public static final String CLE_AIR = "Data/PlateauImages/cleAir.png";
    public static final String CLE_TERRE = "Data/PlateauImages/cleTerre.png";
    public static final String CLE_EAU = "Data/PlateauImages/cleEau.png";





    //public static final String FOND_PLATEAU = "Data/background.jpg";
    public static final String FOND_SELECTION = "Data/PlateauImages/carte.png";
    public static final String FOND = "Data/PlateauImages/cadre.png";
    ;

    private ImageCharge() {
        this.images = new HashMap<>();
        prechargerImages(
                TEMPLE_FEU, TEMPLE_EAU, TEMPLE_AIR, TEMPLE_TERRE,
                HELIPORT, PHARE, JUNGLE, COULEE,
                EXPLORATEUR, PILOTE, MESSAGER, PLONGEUR,
                STATUE, CRISTAL, PIERRE, CALICE ,FOND,
                FOND_SELECTION,PILOTE_PION,MESSAGER_PION,PLONGEUR_PION,
                EXPLORATEUR_PION,CLE_FEU,CLE_AIR,CLE_TERRE,CLE_EAU,VILLE,
                FALLEN,DESERT,FORET,FETE,TEMPLE_INNONDE
        );
    }

    public static ImageCharge getInstance() {
        return INSTANCE;
    }

    public Image getImage(String nom) {
        Image image = images.get(nom);
        if (image == null) {
            System.err.println("image non trouv  " +": " + nom);
        }
        return image;
    }
    public void prechargerImages(String... chemins) {
        for (String chemin : chemins) {
            if (!images.containsKey(chemin)) {
                try {
                    Image image = ImageIO.read(getClass().getResource(chemin));
                    images.put(chemin, image);
                } catch (IOException e) {
                    System.err.println("Erreur préchargement de l'image " + chemin + ": " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }


}