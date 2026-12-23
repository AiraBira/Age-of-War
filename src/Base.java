import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Base {
    protected List<Map<String, Object>> niveaux; // d'indice niveau-1
    protected final int NOMBRE_NIVEAUX = 3;

    protected int pv;
    protected int prod_or;
    protected int reserve_exp;
    protected int reserve_or;

    protected double x;
    protected final double Y = 25;
    protected final double SIZE = 10;

    protected int seuil;
    protected int epoque = 1;
    protected boolean evolution_possible;
    protected boolean estJoueur;

    protected int compteur_or = 0;
    protected boolean increment_or_valide = true;

    // le x nous permet de mettre la base soit a aguche (player) soit à droite
    // (ennemi)
    public Base(double x, boolean estJoueur) {
        try {
            niveaux = Json_reader.lire("data/niveaux.json");
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de lire data/niveaux.json", e);
        }
        if (niveaux.isEmpty())
            throw new IllegalStateException("Le fichier niveaux.json ne contient aucun niveau.");

        this.x = x;

        this.pv = 500;
        this.prod_or = ((Number) niveaux.get(getEpoque() - 1).get("production_or")).intValue();
        this.reserve_exp = 0;
        this.reserve_or = 0;
        this.seuil = ((Number) niveaux.get(getEpoque() - 1).get("seuil")).intValue();
        this.epoque = ((Number) niveaux.get(getEpoque() - 1).get("epoque")).intValue();
        this.evolution_possible = false;
        this.estJoueur = estJoueur;
    }

    public void incrementer_or() {
        setReserve_or(getReserve_or() + getProd_or());
    }

    public void incrementer_exp(int xp_ennemi) {
        setReserve_exp(getReserve_exp() + xp_ennemi);
    }

    public void evoluer() {
        if (isEvolution_possible()) {
            setReserve_exp((int) (getReserve_exp() - getSeuil()));
            setEpoque(getEpoque() + 1);
            setSeuil(((Number) niveaux.get(getEpoque() - 1).get("seuil")).intValue());
            setProd_or(((Number) niveaux.get(getEpoque() - 1).get("production_or")).intValue());
            setEvolution_possible(false);
        }
    }

    public void update() {
        //// COMPTEURS : ////
        setCompteur_or(getCompteur_or() + 1);

        // incrémentation de l'or grâce à la production automatique de la base
        if (isIncrement_or_valide()) {
            incrementer_or();
            incrementer_exp(1);
            setCompteur_or(0);
            setIncrement_or_valide(false);
        }

        if (getCompteur_or() >= 30) {
            setIncrement_or_valide(true);
        }

        // Vérifie la possibilité de l'évolution
        if (getReserve_exp() >= getSeuil() && getEpoque() < NOMBRE_NIVEAUX) {
            setEvolution_possible(true);
        }
        //evoluer();
        // ici, on regarde si le bouton est appuyé pour lancer evoluer()
    }

    public void draw() {
        String image = getImageBase();
        double largeur = 40;
        double hauteur = 40;

        if (isEstJoueur()) {
            StdDraw.picture(getX(), getY(), image, largeur, hauteur);
        } else {
            StdDraw.pictureMiroir(getX(), getY(), image, largeur, hauteur);
        }
        // ici, une fois que l'evolution est possible , on affiche le bouton evoluer

        int x_ecriture;
        if (isEstJoueur()) {
            x_ecriture = 25;
            StdDraw.text(x_ecriture, 80, "PLAYER");
        } else {
            x_ecriture = 75;
            StdDraw.text(x_ecriture, 80, "NPC");
        }
        StdDraw.text(x_ecriture, 75, "Epoque : " + getEpoque());
        StdDraw.text(x_ecriture, 70, "Production d'or : " + getProd_or() + " /s");
        StdDraw.text(x_ecriture, 65, "Réserve d'or : " + getReserve_or());
        StdDraw.text(x_ecriture, 60, "Réserve d'exp : " + getReserve_exp());

        // BOUTONS que pour le joueur //
        if(isEstJoueur()){
            StdDraw.setPenColor(StdDraw.GRAY);
            StdDraw.filledRectangle(x_ecriture, 5, 8, 4);
            StdDraw.setPenColor(StdDraw.BLACK);
            StdDraw.text(x_ecriture, 5, "EVOLUER");
            if (isEvolution_possible()) {
                System.out.println("L'evolution est possible !");
                StdDraw.setPenColor(StdDraw.LIME);
                StdDraw.filledRectangle(x_ecriture, 5, 8, 5);
                StdDraw.setPenColor(StdDraw.GREEN);
                StdDraw.text(x_ecriture, 5, "EVOLUER");
            }
        }
    }

    private String getImageBase() {
        switch (getEpoque()) {
            case 1:
                return "ressources/images/bases/cave/base/base.png";
            case 2:
                return "ressources/images/bases/medival/base/base.png";
            case 3:
                return "ressources/images/bases/miltary/base/base.png";
            default:
                throw new IllegalStateException("Epoque de base inconnue : " + getEpoque());
        }
    }

    
    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public int getProd_or() {
        return prod_or;
    }

    public void setProd_or(int prod_or) {
        this.prod_or = prod_or;
    }

    public int getReserve_exp() {
        return reserve_exp;
    }

    public void setReserve_exp(int reserve_exp) {
        this.reserve_exp = reserve_exp;
    }

    public int getReserve_or() {
        return reserve_or;
    }

    public void setReserve_or(int reserve_or) {
        this.reserve_or = reserve_or;
    }

    public boolean isEvolution_possible() {
        return evolution_possible;
    }

    public void setEvolution_possible(boolean evolution_possible) {
        this.evolution_possible = evolution_possible;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return Y;
    }

    public double getSIZE() {
        return SIZE;
    }

    public double getSeuil() {
        return seuil;
    }

    public List<Map<String, Object>> getNiveaux() {
        return niveaux;
    }

    public void setNiveaux(List<Map<String, Object>> niveaux) {
        this.niveaux = niveaux;
    }

    public void setSeuil(int seuil) {
        this.seuil = seuil;
    }

    public int getEpoque() {
        return epoque;
    }

    public void setEpoque(int epoque) {
        this.epoque = epoque;
    }

    public boolean isEstJoueur() {
        return estJoueur;
    }

    public void setEstJoueur(boolean estJoueur) {
        this.estJoueur = estJoueur;
    }

    public int getNOMBRE_NIVEAUX() {
        return NOMBRE_NIVEAUX;
    }

    public int getCompteur_or() {
        return compteur_or;
    }

    public void setCompteur_or(int compteur) {
        this.compteur_or = compteur;
    }

    public boolean isIncrement_or_valide() {
        return increment_or_valide;
    }

    public void setIncrement_or_valide(boolean increment_or_valide) {
        this.increment_or_valide = increment_or_valide;
    }
}
