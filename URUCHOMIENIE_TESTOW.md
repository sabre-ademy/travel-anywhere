# Uruchamianie

Wymagane: Java 21, Maven, Node.js/npm. Test Playwright wymaga Chromium.

## Aplikacja

W osobnych terminalach, z katalogu `travel-anywhere-main`:

```bash
cd travel-anywhere-be && mvn spring-boot:run
cd travel-anywhere-ui && npm install && npm run dev
```

BE działa na `localhost:8080`, UI na `localhost:3000`. Zaloguj się tokenem ATK.

## Testy

```bash
cd travel-anywhere-be && mvn test
cd travel-anywhere-ui && npm test
cd travel-anywhere-be-qa && mvn test
cd travel-anywhere-ui-qa && mvn test -DatkToken=<TOKEN_ATK>
```

Testy `*-qa` wymagają uruchomionej aplikacji; pełny test UI wymaga tokenu ATK. Znane defekty opisano w [errors.txt](./errors.txt).
