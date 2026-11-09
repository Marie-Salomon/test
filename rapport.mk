# Rapport de TP — Java Avancé : Lego & Beer


## Question 4
### Est-ce que la méthode printReceipt doit être publique ?
Non. Seulement les classes du package en  ont besoin.

### Est-ce que la méthode main doit être publique ?
Oui. C'est exigé que la méthode main soit déclarée avec la visibilité public static void main(String[] args).

## Question 5
### Dans quel cas on utilise le Polymorphisme 
On l'utilise lorsque le jeu de données est ouvert aux extensions de types. beaucoup plus pratique poyr d'ajouter une nouvelle classe.

### Dans quel cas on utilise le Pattern Matching 
 On l'utilise lorsque l'interface est sealed, mais que l'on peut rajouter des methodes sans modifier les records.

## Question 8
L'implantation précédente est préférable en production car elle offre une lisibilité et évite la complexité inutile de Collectors.teeing(). 
Même si la nouvelle version ne parcourt la liste qu'une seule fois, l'utilisation de Collectors.teeing(), flatMapping() et maxBy() peut augmenter le temps