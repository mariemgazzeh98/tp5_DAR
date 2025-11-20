# TP5 : Application Bancaire Distribuée avec CORBA

## 📋 Description
Ce projet implémente une application répartie de gestion de comptes bancaires utilisant le middleware **CORBA (Common Object Request Broker Architecture)**. 

L'architecture Client-Serveur permet à un client distant d'invoquer des méthodes sur un objet serveur pour gérer des comptes bancaires (création, consultation, retrait, versement) et effectuer des conversions de devises, le tout de manière transparente grâce à l'ORB (Object Request Broker).

## ⚙️ Fonctionnalités
Le serveur expose l'interface `IBanqueRemote` définie en IDL, offrant les services suivants :
*   **Création de compte** : Initialisation avec un solde donné.
*   **Opérations bancaires** : Versement et Retrait d'argent via le code du compte.
*   **Consultation** : Récupération d'un compte spécifique ou de la liste complète (`tabComptes`).
*   **Conversion de devises** : Conversion d'un montant Euro (€) vers Dinar Tunisien (DT).

## 🛠️ Architecture Technique
Le projet est structuré en deux modules principaux :

1.  **TP5_CorbaBanque_Server** :
    *   Contient la définition **IDL** (`Banque.idl`).
    *   Génère le squelette (Skeleton) via `idlj`.
    *   Implémente la logique métier (`BanqueImpl`).
    *   Publie l'objet dans le service de nommage (Naming Service).
2.  **TP5_CorbaBanque_Client** :
    *   Contient le Stub généré à partir de l'IDL.
    *   Se connecte à l'ORB et recherche le service via JNDI.
    *   Invoque les méthodes distantes.

**Technologies utilisées :**
*   Java JDK 1.8 (Recommandé pour le support natif de CORBA).
*   **IDL** (Interface Definition Language).
*   **ORB** (Object Request Broker).
*   **JNDI** (Java Naming and Directory Interface).

## 🚀 Installation et Prérequis

1.  **Java 8** : Assurez-vous d'utiliser un JDK 1.8 (les versions ultérieures de Java nécessitent des dépendances externes pour CORBA).
2.  **Configuration JNDI** :
    Le fichier `jndi.properties` doit être présent dans le dossier `src` des deux projets :
    ```properties
    java.naming.factory.initial = com.sun.jndi.cosnaming.CNCtxFactory
    java.naming.provider.url = iiop://localhost:900
    ```

## 💻 Compilation IDL
Avant de compiler le code Java, il est impératif de générer les fichiers CORBA (Stubs et Skeletons) à partir du fichier `.idl`.

Ouvrir un terminal dans le dossier `src` du projet et exécuter :
```bash
idlj -fall -v Banque.idl
