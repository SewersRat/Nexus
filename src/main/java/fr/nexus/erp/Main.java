package fr.nexus.erp;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== NEXUS ERP — Démarrage du système ETL ===\n");
        int niveauAccreditation = 7;
        boolean acces = SystemBoot.verifierAcces(niveauAccreditation);
        if (!acces) {
            System.out.println("[MAIN] Arrêt du système. Accès non autorisé.");
            return;
        }
        SystemBoot.afficherEtapes();
        System.out.println("[MAIN] Lancement du moteur de données...\n");
        DataEngine.runPipeline();
        System.out.println("\n=== Traitement terminé avec succès ===");
    }
}