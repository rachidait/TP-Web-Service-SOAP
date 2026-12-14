# TP-Web-Service-SOAP - Activité pratique N°4

Web Service SOAP avec JAX-WS : Conversion Euro -> DH, Consultation d'un compte, Liste des comptes.

**Prof :** Mohamed YOUSSFI

## 📁 Structure du projet

| Dossier | Description |
|---------|-------------|
| `enset-bdcc-ws/` | Serveur JAX-WS - `EBankService`, `BankAccount`, `jaxWSServer` |
| `client-ws/` | Client SOAP Java |
| `SOAP/` | Captures SoapUI - tests des opérations |
| `WSDL/` | Fichier WSDL généré |
| `screenshots/` | Captures serveur |
| `README.md` | Ce fichier |

## 🛠️ Technologies

Java 21, JAX-WS, Maven, SoapUI 5.10.1

## 📋 Service - `EBankService`

| Opération SoapUI | Description | Test réel |
|-------------------|-------------|-----------|
| `ConvertEuroToDh(amount)` | Euro -> DH | 20 Euro = 226 DH |
| `getAccount(code)` | Consulter un compte | code=1 -> solde, dateCreation |
| `accountList()` | Liste des comptes | 3 comptes |

Entité `BankAccount` : `code`, `solde`, `dateCreation`
Taux : **1 Euro = 11 DH**

## ▶️ Étapes réalisées

1. **Créer le Web Service** - `EBankService` avec les 3 opérations dans `enset-bdcc-ws/src/main/java/ws/`
2. **Déployer** - `jaxWSServer` :
```java
String url="http://localhost:8142/";
Endpoint.publish(url, new EBankService());
```

## 📸 Screenshots

### Serveur déployé

<img width="955" height="446" alt="image" src="https://github.com/user-attachments/assets/00730e66-513f-41bf-b906-2d80fd14291e" />


### Test SoapUI

<img width="931" height="360" alt="image" src="https://github.com/user-attachments/assets/114dd5b8-1c74-4a30-aad1-92ff7f7764ff" />

*Test : ConvertEuroToDh avec amount = 20 -> 226.0*

## 📚 Main Features
SOAP Web Service communication.
Banking account operations.
Account information retrieval.
Currency conversion from Euro to Moroccan Dirham (DH).
Java client integration with JAX-WS.

## 👨‍💻 Author
Rachid AIT BRAHIM



