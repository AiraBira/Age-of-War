import java.util.ArrayList;

public class Game {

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

        Unite u1 = new Unite_Corps_A_Corps(18, 5, 0.4, 0, 0, 0, 0, 0, 0);
        Unite u2 = new Unite_Corps_A_Corps(82, 5, 0.4, 0, 0, 0, 0, 0, 0);
        Base base_joueur = new Base(10, true);
        Base base_ennemie = new Base(90, false);

        while (true) {
            StdDraw.clear(); // On efface tous ce qu'il y a sur l'interface

            StdDraw.picture(0, 0, "ressources/images/blue_sky.png", 250, 250);
            StdDraw.picture(50, 25, "ressources/images/background.png", 140, 60);

            if (!((Unite_Corps_A_Corps) u1).est_atteint(u2)) {
                u1.move(true);
                u2.move(false);
            }

            // Les bases sont dessinées avant les unités pour que celles-ci restent au
            // premier plan.
            base_joueur.update();
            base_joueur.draw();
            base_ennemie.draw();
            u1.draw();
            u2.draw();

            StdDraw.show(); // on montre l'interface
            StdDraw.pause(30); // on attend 30 milisecondes avant de recommencer
        }
    }

    public void draw(ArrayList<Unite> unites, ArrayList<Base> bases) {
        // StdDraw.line(2, 2, 8, 2);
    }

    private void update() {
    }

}
