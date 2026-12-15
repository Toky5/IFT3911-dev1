IFT3911 - Devoir 3

PROJET VISUAL PARADIGM
Design/projet.vpp

RAPPORT DE TRAVAIL
rapport.html

SOURCES JAVA
Code_complet/

PREREQUIS
Un JDK fournissant les commandes javac et java.
Compilation et execution validees avec le JDK 25.

COMPILATION ET EXECUTION
Ouvrir PowerShell dans le dossier devoir3, puis executer :

$buildDM3 = Join-Path $env:TEMP ("IFT3911-build-" + [guid]::NewGuid())
New-Item -ItemType Directory -Path $buildDM3 | Out-Null
$sourcesDM3 = @(Get-ChildItem ".\Code_complet" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })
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