public class Unite_Corps_A_Corps extends Unite {
    int compteur_atk;

    public Unite_Corps_A_Corps(double x, double length, double speed, int pv, int atk, int cout, int tps_atk,
            int tps_prod, int butin) {
        super(x, length, speed, pv, atk, cout, tps_atk, tps_prod, butin);
        compteur_atk = tps_atk;
    }

    /** Renvoie true si les deux unités se touchent ou se chevauchent horizontalement. */
    public boolean est_atteint(Unite u) {
        if (u == null) {
            return false;
        }
        double demiLargeurTotale = (this.getLength() + u.getLength()) / 2.0;
        return Math.abs(this.getX() - u.getX()) <= demiLargeurTotale;
    }

    public void attaque(Unite u){
        if(est_atteint(u) && compteur_atk >= tps_atk){
            compteur_atk = 0;
            u.prend_degats(this);
        }
    }
}