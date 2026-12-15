IFT3911 - Devoir 3

PROJET VISUAL PARADIGM
Design/projet.vpp

RAPPORT
rapport.htm

SOURCES JAVA
Code/

PREREQUIS
Un JDK fournissant les commandes javac et java.
Compilation et execution validees avec le JDK 25.

COMPILATION ET EXECUTION
Ouvrir PowerShell dans le dossier devoir3, puis executer :

TESTS OBSERVATEUR ET COMMANDE
Apres compilation, dans la meme session PowerShell :

java -cp $buildDM3 test.TestAdministration

Resultat attendu :
Tous les tests ont reussi.

$buildDM3 = Join-Path $env:TEMP ("IFT3911-build-" + [guid]::NewGuid())
New-Item -ItemType Directory -Path $buildDM3 | Out-Null
$sourcesDM3 = @(Get-ChildItem ".\Code" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -d $buildDM3 $sourcesDM3
if ($LASTEXITCODE -eq 0) {
    java -cp $buildDM3 configuration.Lanceur
}

DEMONSTRATION
Le lanceur cree trois vols, trois trajets ferroviaires et trois
croisieres, puis execute des verifications des patrons Fabrique,
Singleton et Strategie.

Resultat attendu :
Demonstration terminee avec succes.

PORTEE
La demonstration couvre la creation des objets, les preferences
d'attribution et les disponibilites propres a chaque voyage.
Elle ne constitue pas une validation complete de la recherche,
des itineraires, des prix ou du paiement.