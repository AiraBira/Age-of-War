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
    protected int tps_atk;
    protected int tps_prod;
    protected int butin;

    public Unite(double x, double length, double speed, int pv, int atk, int cout, int tps_atk, int tps_prod,
            int butin) {
        this.inContact = false;
        this.x = x;
        this.length = length;
        this.speed = speed;

        this.pv = pv;
        this.atk = atk;
        this.cout = cout;
        this.tps_atk = tps_atk;
        this.tps_prod = tps_prod;
        this.butin = butin;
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
        setPv(getPv() - u.getAtk());
        if(getPv() <= 0){
            setEnVie(false);
            
        }
    }

    public void draw() {
        StdDraw.setPenRadius(0.02);
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledRectangle(this.getX(), this.getY(), this.getLength() / 2, this.getLength());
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

    public int getTps_atk() {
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

    public int getButin() {
        return butin;
    }

    public void setButin(int butin) {
        this.butin = butin;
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
}
