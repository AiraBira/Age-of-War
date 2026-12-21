package main;

public class Unite_Corps_A_Corps extends Unite{
    
    public Unite_Corps_A_Corps(double x, double length, double speed, int pv, int atk, int cout, int tps_atk, int tps_prod, int butin){
        super(x, length, speed, pv, atk, cout, tps_atk, tps_prod, butin);
    }
    
    public boolean est_atteint(Unite u){
        return (this.getX() + this.getLength()) == u.getX();
    }
}
