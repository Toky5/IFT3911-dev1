Compilation (depuis ce dossier, Java 8 ou plus recent)

  PowerShell :
    $sources = Get-ChildItem . -Recurse -Filter *.java | ForEach-Object { $_.FullName }
    javac -encoding UTF-8 -d classes $sources

  bash :
    javac -encoding UTF-8 -d classes $(find . -name "*.java")

Test des patrons Observateur et Commande (membre 2) :

    java -cp classes test.TestAdministration

Le test execute des operations de l'administrateur (ajout de deux voyages,
modification d'un prix, retrait d'un voyage), les annule une a une, et
verifie que les observateurs sont notifies et relisent le modele.
Resultat attendu : "Tous les tests ont reussi."
