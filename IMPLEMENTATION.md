# Implementacja zadania testowego

## Zakres zmian

Dodano strategię testowania w [`TEST_STRATEGY.md`](./TEST_STRATEGY.md) z przypisaniem repozytoriów do typów testów, zakresem przypadków, narzędziami, zależnościami środowiskowymi i poleceniami uruchomienia.

Testy serwera pozostały w istniejących projektach:

- `travel-anywhere-be/src/test`: cztery testy jednostkowe JUnit 5 walidatora oraz cztery testy integracyjne Spring MVC/MockMvc.
- `travel-anywhere-be-qa/src/test`: cztery testy systemowe API z REST Assured uruchamiane wobec działającego backendu.

Testy UI:

- `travel-anywhere-ui/data/BookingFormSchema.test.ts`: trzy testy jednostkowe schematu formularza.
- `travel-anywhere-ui/components/HotelReservationForm.test.tsx`: dwa testy integracyjne formularza, walidacji i callbacku zapisu.
- `travel-anywhere-ui-qa/src/test`: cztery scenariusze Playwright — poprawna rezerwacja, brak wyników, przyszła data urodzenia i data końcowa wcześniejsza od początkowej.

Test Playwright przeniesiono z `src/main/java` do standardowego katalogu `src/test/java`, aby był wykrywany przez Maven Surefire. Pełny przepływ UI sprawdza teraz przejście na stronę rezerwacji zamiast wyłącznie obecności nazwy hotelu. Testy błędnych dat korzystają ze stubu dla odpowiedzi szczegółów hotelu, nie wymagają prawdziwego ATK ani zewnętrznego API.

Schemat walidacji formularza został wyodrębniony do `travel-anywhere-ui/data/BookingFormSchema.ts`, aby był wspólny dla komponentu i testów jednostkowych. Daty są porównywane na poziomie dni kalendarzowych: początek może przypadać dziś, urodzenie musi być wcześniejsze niż dziś, a koniec pobytu musi być po początku i w przyszłości.

OpenAPI określa maksymalną długość nazwiska jako 32 znaki, podczas gdy wymaganie UI wcześniej dopuszczało 40. Zgodnie z istniejącym kontraktem backendu ujednolicono wymaganie UI i walidację formularza do 32 znaków.

## Raport defektów

Utworzono [`errors.txt`](./errors.txt) jako główny raport defektów z krokami reprodukcji, wynikami rzeczywistymi i oczekiwanymi. Zawiera dwa problemy backendu zaobserwowane przez istniejące testy:

1. `POST /booking` zwraca tekst zamiast JSON z identyfikatorem.
2. Backend akceptuje datę urodzenia z przyszłości.

Testy dokumentujące te wymagania pozostają testami wykrywającymi defekt i nie powinny być uznawane za zaliczone, dopóki kod produkcyjny nie zostanie poprawiony.

## Weryfikacja

Uruchamianie testów jest opisane w [`TEST_STRATEGY.md`](./TEST_STRATEGY.md). Pełny test systemowy rezerwacji wymaga działającego BE/UI oraz prawidłowego tokenu ATK. Testy REST Assured również wymagają uruchomionego backendu. Wyników, których nie uruchomiono w wymaganym środowisku, nie należy przedstawiać jako zweryfikowanych.

W tej sesji:

- `npm test` — zaliczone: 5 testów UI (3 jednostkowe i 2 integracyjne).
- `npx eslint` dla zmienionych plików UI — zaliczone.
- `npx next build --no-lint` — zaliczone, w tym kontrola typów i build produkcyjny.
- Standardowe `npm run build` — zatrzymane przez istniejące błędy lint w `app/bookings/page.tsx`, `app/hooks/useHotelDetails.tsx`, `components/HotelDetails.tsx` i `components/LoginPanel.tsx`; nie zmieniano tych niezwiązanych plików.
- Testy Maven BE i UI QA — nieuruchomione, ponieważ środowisko nie ma dostępnych Java 21 ani Maven.
- Testy oznaczające defekty BE w `errors.txt` wymagają naprawienia opisanych zachowań, aby zakończyć się powodzeniem.
