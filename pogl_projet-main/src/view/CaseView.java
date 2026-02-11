package view;

import inter.Observer;
import model.*;
import controller.*;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class CaseView extends ZoneCliquable implements Observer {

    public static final Color INONDEE_COLOR = new Color(134, 160, 196);
    public static final Color COULEE_COLOR = new Color(0, 216, 230);

    private static final List<String> CASE_IMAGES = Arrays.asList(
            ImageCharge.FALLEN,
            ImageCharge.FETE,
            ImageCharge.DESERT,
            ImageCharge.FORET,
            ImageCharge.VILLE,
            ImageCharge.JUNGLE,
            ImageCharge.PHARE
    );

    private static final Random random = new Random();

    private Case reference;
    private GameController controller;
    private String caseImage;

    public CaseView(Case ref, GameController controller) {
        super(Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT);
        setOpaque(false);
        this.reference = ref;
        this.controller = controller;
        ref.addObserver(this);
        caseImage = CASE_IMAGES.get(random.nextInt(CASE_IMAGES.size()));
    }

    public Case getReference() {
        return reference;
    }

    @Override
    public void update() {
        repaint();
    }

    public etatCase getEtat() {
        return reference.getEtat();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (reference instanceof Temple) {
            paintTemple(g);
        } else if (reference instanceof Heliport) {
            paintHeliport(g);
        } else {
            paintCase(g);
        }
    }

    private void paintCase(Graphics g) {
        switch (reference.getEtat()) {
            case INONDEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.TEMPLE_INNONDE), 0, 0, getWidth(), getHeight(), null);
               // g.setColor(new Color(0, 0, 255, 100));
               // g.fillRect(0, 0, getWidth(), getHeight());
            }
            case COULEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.COULEE), 0, 0, getWidth(), getHeight(), null);
            }
            case NON_INONDEE -> {
                Image img = ImageCharge.getInstance().getImage(caseImage);
                if (img != null) {
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), null);
                } else {
                    g.setColor(Color.GRAY); // Fallback si l'image est null
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        }
    }

    private void paintTemple(Graphics g) {
        int width = getWidth();
        int height = getHeight();
        Temple temple = (Temple) reference;
        Image templeImage = ImageCharge.getInstance().getImage(getTempleImageKey(temple.getTypeArtefact()));

        switch (reference.getEtat()) {
            case NON_INONDEE -> {
                if (templeImage != null) {
                    g.drawImage(templeImage, 0, 0, width, height, null);
                } else {
                    g.setColor(new Color(91, 89, 83));
                    g.fill3DRect(0, 0, width, height, true);
                }
            }
            case INONDEE -> {
                if (templeImage != null) {
                    g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.TEMPLE_INNONDE), 0, 0, width, height, null);
                    //g.setColor(new Color(0, 0, 255, 100));
                   // g.fillRect(0, 0, width, height);
                } else {
                    //g.setColor(INONDEE_COLOR);
                  //  g.fillRect(0, 0, width, height);
                }
            }
            case COULEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.COULEE), 0, 0, width, height, null);
            }
        }

        if (temple.getTypeArtefact() != TypeArtefact.RIEN) {
            couleurArtefact(g, temple);
        }
    }

    private String getTempleImageKey(TypeArtefact type) {
        return switch (type) {
            case CRISTAL_DU_FEU -> ImageCharge.TEMPLE_FEU;
            case CALICE_DE_L_EAU -> ImageCharge.TEMPLE_EAU;
            case STATUE_DU_VENT -> ImageCharge.TEMPLE_AIR;
            case PIERRE_SACREE -> ImageCharge.TEMPLE_TERRE;
            default -> ImageCharge.TEMPLE_FEU; // Fallback
        };
    }

    public void paintHeliport(Graphics g) {
        Heliport heliport = (Heliport) reference;
        switch (reference.getEtat()) {
            case NON_INONDEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.HELIPORT), 0, 0, getWidth(), getHeight(), null);
            }
            case INONDEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.HELIPORT), 0, 0, getWidth(), getHeight(), null);
                g.setColor(new Color(0, 0, 255, 100));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
            case COULEE -> {
                g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.COULEE), 0, 0, getWidth(), getHeight(), null);
            }
        }
    }

    public void couleurArtefact(Graphics g, Temple t) {
        switch (t.getTypeArtefact()) {
            case CALICE_DE_L_EAU -> g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.CALICE), getWidth()/4, getHeight()/4, 20, 20, null);
            case PIERRE_SACREE -> g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.PIERRE), getWidth()/4, getHeight()/4, 20, 20, null);
            case CRISTAL_DU_FEU -> g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.CRISTAL), getWidth()/4, getHeight()/4, 20, 20, null);
            case STATUE_DU_VENT -> g.drawImage(ImageCharge.getInstance().getImage(ImageCharge.STATUE), getWidth()/4, getHeight()/4, 20, 20, null);
            default -> g.setColor(Color.GREEN);
        }
        int size = Math.min(Plateau.CASE_WIDTH, Plateau.CASE_HEIGHT) / 10;
        g.fillOval(Plateau.CASE_WIDTH / 2 - size / 2, Plateau.CASE_HEIGHT / 2 - size / 2, size, size);
    }

    @Override
    public void clicGauche() {
        controller.traiterClicCase(reference.getX(), reference.getY(), false);
        update();
    }

    @Override
    public void clicDroit() {
        controller.traiterClicCase(reference.getX(), reference.getY(), true);
        update();
    }
}