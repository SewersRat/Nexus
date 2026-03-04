package fr.nexus.erp;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
public class DataEngine {
    public static void runPipeline() {
        SparkSession spark = SparkSession.builder()
                .appName("NexusERP")
                .master("local[*]")
                .config("spark.ui.enabled", "false")
                .getOrCreate();
        spark.sparkContext().setLogLevel("ERROR");
        System.out.println("[SPARK] Moteur Apache Spark démarré.");
        Dataset<Row> df = spark.read()
                .format("jdbc")
                .option("url", "jdbc:mysql://localhost:3306/nexus_erp")
                .option("dbtable", "server_logs")
                .option("user", "root")
                .option("password", "") // Adapte si tu as un mot de passe
                .option("driver", "com.mysql.cj.jdbc.Driver")
                .load();
        System.out.println("[DB] Connexion à nexus_erp réussie. Données brutes chargées.");
        Dataset<Row> selection = df.select("server_name", "region", "status");
        Dataset<Row> propres = selection.filter(selection.col("region").isNotNull());
        Dataset<Row> tries = propres
                .orderBy(
                        propres.col("region").asc(),
                        propres.col("server_name").asc()
                );
        System.out.println("[TRAITEMENT] Nettoyage terminé. Données triées :");
        tries.show();
        tries.write()
                .mode("overwrite")
                .partitionBy("region")
                .json("archives_logs_serveurs");
        System.out.println("[EXPORT] Données archivées dans : archives_logs_serveurs/");
        spark.stop();
        System.out.println("[SPARK] Moteur arrêté proprement.");
    }
}