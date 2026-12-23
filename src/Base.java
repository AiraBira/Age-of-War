import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Base {
    protected List<Map<String, Object>> niveaux; // d'indice niveau-1
    protected int pv;
    protected int prod_or;
    protected int reserve_exp;
    protected int reserve_or;

    protected double x;
    protected final double Y = 15;
    protected final double SIZE = 10;
    protected double seuil;
    protected boolean evolution_possible;

    public Base(int pv, int prod_or, int reserve_exp, int reserve_or, double x) {
        try {
            niveaux = Json_reader.lire("data/niveaux.json");
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de lire data/niveaux.json", e);
        }
        if (niveaux.isEmpty()) throw new IllegalStateException("Le fichier niveaux.json ne contient aucun niveau.");

        this.pv = pv;
        this.prod_or = prod_or;
        this.reserve_exp = reserve_exp;
        this.reserve_or = reserve_or;
        this.x = x;
        this.seuil = ((Number) niveaux.get(0).get("seuil")).doubleValue();
        this.evolution_possible = false;
    }

    public void incrementer_or() { setReserve_or(getReserve_or() + getProd_or()); }
    public void incrementer_exp(int xp_ennemi) { setReserve_exp(getReserve_exp() + xp_ennemi); }

    public void update() {
        incrementer_or();
        if (getReserve_exp() > getSeuil()) setEvolution_possible(true);
    }

    public void draw() {
        StdDraw.setPenRadius(0.02);
        StdDraw.setPenColor(StdDraw.BLUE);
        StdDraw.filledRectangle(getX(), getY(), getSIZE(), getSIZE());
    }

    public int getPv() { return pv; }
    public void setPv(int pv) { this.pv = pv; }
    public int getProd_or() { return prod_or; }
    public void setProd_or(int prod_or) { this.prod_or = prod_or; }
    public int getReserve_exp() { return reserve_exp; }
    public void setReserve_exp(int reserve_exp) { this.reserve_exp = reserve_exp; }
    public int getReserve_or() { return reserve_or; }
    public void setReserve_or(int reserve_or) { this.reserve_or = reserve_or; }
    public boolean isEvolution_possible() { return evolution_possible; }
    public void setEvolution_possible(boolean evolution_possible) { this.evolution_possible = evolution_possible; }
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return Y; }
    public double getSIZE() { return SIZE; }
    public double getSeuil() { return seuil; }
    public void setSeuil(double seuil) { this.seuil = seuil; }
}
