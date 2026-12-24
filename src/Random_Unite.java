import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Crée une unité choisie au hasard parmi celles de l'époque d'une base. */
public final class Random_Unite {
    private static final double LONGUEUR_UNITE = 5.0;
    private static final double VITESSE_UNITE = 0.4;
    private static final double SECONDES_PAR_IMAGE = 0.03;
    private static final double DISTANCE_SORTIE_BASE = 8.0;

    private Random_Unite() {
    }

    /**
     * Choisit une unité dans l'époque de la base et la place devant cette base.
     * Les délais d'attaque du JSON, exprimés en secondes, sont convertis en images
     * de jeu à 30 ms par image pour correspondre au compteur actuel des unités.
     */
    public static Unite generer(Base base) {
        if (base == null) {
            throw new IllegalArgumentException("La base ne peut pas être null.");
        }

        int indexEpoque = base.getEpoque() - 1;
        List<Map<String, Object>> niveaux = base.getNiveaux();
        if (niveaux == null || indexEpoque < 0 || indexEpoque >= niveaux.size()) {
            throw new IllegalStateException("Aucune donnée trouvée pour l'époque " + base.getEpoque());
        }

        Object valeurUnites = niveaux.get(indexEpoque).get("unites");
        if (!(valeurUnites instanceof List<?>)) {
            throw new IllegalStateException("La liste 'unites' manque pour l'époque " + base.getEpoque());
        }
        List<?> unites = (List<?>) valeurUnites;
        if (unites.isEmpty()) {
            throw new IllegalStateException("Aucune unité définie pour l'époque " + base.getEpoque());
        }

        Object choix = unites.get(ThreadLocalRandom.current().nextInt(unites.size()));
        if (!(choix instanceof Map<?, ?>)) {
            throw new IllegalStateException("La définition d'unité dans niveaux.json est invalide.");
        }
        Map<?, ?> unite = (Map<?, ?>) choix;
        String cheminImage = trouverImage(unite, base.getEpoque());

        double position = base.getX() + (base.isEstJoueur() ? DISTANCE_SORTIE_BASE : -DISTANCE_SORTIE_BASE);
        int pv = nombre(unite, "pv").intValue();
        int attaque = nombre(unite, "attaque").intValue();
        int coutOr = nombre(unite, "coutOr").intValue();
        double cadenceSecondes = nombre(unite, "cadenceAttaque").doubleValue();
        int cadenceImages = Math.max(1, (int) Math.round(cadenceSecondes / SECONDES_PAR_IMAGE));
        int tempsProduction = nombre(unite, "tempsProduction").intValue();
        int recompenseOr = nombre(unite, "recompenseOr").intValue();
        int recompenseXP = nombre(unite, "recompenseXP").intValue();

        Object particularite = unite.get("particularite");
        if (!(particularite instanceof String)) {
            throw new IllegalStateException("La particularité de l'unité est absente ou invalide.");
        }

        Unite resultat;
        if ("corps_a_corps".equals(particularite)) {
            resultat = new Unite_Corps_A_Corps(position, LONGUEUR_UNITE, VITESSE_UNITE,
                    pv, attaque, coutOr, cadenceImages, tempsProduction, recompenseOr, recompenseXP);
        } else if ("distance".equals(particularite)) {
            resultat = new Unite_A_Distance(position, LONGUEUR_UNITE, VITESSE_UNITE,
                    pv, attaque, coutOr, cadenceImages, tempsProduction, recompenseOr, recompenseXP);
        } else {
            throw new IllegalStateException("Particularité inconnue : " + particularite);
        }

        resultat.setSprite(cheminImage, base.isEstJoueur());
        return resultat;
    }

    private static String trouverImage(Map<?, ?> unite, int epoque) {
        String theme;
        switch (epoque) {
            case 1: theme = "cave"; break;
            case 2: theme = "medival"; break;
            case 3: theme = "miltary"; break;
            default: throw new IllegalStateException("Epoque de sprite inconnue : " + epoque);
        }

        Object nomValeur = unite.get("nom");
        if (!(nomValeur instanceof String)) {
            throw new IllegalStateException("Le nom de l'unité est absent ou invalide.");
        }
        String nom = (String) nomValeur;
        String categorie;
        if ("Dino".equals(nom) || "Cavalier".equals(nom) || "Tank".equals(nom)) {
            categorie = "tank";
        } else if ("distance".equals(unite.get("particularite"))) {
            categorie = "range";
        } else if ("corps_a_corps".equals(unite.get("particularite"))) {
            categorie = "melee";
        } else {
            throw new IllegalStateException("Catégorie de sprite inconnue pour " + nom);
        }

        String fichier = theme + "_" + categorie + "_idle.png";
        if ("cave".equals(theme) && "melee".equals(categorie)) {
            fichier = "cave_melee_idle.png0001.png";
        }
        return "ressources/images/units/" + theme + "/" + categorie + "/idle/" + fichier;
    }
    private static Number nombre(Map<?, ?> unite, String cle) {
        Object valeur = unite.get(cle);
        if (!(valeur instanceof Number)) {
            throw new IllegalStateException("La valeur numérique '" + cle + "' manque ou est invalide.");
        }
        return (Number) valeur;
    }
}
