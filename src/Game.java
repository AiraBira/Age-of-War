import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Game {

    protected List<Unite> unites_joueur = new ArrayList<>();
    protected List<Unite> unites_ennemies = new ArrayList<>();
    protected Base base_joueur;
    protected Base base_ennemie;
    private boolean clicEvolutionDejaTraite = false;

    public Game() {
        launch();
    }

    /*** Initialise l'espace de jeu ***/
    private void init() {
        StdDraw.setCanvasSize(1152, 648);
        StdDraw.setXscale(0, 100);
        StdDraw.setYscale(0, 100);
        StdDraw.enableDoubleBuffering();
    }

    /*** Initialise le jeu et lance la boucle de jeu en temps réel ***/
    public void launch() {
        init();

        Unite u1 = new Unite_Corps_A_Corps(18, 5, 0.4, 50, 5, 0, 10, 0, 0, 0);
        Unite u2 = new Unite_Corps_A_Corps(82, 5, 0.4, 50,5, 0, 10, 0, 0, 0);
        unites_joueur.add(u1);
        unites_ennemies.add(u2);

        base_joueur = new Base(10, true);
        base_ennemie = new Base(90, false);

        while (true) {
            StdDraw.clear(); // On efface tous ce qu'il y a sur l'interface
            StdDraw.picture(0, 0, "ressources/images/blue_sky.png", 250, 250);
            StdDraw.picture(50, 25, "ressources/images/background.png", 140, 60);

            for (Unite unite : unites_joueur) {
                for (Unite unite2 : unites_ennemies) {
                    if (!((Unite_Corps_A_Corps) unite).est_atteint(unite2)) {
                        unite.move(true);
                        unite2.move(false);
                    } 
                    else{
                        unite.prend_degats(unite2);
                        unite2.prend_degats(unite);
                    }
                } 
            }
            

            // Les bases sont dessinées avant les unités pour que celles-ci restent au
            // premier plan.
            
            update();
            draw();

            
            StdDraw.show(); // on montre l'interface
            StdDraw.pause(30); // on attend 30 milisecondes avant de recommencer
        }
    }

    public void draw() {
        base_joueur.draw();
        base_ennemie.draw();
        for (Unite unite : unites_ennemies) {
            unite.draw();
        }
        for (Unite unite : unites_joueur) {
            unite.draw();
        }
    }

    public void supprimer() {
        Iterator<Unite> it = unites_ennemies.iterator();
        while (it.hasNext()) {
            Unite unite = it.next();
            if (!unite.isEnVie()) {
                it.remove();
                base_joueur.setReserve_exp(base_joueur.getReserve_exp() + unite.getButin_exp());
                base_joueur.setReserve_or(base_joueur.getReserve_or() + unite.getButin_or());
            }
        }

        Iterator<Unite> it2 = unites_joueur.iterator();
        while (it2.hasNext()) {
            Unite unite = it2.next();
            if (!unite.isEnVie()) {
                it2.remove();
                base_ennemie.setReserve_exp(base_ennemie.getReserve_exp() + unite.getButin_exp());
                base_ennemie.setReserve_or(base_ennemie.getReserve_or() + unite.getButin_or());
            }
        }
    }

    public void update() {
        base_joueur.update();
        base_ennemie.update();

        if (evolution_appuye()) {
            base_joueur.evoluer();
        }

        supprimer();
    }

    /** Détecte un nouveau clic dans le rectangle du bouton EVOLUER. */
    public boolean evolution_appuye() {
        if (!StdDraw.isMousePressed()) {
            clicEvolutionDejaTraite = false;
            return false;
        }

        if (clicEvolutionDejaTraite) {
            return false;
        }
        clicEvolutionDejaTraite = true;

        double sourisX = StdDraw.mouseX();
        double sourisY = StdDraw.mouseY();
        boolean sourisSurBouton = sourisX >= 17 && sourisX <= 33
                && sourisY >= 1 && sourisY <= 9;

        return sourisSurBouton && base_joueur.isEvolution_possible();
    }

}
