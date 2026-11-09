# TP 4 
## Question 2 
### A quoi sert l'interface Iterable ?
L'interface iterable sert à permettre a un object de pouvoir etre parcouru

### Quelle méthode doit-on implanter ? Quelle est le type de retour de cette méthode. 
Il faudra implementer une methode iterable de type T, qui renvoie un object de type iterable.

### La taille théorique des tableaux en Java doit être un entier positif (donc codé sur 31 bits), pourtant la taille maximale théorique n'est pas 2^31, expliquez pourquoi ?  
Il y a la zone header, qui contient les propriete qui prend une place de 8 donc 2^31-8

### Expliquer pourquoi ce code ne marche pas dans notre cas ? 


## Question 8
### diff entre list et collection
Collection c'est un grp d'object et list c'est une sous interface specialise de collection qui represente une sequence ordonnee
### 
comme on repecte pas l'ordre d'une list le mieux c'est d'implementer une Collection<T>