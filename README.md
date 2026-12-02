# CICDExample

Voorbeeldproject bij de oefening **CI/CD met GitHub Actions en GitHub Pages**
(Software Design & Quality Assurance, EhB).

Bij elke push naar `main` doet GitHub Actions het volgende:

1. de code compileren en de JUnit-tests uitvoeren (`mvn -B verify`);
2. de website genereren in `target/site` (`mvn -B exec:java`);
3. de website publiceren op GitHub Pages.

Faalt een test, dan stopt de pipeline en blijft de vorige versie van de website online.

## Lokaal uitvoeren

```bash
mvn verify      # compileren en testen
mvn exec:java   # website genereren in target/site/index.html
```

## Website

`https://<gebruikersnaam>.github.io/CICDExample/`
