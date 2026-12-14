# TP-Web-Service-SOAP - Activité pratique N°4

Web Service SOAP avec JAX-WS : Conversion Euro -> DH, Consultation d'un compte, Liste des comptes.

**Prof :** Mohamed YOUSSFI

## 📁 Structure du projet

| Dossier | Description |
|---------|-------------|
| `enset-bdcc-ws/` | Serveur JAX-WS - `BanqueService`, `Compte`, `ServeurJaxWS` |
| `client-ws/` | Client SOAP Java - `ClientSOAP` |
| `SOAP/` | Captures SoapUI - tests des opérations |
| `WSDL/` | Fichier WSDL généré |
| `README.md` | Ce fichier |

## 🛠️ Technologies

Java 17, JAX-WS, Maven, SoapUI

## 📋 Service - `BanqueService`

| Opération | Description | Exemple |
|-----------|-------------|---------|
| `ConversionEuroToDH(montant)` | Euro -> DH | 100 Euro = 1085 DH |
| `GetCompte(code)` | Consulter un compte | code=1 -> solde, dateCreation |
| `ListComptes()` | Liste des comptes | 3 comptes |

Entité `Compte` : `code`, `solde`, `dateCreation`

## ▶️ Étapes réalisées

1. **Créer le Web Service** - `BanqueService` avec les 3 opérations dans `enset-bdcc-ws/`
2. **Déployer** - `ServeurJaxWS` sur `http://localhost:8080/BanqueWS`
3. **Consulter le WSDL** - `http://localhost:8080/BanqueWS?wsdl` - fichier dans `WSDL/`
4. **Tester avec SoapUI** - Importer le WSDL, tester les 3 opérations - captures dans `SOAP/`
5. **Client SOAP Java** - `wsimport` + lancer `ClientSOAP` dans `client-ws/`

## 📸 Screenshots

![WSDL](WSDL/wsdl.png)
![SoapUI](SOAP/soapui-test.png)
![Client](client-ws/client-result.png)

## ▶️ Lancer le projet

```bash
# Serveur
cd enset-bdcc-ws
mvn compile exec:java -Dexec.mainClass="ws.ServeurJaxWS"

# Client
cd client-ws
wsimport -s src/main/java http://localhost:8080/BanqueWS?wsdl
