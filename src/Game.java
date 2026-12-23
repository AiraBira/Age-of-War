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
        Unite u1 = new Unite_Corps_A_Corps(15, 5, 0.1, 0, 0, 0, 0, 0, 0);

        Base base_joueur = new Base(500, 100, 100, 100, 5);
        Base base_ennemie = new Base(500, 100, 100, 100, 95);

        while (true) {
            StdDraw.clear(); // On efface tous ce qu'il y a sur l'interface

            u1.move();
            update(); // on met a jour les attributs de chaque éléments
            // draw(); // on dessine chaques éléments
            u1.draw();
            base_joueur.draw();
            base_ennemie.draw();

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
