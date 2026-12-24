public abstract class Unite {
    protected boolean enVie = true;
    protected boolean inContact;
    protected final double Y = 15; // à changer en fonction de l'écran
    protected double x;
    protected double length;

    protected double speed;

    protected int pv;
    protected int atk;
    protected int cout;
    protected double tps_atk;
    protected double compteur_atk = 0;

    protected int tps_prod;
    protected int butin_or;
    protected int butin_exp;
    private String cheminImage;
    private boolean versDroite = true;

    public Unite(double x, double length, double speed, int pv, int atk, int cout, int tps_atk, int tps_prod,
            int butin_or, int butin_exp) {
        this.inContact = false;
        this.x = x;
        this.length = length;
        this.speed = speed;

        this.pv = pv;
        this.atk = atk;
        this.cout = cout;
        this.tps_atk = tps_atk;
        this.tps_prod = tps_prod;

        this.butin_or = butin_or;
        this.butin_exp = butin_exp;
    }

    public void move(boolean droite) {
        if (droite){
            this.x += speed;
        }
        else{
            this.x -= speed;
        }
    }

    public void prend_degats(Unite u){
        if(compteur_atk >= getTps_atk()){
            setPv(getPv() - u.getAtk());
            if(getPv() <= 0){
                setEnVie(false);
            }
            compteur_atk = 0;
        }
        compteur_atk++; 
        System.out.println(compteur_atk);
        System.out.println(getPv());
    }

    public void draw() {
        if (cheminImage != null) {
            if (versDroite) {
                StdDraw.picture(getX(), getY(), cheminImage, 15, 10);
            } else {
                StdDraw.pictureMiroir(getX(), getY(), cheminImage, 15, 10);
            }
            return;
        }

        // Carré de secours pour les unités de test sans sprite.
        StdDraw.setPenRadius(0.02);
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledRectangle(getX(), getY(), getLength() / 2, getLength());
    }

    public void setSprite(String cheminImage, boolean versDroite) {
        this.cheminImage = cheminImage;
        this.versDroite = versDroite;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setInContact(boolean inContact) {
        this.inContact = inContact;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return Y;
    }

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public int getCout() {
        return cout;
    }

    public void setCout(int cout) {
        this.cout = cout;
    }

    public double getTps_atk() {
        return tps_atk;
    }

    public void setTps_atk(int tps_atk) {
        this.tps_atk = tps_atk;
    }

    public int getTps_prod() {
        return tps_prod;
    }

    public void setTps_prod(int tps_prod) {
        this.tps_prod = tps_prod;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public boolean isInContact() {
        return inContact;
    }

    public double getSpeed() {
        return speed;
    }

    public double getX() {
        return x;
    }

    public boolean isEnVie() {
        return enVie;
    }

    public void setEnVie(boolean enVie) {
        this.enVie = enVie;
    }

    public int getButin_or() {
        return butin_or;
    }

    public void setButin_or(int butin_or) {
        this.butin_or = butin_or;
    }

    public int getButin_exp() {
        return butin_exp;
    }

    public void setButin_exp(int butin_exp) {
        this.butin_exp = butin_exp;
    }
}
