# 📊 TP3 Spark SQL - Analyse des Incidents

## 🎯 Objectif
Développer une application **Apache Spark SQL** qui analyse un fichier CSV contenant les incidents de différents services dans une entreprise industrielle.

---

## 📂 Structure des données
Le fichier CSV contient les colonnes suivantes :

| id  | titre       | description          | service     | date       |
|-----|------------|----------------------|-------------|------------|
| 1   | Incident 1 | Problème machine     | Production  | 2023-03-12 |
| 2   | Incident 2 | Panne électrique     | Maintenance | 2023-04-10 |
| 3   | Incident 3 | Problème sécurité    | Sécurité    | 2024-01-20 |
| 4   | Incident 4 | Problème machine     | Production  | 2024-02-05 |
| 5   | Incident 5 | Problème réseau      | IT          | 2023-11-12 |

---

## 🛠 Fonctionnalités demandées
1. **Afficher le nombre d’incidents par service**  
   → Utilisation d'une requête SQL `GROUP BY` avec Spark SQL.
2. **Afficher les deux années avec le plus d’incidents**  
   → Utilisation de la fonction `YEAR()` sur la colonne `date`.

---

🚀 Exécution du projet
1. Prérequis
   Apache Spark installé sur votre machine

   Python 3.x installé

2.  Résultat attendu avec l’exemple CSV
  
   📌 Nombre d'incidents par service :
   +-----------+----------------+
   | service   |nombre_incidents|
   +-----------+----------------+
   |Production | 2              |
   |Maintenance| 1              |
   |IT         | 1              |
   |Sécurité   | 1              |
   +-----------+----------------+

📌 Deux années avec le plus d'incidents :
    +-----+----------------+
    |annee|nombre_incidents|
    +-----+----------------+
    |2023 | 3              |
    |2024 | 2              |
    +-----+----------------+

<img src="images/IncidentsApp.jpg">