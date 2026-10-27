# TP 05 — Bootstrap JPA & première entité

## 1 — Le démarrage

Quel type déclare createEntityManagerFactory() ? Quelle dépendance apporte le paquet jakarta.persistence ?

- Le type déclaré est un SessionFactory
- La dépendance inclu est jakarta.persistence-api:jar:3.2.0:compile


## 2 — La première entité
Schema validation: missing column [codePostal] in table [fournisseur]

C'est l'entité Fournisseur qui définit le nommage des colonnes dans sa propre table SQL et en faisant le mapping
des des attributs de sa colonne qui correspondent à la table Adresse.

Log de la requête SQL:
DEBUG org.hibernate.SQL - select f1_0.id,f1_0.rue,f1_0.code_postal,f1_0.ville,f1_0.nom from fournisseur f1_0 where f1_0.id=?

## 3 — Ce que validate refuse, et ce qu'il laisse passer

Je pense qu'il y aura une erreur car je ne vois pas pourquoi il faut donner un nom à l'entité donc validate lèvera une 
erreur selon moi (19/10/2026 7:43)

Résultat: Il n'y eu aucune exeception lever. Cela est peut être car je n'ai pas fait de requete sur la table article

Schema validation: wrong column type encountered in column [id] in table [article]; 
found [bigint (Types#BIGINT)], but expecting [varchar(255) (Types#VARCHAR)] -> [Help 1]

Validate compare donc les attributs de notre class java avec les attributs de la table en base de données

Schema validation: missing table [fournisseurs] -> [Help 1]     

L'application démarre. La première commande est "alter table if exists fournisseur modify column rue varchar(255)".
La réponse de mariaDB est "1142-42000: ALTER command denied to user 'app'@'172.18.0.1' for table `compta`.`fournisseur`"

Je n'avais pas les droits pour effectuer cette commande. Avec un compte qui à les droits cela aurait modifié la colonne
rue de la table fournisseur.

## 4 — Les portées

Une seule transaction mais deux appel:
- Nombre de requêtes = 1
- La comparaison renvoie True
Pour les deux transactions successives:
- Nombre de requêtes = 2
- La comparaison renvoie False pour le ==
- La comparaison renvoie True pour le .equals

Le contexte de persistance vit le temps de la transaction et cela sert à stocker temporairement en mémoire des résultats de requête

# TP 06 — Mapping fin d'article et de bon

## 1 — Article

- Il porte cette annotation: @Column(insertable = false, updatable = false)
- Ce qui permet que le prixTtc ne soit pas mis dans la BDD et de plus pas mis à jour
- Schema validation: wrong column type encountered in column [prix] in table [article]; found [decimal (Types#DECIMAL)], but expecting [float(53) (Types#FLOAT)]
- could not execute statement [(conn=1821) Field 'id_fou' doesn't have a default value] [insert into article (actif,designation,prix,ref) values (?,?,?,?)]
  - L'article n'a pas pu être inséré car il n'y a pas de fournisseur associé à l'article.

## 2 — Bon et son statut

7 - Cannot invoke "java.lang.Integer.intValue()" because "<parameter2>[...]" is null. Ce message d'erreur est provoqué 
par le bon de commande avec comme valeur delai = null. En effet le type int ne supporte pas le null.

8 - Schema validation: wrong column type encountered in column [statut] in table [bon]; found [varchar (Types#VARCHAR)], but expecting [tinyint (Types#TINYINT)]
Statut.LIVRE.ordinal() = 2 
Après le déplacement
Statut.LIVRE.ordinal() = 3
Non le status n'a pas changé et alors les bon afficheraient annule.

## 3 — L'objet-valeur

Une Adresse est un objet-valeur car elle est définie uniquement 
par l'ensemble de ses attributs (rue, code postal, ville) 
plutôt que par une identité propre, ce qui signifie que deux adresses aux 
propriétés identiques sont parfaitement interchangeables. 

## 4 — Identité

12 - Le test renvoie false au lieu de true car la reference n'a pas été initialisé par les 
données du fournisseur


# TP 08 — Relations `fournisseur` ↔ `article`

2) Schema validation: missing column [fournisseur_id] in table [article]
Elle cite la colonne fournisseur_id

3) Prédiction Daté:
   em.find(Article.class, 1L) Lazy = 1 requête sans Lazy = 2 
   em.createQuery("select a from Article a", Article.class).getResultList(): Lazy = n (n = nombre article) et sans Lazy n*2

Pour em.find: Avec et sans le Lazy c'est égale à 1
Pour Query: Avec Lazy c'est une requête sans le lazy c'est 4 requêtes 

Il y a un écart car pour find le Hibernate va faire un JOINT sur les tables lui 
permettant ainsi de recupérer le fournisseur en une requete.

6) Collection 'org.sebsy.compta.domain.Fournisseur.articles' is 'mappedBy' a property named 'id_fou' which does not 
exist in the target entity 'org.sebsy.compta.domain.Article'

7) Cela n'a pas de sens car un article doit forcément avoir un fournisseur
