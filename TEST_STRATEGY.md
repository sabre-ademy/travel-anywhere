# Strategia testowania

## Zakres i poziomy testów

Testy pokrywają walidację rezerwacji, kontrakt API, interakcje formularza oraz główne przepływy UI. Przypadki negatywne i graniczne są celowo uwzględnione obok ścieżek poprawnych.

| Repozytorium | Typ | Co i jak testujemy | Liczba |
|---|---|---|---:|
| `travel-anywhere-be` | Jednostkowe | `BookingValidator`: poprawne dane, data rozpoczęcia równa dzisiejszej, koniec równy początkowi oraz początek w przeszłości; JUnit 5. | 4 |
| `travel-anywhere-be` | Integracyjne | Endpointy Spring MVC przez `MockMvc`: utworzenie i odczyt rezerwacji, konflikt terminów, limity pól oraz kształt odpowiedzi względem OpenAPI. | 4 |
| `travel-anywhere-be-qa` | Systemowe/API | Rzeczywiste żądania HTTP przez REST Assured do uruchomionego BE: utworzenie/odczyt, skrajna liczba gości, nakładające się rezerwacje i przyszła data urodzenia. | 4 |
| `travel-anywhere-ui` | Jednostkowe | Schemat Zod formularza: poprawne dane i limit nazwiska, nieprawidłowa data urodzenia/długość nazwiska oraz data końcowa niepóźniejsza od początkowej; Vitest. | 3 |
| `travel-anywhere-ui` | Integracyjne | Formularz React/Formik z walidacją i callbackiem: poprawne wysłanie formularza oraz zablokowanie wysłania błędnych danych; Testing Library + Vitest. | 2 |
| `travel-anywhere-ui-qa` | Systemowe/UI | Playwright: pełna rezerwacja, stan pustych wyników, przyszła data urodzenia i data końcowa przed początkową. | 4 |

Testy systemowe UI dotyczą rzeczywistej aplikacji Next.js. Dwa testy formularza stubują wyłącznie odpowiedź zewnętrznego API szczegółów hotelu, aby były powtarzalne; pełny przepływ rezerwacji korzysta z uruchomionego Sabre API i backendu.

## Repozytoria, środowisko i uruchamianie

| Repozytorium | Środowisko / zależności | Polecenie |
|---|---|---|
| `travel-anywhere-be` | Java 21, Maven; testy jednostkowe i integracyjne uruchamiają Spring Boot w kontekście testowym. | `cd travel-anywhere-be && mvn test` |
| `travel-anywhere-be-qa` | Java 21, Maven; backend musi działać pod `http://localhost:8080`. | `cd travel-anywhere-be-qa && mvn test` |
| `travel-anywhere-ui` | Node.js/npm; `npm install` po pobraniu zmian. | `cd travel-anywhere-ui && npm test` |
| `travel-anywhere-ui` | Produkcyjny build TypeScript/Next.js. | `cd travel-anywhere-ui && npm run build` |
| `travel-anywhere-ui-qa` | Java 21, Maven, Chromium Playwright; UI pod `http://localhost:3000`, backend i prawidłowy token ATK wymagane dla testu pełnej rezerwacji. | `cd travel-anywhere-ui-qa && mvn test -DatkToken=<token>` |

Adres Adres UI można zmienić przez `-DuiBaseUrl=http://host:port`. Testy Playwright uruchamiają Chromium w trybie headless. Jeżeli przeglądarka Playwright nie jest zainstalowana, należy jednorazowo wykonać `mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"` z katalogu `travel-anywhere-ui-qa`.

## Zasady raportowania

- Każdy znaleziony defekt należy dopisać do głównego pliku [`errors.txt`](./errors.txt), podając kroki reprodukcji oraz wynik rzeczywisty i oczekiwany.
- Znane defekty BE odkryte przez testy kontraktowe są już opisane w tym pliku. Testy asercyjne dla tych wymagań będą celowo czerwone do czasu naprawy aplikacji; nie należy interpretować ich jako zaliczonych.
- Wyniki wykonania konkretnego środowiska należy raportować oddzielnie od oczekiwanych defektów. Testów wymagających zewnętrznego ATK/Sabre API nie należy deklarować jako uruchomionych, jeśli nie były wykonywane z tymi zależnościami.
- Nazwisko przy rezerwacji ma limit 32 znaki, zgodnie ze schematem OpenAPI BE; wymaganie UI zostało ujednolicone z tym kontraktem.
