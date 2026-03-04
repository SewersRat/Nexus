package fr.nexus.erp;

public class SystemBoot {

    public static boolean verifierAcces(int niveauAccreditation) {
        if (niveauAccreditation >= 5) {
            System.out.println("[SECURITE] Accès autorisé. Niveau : " + niveauAccreditation);
            return true;
        } else {
            System.out.println("[SECURITE] Accès REFUSÉ. Niveau insuffisant : " + niveauAccreditation);
            return false;
        }
    }

    public static void afficherEtapes() {
        String[] etapes = {
                "Initialisation",
                "Connexion DB",
                "Nettoyage",
                "Export"
        };
        System.out.println("\n[BOOT] Démarrage du pipeline ETL — Étapes :");
        for (String etape : etapes) {
            System.out.println(" ➤ " + etape);
        }
        System.out.println();
    }
}