# Exemple du Design Pattern Proxy en Java

Ce projet est une démonstration simple et pratique du **Design Pattern Proxy**. Le but du pattern Proxy est de fournir un substitut ou un intermédiaire pour un autre objet afin de contrôler l'accès à ce dernier.

Cela permet d'ajouter des fonctionnalités supplémentaires avant ou après l'appel à l'objet réel, sans que le client (l'objet qui utilise le service) ne s'en aperçoive.

## Structure de notre exemple

Le code est structuré autour de 4 composants principaux :

1.  **`IService` (Le Sujet)** : C'est l'interface commune au service réel et aux proxies. Elle définit les opérations que le client peut effectuer, ici la méthode `compute()`.

2.  **`ServiceImpl` (Le Vrai Sujet / Real Subject)** : C'est l'objet qui effectue le vrai travail. Dans notre cas, il réalise un calcul qui est volontairement "coûteux" (simulé par un affichage console).

3.  **Les Proxies (`ProxyCache` et `SecuredProxy`)** : Ce sont les intermédiaires qui implémentent également `IService`. Le client interagit avec eux en pensant qu'il s'agit du service réel.

4.  **`Client`** : C'est l'utilisateur final du service. Il détient une référence de type `IService` et ne se soucie pas de savoir si l'implémentation concrète est le vrai service ou un proxy.

## Les différents types de Proxies implémentés

### 1. Le Proxy de Cache (`ProxyCache`)

Ce proxy a pour but d'optimiser les performances en mettant en cache les résultats des calculs déjà effectués.

**Fonctionnement :**
*   Lorsqu'un appel à `compute(t)` est fait, le proxy vérifie d'abord si le résultat pour le paramètre `t` existe dans son cache.
*   **Si oui**, il retourne directement le résultat depuis le cache, évitant ainsi d'appeler le service réel.
*   **Si non**, il délègue l'appel au `ServiceImpl`, stocke le résultat dans le cache pour les futurs appels, puis le retourne au client.

### 2. Le Proxy de Sécurité (`SecuredProxy`)

Ce proxy a pour rôle de contrôler l'accès au service. Il vérifie des droits (ici un simple mot de passe) avant de déléguer l'appel.

**Fonctionnement :**
*   Avant d'exécuter `compute()`, il vérifie si le mot de passe fourni est correct.
*   **Si oui**, il transmet l'appel à l'objet cible (`target`).
*   **Si non**, il lève une exception et bloque l'accès.

## Le Chaînage de Proxies

La véritable puissance du pattern Proxy réside dans la capacité à **chaîner les proxies** pour combiner leurs fonctionnalités. Le fichier `Main2.java` en est la parfaite illustration.

Le flux d'un appel est le suivant :
`Client` -> `SecuredProxy` -> `ProxyCache` -> `ServiceImpl`

Ainsi, on combine la **sécurité** et le **caching** de manière transparente pour le client.

## Conclusion

Le pattern Proxy est un pattern structurel extrêmement utile pour ajouter des responsabilités à un objet de manière dynamique et transparente. Il favorise le découplage et le respect du principe de responsabilité unique (Single Responsibility Principle), chaque proxy ayant un seul rôle bien défini (sécurité, cahe, logging, etc).