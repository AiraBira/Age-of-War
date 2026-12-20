package main;

import librairies.*;

/**
 * Classe de lancement du projet
 * 
 * @author nom prenom binôme 1
 * @author nom prenom binôme 2
 */
public class Main {
    public static void main(String[] args) throws Exception {

        // ----------------------------------------------------------------
        // Initialisation de la fenêtre graphique
        // ----------------------------------------------------------------

        // Taille de la fenêtre en pixels
        StdDraw.setCanvasSize(1152, 648);

        // Définition du repère graphique : coordonnées horizontales et verticales
        StdDraw.setXscale(0, 10);
        StdDraw.setYscale(0, 10);

        // ----------------------------------------------------------------
        // Dessins initiaux
        // ----------------------------------------------------------------

        // Epaisseur du trait
        StdDraw.setPenRadius(0.05);
        // Couleur du crayon
        StdDraw.setPenColor(StdDraw.BLUE);

        // Dessine un point aux coordonnées (5, 5)
        StdDraw.point(5, 5);

        StdDraw.setPenColor(StdDraw.MAGENTA);

        // Dessine un segment entre les points (2, 2) et (8, 2)
        StdDraw.line(2, 2, 8, 2);

        // Affiche la fenêtre et les dessins réalisés
        StdDraw.show();

        // ----------------------------------------------------------------
        // Gestion des interactions avec la souris
        // ----------------------------------------------------------------

        // Boucle infinie : le programme reste actif
        // et surveille en permanence les interactions de l'utilisateur
        while (true) {

            // Teste si le bouton gauche de la souris est enfoncé
            if (StdDraw.isMousePressed()) {

                // Affiche l'image au centre de la fenêtre (coordonnées 5, 5)
                StdDraw.picture(5, 5, "ressources/images/splash.png");

                // Attend que l'utilisateur relâche le bouton de la souris
                // pour éviter de traiter plusieurs fois le même clic
                while (StdDraw.isMousePressed()) {
                    // Pause pendant 10 ms pour le traitement des évènements graphiques
                    StdDraw.pause(10);
                }
            }

            // Pause pour ne pas solliciter inutilement le processeur
            StdDraw.pause(10);
        }

    }
}
