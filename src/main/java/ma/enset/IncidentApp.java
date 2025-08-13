package ma.enset;


import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class IncidentApp {
    public static void main(String[] args) {

        // 1. Création de la session Spark
        SparkSession ss = SparkSession.builder()
                .appName("IncidentsApp")
                .master("local[*]") // exécution en local
                .getOrCreate();

        // 2. Lecture du fichier CSV
        Dataset<Row> dfIncidents = ss.read()
                .option("header", true)       // première ligne = noms des colonnes
                .option("inferSchema", true) // détecter automatiquement les types
                .csv("incidents.csv");

        // 3. Affichage du schéma et aperçu
        dfIncidents.printSchema();
        dfIncidents.show();

        // 4. Create une view
        dfIncidents.createOrReplaceTempView("incidents");

        // 1. Nombre d'incidents par service
        Dataset<Row> incidentsParService = ss.sql(
                "SELECT service, COUNT(*) AS nombre_incidents " +
                        "FROM incidents " +
                        "GROUP BY service " +
                        "ORDER BY nombre_incidents DESC"
        );
        incidentsParService.show();

        // 2. Les deux années avec le plus d'incidents
        Dataset<Row> incidentsParAnnee = ss.sql(
                "SELECT YEAR(date) AS annee, COUNT(*) AS nombre_incidents " +
                        "FROM incidents " +
                        "GROUP BY annee " +
                        "ORDER BY nombre_incidents DESC " +
                        "LIMIT 2"
        );
        incidentsParAnnee.show();

    }
}